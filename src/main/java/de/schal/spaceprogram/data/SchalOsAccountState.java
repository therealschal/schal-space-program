package de.schal.spaceprogram.data;

import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import net.minecraft.nbt.NbtOps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Stores SchalOS accounts in the Minecraft world save.
 * Passwords are never stored as plain text; only salted PBKDF2 hashes are persisted.
 */
public final class SchalOsAccountState extends PersistentState {
    private static final String STATE_ID = "schal_space_program_schal_os_accounts";
    private static final int SALT_BYTES = 16;
    private static final int HASH_BITS = 256;
    private static final int ITERATIONS = 120_000;
    private static final SecureRandom RANDOM = new SecureRandom();

    private static final Codec<SchalOsAccountState> CODEC = Codec.PASSTHROUGH.xmap(
                dynamic -> SchalOsAccountState.fromNbt((NbtCompound) dynamic.convert(NbtOps.INSTANCE).getValue(), null),
                state -> new Dynamic<>(NbtOps.INSTANCE, state.writeNbt(new NbtCompound(), null))
        );
        private static final PersistentStateType<SchalOsAccountState> TYPE =
                new PersistentStateType<>("schal_space_program_schal_os_accounts", SchalOsAccountState::new, CODEC, DataFixTypes.LEVEL);

    private final Map<UUID, AccountRecord> accounts = new HashMap<>();

    public static SchalOsAccountState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(TYPE);
    }

    public static SchalOsAccountState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        SchalOsAccountState state = new SchalOsAccountState();
        NbtCompound stored = nbt.getCompound("accounts").orElseGet(NbtCompound::new);
        for (String key : stored.getKeys()) {
            try {
                UUID playerId = UUID.fromString(key);
                NbtCompound data = stored.getCompound(key).orElseGet(NbtCompound::new);
                String username = data.getString("username").orElse("");
                String salt = data.getString("salt").orElse("");
                String hash = data.getString("password_hash").orElse("");
                if (!username.isBlank() && !salt.isBlank() && !hash.isBlank()) {
                    state.accounts.put(playerId, new AccountRecord(username, salt, hash));
                }
            } catch (IllegalArgumentException ignored) {
                // Skip malformed records without preventing the world from loading.
            }
        }
        return state;
    }

    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        NbtCompound stored = new NbtCompound();
        accounts.forEach((playerId, account) -> {
            NbtCompound data = new NbtCompound();
            data.putString("username", account.username());
            data.putString("salt", account.salt());
            data.putString("password_hash", account.passwordHash());
            stored.put(playerId.toString(), data);
        });
        nbt.put("accounts", stored);
        return nbt;
    }

    public boolean hasAccount(UUID playerId) {
        return accounts.containsKey(playerId);
    }

    public String username(UUID playerId) {
        AccountRecord account = accounts.get(playerId);
        return account == null ? "" : account.username();
    }

    public boolean usernameTaken(String username) {
        String wanted = normalize(username);
        return accounts.values().stream().anyMatch(account -> normalize(account.username()).equals(wanted));
    }

    public boolean createAccount(UUID playerId, String username, char[] password) {
        String cleanName = username == null ? "" : username.trim();
        if (accounts.containsKey(playerId) || !validUsername(cleanName) || password == null
                || password.length < 8 || password.length > 128 || usernameTaken(cleanName)) {
            return false;
        }

        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        String encodedSalt = toHex(salt);
        String encodedHash = toHex(hashPassword(password, salt));
        accounts.put(playerId, new AccountRecord(cleanName, encodedSalt, encodedHash));
        markDirty();
        return true;
    }

    public boolean authenticate(UUID playerId, char[] password) {
        AccountRecord account = accounts.get(playerId);
        if (account == null || password == null || password.length > 128) return false;

        byte[] salt = fromHex(account.salt());
        byte[] expected = fromHex(account.passwordHash());
        if (salt == null || expected == null) return false;
        byte[] actual = hashPassword(password, salt);
        return MessageDigest.isEqual(expected, actual);
    }

    private static boolean validUsername(String username) {
        if (username.length() < 3 || username.length() > 16) return false;
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (!(Character.isLetterOrDigit(c) || c == '_' || c == '-')) return false;
        }
        return true;
    }

    private static String normalize(String username) {
        return username.trim().toLowerCase(Locale.ROOT);
    }

    private static byte[] hashPassword(char[] password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("SchalOS password hashing is unavailable", exception);
        } finally {
            spec.clearPassword();
        }
    }

    private static String toHex(byte[] bytes) {
        StringBuilder result = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) result.append(String.format(Locale.ROOT, "%02x", value & 0xFF));
        return result.toString();
    }

    private static byte[] fromHex(String value) {
        if ((value.length() & 1) != 0) return null;
        byte[] result = new byte[value.length() / 2];
        try {
            for (int i = 0; i < result.length; i++) {
                result[i] = (byte) Integer.parseInt(value.substring(i * 2, i * 2 + 2), 16);
            }
            return result;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private record AccountRecord(String username, String salt, String passwordHash) {}
}
