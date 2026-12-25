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

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Persistent, lightweight records for the simulated citizens.
 * These records persist citizen identity, profession, personality and logical activity.
 */
public final class CitizenState extends PersistentState {
    private static final String STATE_ID = "schal_space_program_citizens";
    private static final Codec<CitizenState> CODEC = Codec.PASSTHROUGH.xmap(
                dynamic -> CitizenState.fromNbt((NbtCompound) dynamic.convert(NbtOps.INSTANCE).getValue(), null),
                state -> new Dynamic<>(NbtOps.INSTANCE, state.writeNbt(new NbtCompound(), null))
        );
        private static final PersistentStateType<CitizenState> TYPE =
                new PersistentStateType<>("schal_space_program_citizens", CitizenState::new, CODEC, DataFixTypes.LEVEL);

    private final Map<UUID, CitizenRecord> citizens = new HashMap<>();
    private final List<UUID> citizenOrder = new ArrayList<>();
    private int simulationCursor;

    public static CitizenState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(TYPE);
    }

    public static CitizenState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        CitizenState state = new CitizenState();
        NbtCompound stored = nbt.getCompound("citizens").orElseGet(NbtCompound::new);
        for (String key : stored.getKeys()) {
            try {
                UUID id = UUID.fromString(key);
                NbtCompound data = stored.getCompound(key).orElseGet(NbtCompound::new);
                CitizenRecord citizen = new CitizenRecord(
                        id,
                        data.getString("name").orElse(""),
                        data.getString("profession").orElse(""),
                        Math.max(1, data.getInt("level").orElse(1)),
                        Math.max(0, data.getInt("experience").orElse(0)),
                        data.getString("activity").orElse("working"),
                        Math.max(0L, data.getLong("last_simulated_tick").orElse(0L)),
                        data.contains("personality") ? data.getString("personality").orElse(CitizenSchedule.personality(id)) : CitizenSchedule.personality(id),
                        data.contains("sociability") ? data.getInt("sociability").orElse(CitizenSchedule.sociability(id)) : CitizenSchedule.sociability(id),
                        data.contains("curiosity") ? data.getInt("curiosity").orElse(CitizenSchedule.curiosity(id)) : CitizenSchedule.curiosity(id),
                        data.contains("ambition") ? data.getInt("ambition").orElse(CitizenSchedule.ambition(id)) : CitizenSchedule.ambition(id),
                        data.contains("helpfulness") ? data.getInt("helpfulness").orElse(CitizenSchedule.helpfulness(id)) : CitizenSchedule.helpfulness(id)
                );
                state.citizens.put(id, citizen);
                state.citizenOrder.add(id);
            } catch (IllegalArgumentException ignored) {
                // Ignore malformed citizen IDs so one bad record cannot block world loading.
            }
        }
        state.simulationCursor = Math.max(0, nbt.getInt("simulation_cursor").orElse(0));
        return state;
    }

    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        NbtCompound stored = new NbtCompound();
        citizens.forEach((id, citizen) -> {
            NbtCompound data = new NbtCompound();
            data.putString("name", citizen.name());
            data.putString("profession", citizen.profession());
            data.putInt("level", citizen.level());
            data.putInt("experience", citizen.experience());
            data.putString("activity", citizen.activity());
            data.putLong("last_simulated_tick", citizen.lastSimulatedTick());
            data.putString("personality", citizen.personality());
            data.putInt("sociability", citizen.sociability());
            data.putInt("curiosity", citizen.curiosity());
            data.putInt("ambition", citizen.ambition());
            data.putInt("helpfulness", citizen.helpfulness());
            stored.put(id.toString(), data);
        });
        nbt.put("citizens", stored);
        nbt.putInt("simulation_cursor", simulationCursor);
        return nbt;
    }

    public UUID createCitizen(String name, String profession) {
        UUID id = UUID.randomUUID();
        citizens.put(id, new CitizenRecord(
                id, name, profession, 1, 0, "working", 0, CitizenSchedule.personality(id),
                CitizenSchedule.sociability(id), CitizenSchedule.curiosity(id),
                CitizenSchedule.ambition(id), CitizenSchedule.helpfulness(id)
        ));
        citizenOrder.add(id);
        markDirty();
        return id;
    }

    public Collection<CitizenRecord> getCitizens() {
        return List.copyOf(citizens.values());
    }

    /**
     * Processes only a small, rotating batch. No chunk scans, entity searches or pathfinding occur here.
     */
    public int simulateBatch(long worldTick, long timeOfDay, int budget) {
        if (citizens.isEmpty() || budget <= 0) return 0;

        int processed = Math.min(budget, citizenOrder.size());
        for (int i = 0; i < processed; i++) {
            int index = Math.floorMod(simulationCursor++, citizenOrder.size());
            CitizenRecord old = citizens.get(citizenOrder.get(index));
            if (old == null) continue;
            if (worldTick - old.lastSimulatedTick() < 100) continue;

            String activity = CitizenSchedule.activity(
                    old.profession(), timeOfDay, old.sociability(), old.curiosity(),
                    old.ambition(), old.helpfulness()
            );
            citizens.put(old.id(), new CitizenRecord(
                    old.id(), old.name(), old.profession(), old.level(),
                    old.experience(), activity, worldTick, old.personality(),
                    old.sociability(), old.curiosity(), old.ambition(), old.helpfulness()
            ));
            markDirty();
        }
        simulationCursor = Math.floorMod(simulationCursor, Math.max(1, citizenOrder.size()));
        return processed;
    }

    public record CitizenRecord(
            UUID id,
            String name,
            String profession,
            int level,
            int experience,
            String activity,
            long lastSimulatedTick,
            String personality,
            int sociability,
            int curiosity,
            int ambition,
            int helpfulness
    ) {}
}
