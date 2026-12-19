package de.schal.spaceprogram.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import de.schal.spaceprogram.data.CitizenState;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import java.util.Locale;
import java.util.Set;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public final class CitizenCommands {
    private static final Set<String> PROFESSIONS = Set.of(
            "cargo", "mechanic", "medic", "security", "pilot", "explorer"
    );

    private CitizenCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(literal("spp")
                        .then(literal("npc").requires(source -> source.hasPermissionLevel(2))
                                .then(literal("create")
                                        .then(argument("name", StringArgumentType.word())
                                                .then(argument("profession", StringArgumentType.word())
                                                        .executes(context -> create(
                                                                context.getSource(),
                                                                StringArgumentType.getString(context, "name"),
                                                                StringArgumentType.getString(context, "profession")
                                                        )))))
                                .then(literal("list").executes(context -> list(context.getSource()))))
                )
        );
    }

    private static int create(ServerCommandSource source, String name, String rawProfession) {
        String profession = rawProfession.toLowerCase(Locale.ROOT);
        if (!PROFESSIONS.contains(profession)) {
            source.sendError(Text.literal("Unbekannter Beruf. Erlaubt: cargo, mechanic, medic, security, pilot, explorer."));
            return 0;
        }

        var id = CitizenState.get(source.getServer()).createCitizen(name, profession);
        source.sendFeedback(() -> Text.literal("Bürger erstellt: " + name + " (" + profession + "), ID " + id), true);
        return 1;
    }

    private static int list(ServerCommandSource source) {
        var citizens = CitizenState.get(source.getServer()).getCitizens();
        source.sendFeedback(() -> Text.literal("Gespeicherte Bürger: " + citizens.size()), false);
        citizens.stream().limit(20).forEach(citizen ->
                source.sendFeedback(() -> Text.literal(
                        citizen.name() + " | " + citizen.profession() + " | Level " +
                                citizen.level() + " | " + citizen.activity()
                ), false)
        );
        return citizens.size();
    }
}
