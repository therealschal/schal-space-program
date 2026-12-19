package de.schal.spaceprogram.data;

import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class PlayerDataState extends PersistentState {
    private static final String STATE_ID = "schal_space_program_players";
    private static final Type<PlayerDataState> TYPE =
            new Type<>(PlayerDataState::new, PlayerDataState::fromNbt, DataFixTypes.LEVEL);
    private final Map<UUID, PlayerRecord> players = new HashMap<>();

    public static PlayerDataState get(ServerPlayerEntity player) {
        MinecraftServer server = player.getServer();
        return server.getOverworld().getPersistentStateManager().getOrCreate(TYPE, STATE_ID);
    }

    public static PlayerDataState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        PlayerDataState state = new PlayerDataState();
        NbtCompound storedPlayers = nbt.getCompound("players");
        for (String key : storedPlayers.getKeys()) {
            try {
                UUID uuid = UUID.fromString(key);
                NbtCompound entry = storedPlayers.getCompound(key);
                PlayerRecord record = new PlayerRecord();
                record.credits = Math.max(0, entry.getInt("credits"));
                record.job = entry.getString("job");
                record.jobXp = Math.max(0, entry.getInt("job_xp"));
                record.cargoOrderStage = Math.max(0, Math.min(2, entry.getInt("cargo_order_stage")));
                state.players.put(uuid, record);
            } catch (IllegalArgumentException ignored) {
                // Ignore malformed player keys.
            }
        }
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        NbtCompound storedPlayers = new NbtCompound();
        players.forEach((uuid, record) -> {
            NbtCompound entry = new NbtCompound();
            entry.putInt("credits", record.credits);
            entry.putString("job", record.job);
            entry.putInt("job_xp", record.jobXp);
            entry.putInt("cargo_order_stage", record.cargoOrderStage);
            storedPlayers.put(uuid.toString(), entry);
        });
        nbt.put("players", storedPlayers);
        return nbt;
    }

    private PlayerRecord record(UUID uuid) {
        return players.computeIfAbsent(uuid, ignored -> new PlayerRecord());
    }
    public int getCredits(UUID uuid) { return record(uuid).credits; }
    public void addCredits(UUID uuid, int amount) {
        PlayerRecord r = record(uuid);
        r.credits = Math.max(0, r.credits + amount);
        markDirty();
    }
    public String getJob(UUID uuid) { return record(uuid).job; }
    public void setJob(UUID uuid, String job) {
        record(uuid).job = job;
        markDirty();
    }
    public void addJobXp(UUID uuid, int amount) {
        PlayerRecord r = record(uuid);
        r.jobXp = Math.max(0, r.jobXp + amount);
        markDirty();
    }
    public int getCargoOrderStage(UUID uuid) { return record(uuid).cargoOrderStage; }
    public void setCargoOrderStage(UUID uuid, int stage) {
        record(uuid).cargoOrderStage = Math.max(0, Math.min(2, stage));
        markDirty();
    }

    private static final class PlayerRecord {
        private int credits;
        private String job = "none";
        private int jobXp;
        private int cargoOrderStage;
    }
}
