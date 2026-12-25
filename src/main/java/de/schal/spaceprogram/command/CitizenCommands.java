package de.schal.spaceprogram.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import de.schal.spaceprogram.data.CitizenState;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.command.CommandManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.text.Text;

import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

/**
 * Administrative tools for creating and inspecting persistent space-program citizens.
 * Spawned citizens currently use the vanilla villager as their visible, pathfinding body.
 */
public final class CitizenCommands {
    private static final Set<String> PROFESSIONS = Set.of(
            "commander", "first_officer", "navigator", "communications",
            "engineer", "mechanic", "systems_operator", "refueler",
            "turret_operator", "security", "tactical",
            "cargo", "quartermaster", "passenger_attendant", "trader",
            "medic", "rescue_worker", "search_operator",
            "atc", "dock_worker", "station_operator", "explorer",
            "pilot"
    );

    private static final RegistryKey<World> SPACE_WORLD = RegistryKey.of(
            RegistryKeys.WORLD, Identifier.of("schal_space_program", "space"));

    private CitizenCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(literal("spp")
                    .then(literal("space").requires(CommandManager.requirePermissionLevel(CommandManager.GAMEMASTERS_CHECK))
                            .executes(context -> teleportToSpace(context.getSource())))
                    .then(literal("industries").requires(CommandManager.requirePermissionLevel(CommandManager.GAMEMASTERS_CHECK))
                            .executes(context -> teleportToIndustries(context.getSource())))
                    .then(literal("zenithpolis").requires(CommandManager.requirePermissionLevel(CommandManager.GAMEMASTERS_CHECK))
                            .executes(context -> teleportToZenithpolis(context.getSource())))
                    .then(literal("npc").requires(source -> source.hasPermissionLevel(2))
                            .then(literal("create")
                                    .then(argument("name", StringArgumentType.string())
                                            .then(argument("profession", StringArgumentType.word())
                                                    .executes(context -> createRecord(
                                                            context.getSource(),
                                                            StringArgumentType.getString(context, "name"),
                                                            StringArgumentType.getString(context, "profession")
                                                    )))))
                            .then(literal("spawn")
                                    .then(argument("name", StringArgumentType.string())
                                            .then(argument("profession", StringArgumentType.word())
                                                    .executes(context -> spawnCitizen(
                                                            context.getSource(),
                                                            StringArgumentType.getString(context, "name"),
                                                            StringArgumentType.getString(context, "profession")
                                                    )))))
                            .then(literal("list").executes(context -> list(context.getSource()))))
            );
        });
    }

    private static int teleportToSpace(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerWorld space = source.getServer().getWorld(SPACE_WORLD);
        if (space == null) {
            source.sendError(Text.literal("Die Weltraumdimension ist nicht verfügbar."));
            return 0;
        }
        var player = source.getPlayerOrThrow();
        player.teleport(space, 110.5, 96.0, 0.5, java.util.Set.of(), player.getYaw(), player.getPitch(), false);
        source.sendFeedback(() -> Text.literal("Willkommen in der Weltraumdimension. ASTRAL SPACE HUB befindet sich in deiner Nähe."), false);
        return 1;
    }

    private static int teleportToIndustries(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerWorld overworld = source.getServer().getOverworld();
        BlockPos spawn = overworld.getSpawnPoint().getPos();
        int centerX = spawn.getX() + 952;
        int centerZ = spawn.getZ();
        int groundY = overworld.getTopY(Heightmap.Type.WORLD_SURFACE, centerX - 602, centerZ);
        var player = source.getPlayerOrThrow();
        player.teleport(overworld, centerX + 0.5, groundY + 2.0, centerZ - 90 + 0.5,
                java.util.Set.of(), player.getYaw(), player.getPitch(), false);
        source.sendFeedback(() -> Text.literal(
                "Schal Industries: Der Campus wird beim Laden der umliegenden Chunks abschnittsweise generiert."
        ), false);
        return 1;
    }

    private static int teleportToZenithpolis(ServerCommandSource source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerWorld overworld = source.getServer().getOverworld();
        BlockPos spawn = overworld.getSpawnPoint().getPos();
        int centerX = spawn.getX() + 350;
        int centerZ = spawn.getZ();
        int groundY = overworld.getTopY(Heightmap.Type.WORLD_SURFACE, centerX, centerZ);
        var player = source.getPlayerOrThrow();
        player.teleport(overworld, centerX + 0.5D, groundY + 2.0D, centerZ + 0.5D,
                java.util.Set.of(), player.getYaw(), player.getPitch(), false);
        source.sendFeedback(() -> Text.literal(
                "Willkommen in Zenithpolis. Die Stadt wird abschnittsweise generiert; NPC-Bewohner und Luftverkehr starten im Zentrum."
        ), false);
        return 1;
    }

    private static String normalizeProfession(String rawProfession) {
        return rawProfession.toLowerCase(Locale.ROOT);
    }

    private static boolean isValidProfession(ServerCommandSource source, String profession) {
        if (PROFESSIONS.contains(profession)) return true;
        source.sendError(Text.literal(
                "Unbekannter Beruf. Erlaubt: " + String.join(", ", PROFESSIONS) + "."
        ));
        return false;
    }

    private static int createRecord(ServerCommandSource source, String name, String rawProfession) {
        String profession = normalizeProfession(rawProfession);
        if (!isValidProfession(source, profession)) return 0;

        UUID id = CitizenState.get(source.getServer()).createCitizen(name, profession);
        source.sendFeedback(() -> Text.literal(
                "Bürgerdatensatz erstellt: " + name + " (" + profession + "), ID " + id
        ), true);
        return 1;
    }

    private static int spawnCitizen(ServerCommandSource source, String name, String rawProfession) {
        String profession = normalizeProfession(rawProfession);
        if (!isValidProfession(source, profession)) return 0;

        // A vanilla villager gives the first citizen implementation a visible body
        // and normal Minecraft navigation without introducing expensive custom AI.
        VillagerEntity villager = EntityType.VILLAGER.create(source.getWorld(), net.minecraft.entity.SpawnReason.COMMAND);
        if (villager == null) {
            source.sendError(Text.literal("Der Bewohner konnte nicht erstellt werden."));
            return 0;
        }

        var position = source.getPosition();
        villager.refreshPositionAndAngles(
                position.getX(),
                position.getY(),
                position.getZ(),
                source.getRotation().y,
                0.0F
        );
        villager.setCustomName(Text.literal(name));
        villager.setCustomNameVisible(true);

        if (!source.getWorld().spawnEntity(villager)) {
            source.sendError(Text.literal("Der Bewohner konnte nicht in der Welt platziert werden."));
            return 0;
        }

        UUID id = CitizenState.get(source.getServer()).createCitizen(name, profession);
        villager.addCommandTag("spp_citizen:" + id);
        villager.addCommandTag("spp_profession:" + profession);

        source.sendFeedback(() -> Text.literal(
                "Bewohner gespawnt: " + name + " | Beruf: " + profession + " | Bürger-ID: " + id
        ), true);
        return 1;
    }

    private static int list(ServerCommandSource source) {
        var citizens = CitizenState.get(source.getServer()).getCitizens();
        source.sendFeedback(() -> Text.literal("Gespeicherte Bürger: " + citizens.size()), false);
        citizens.stream().limit(20).forEach(citizen ->
                source.sendFeedback(() -> Text.literal(
                        citizen.name() + " | " + citizen.profession() + " | " +
                                citizen.personality() + " | Level " + citizen.level() +
                                " | Sozial " + citizen.sociability() +
                                " | Neugier " + citizen.curiosity() +
                                " | Ehrgeiz " + citizen.ambition() +
                                " | Hilfsbereitschaft " + citizen.helpfulness() +
                                " | " + citizen.activity()
                ), false)
        );
        return citizens.size();
    }
}
