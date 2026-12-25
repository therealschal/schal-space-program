package de.schal.spaceprogram;

import de.schal.spaceprogram.block.ModBlocks;
import de.schal.spaceprogram.command.CreditCommands;
import de.schal.spaceprogram.command.CitizenCommands;
import de.schal.spaceprogram.data.CitizenSimulation;
import de.schal.spaceprogram.data.SchalGameRules;
import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import de.schal.spaceprogram.network.ShuttleRoutePayload;
import de.schal.spaceprogram.item.ModItems;
import de.schal.spaceprogram.data.SchalOsAccountState;
import de.schal.spaceprogram.network.SchalOsAccountPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import de.schal.spaceprogram.worldgen.MoonChunkGenerator;
import de.schal.spaceprogram.worldgen.SpaceChunkGenerator;
import de.schal.spaceprogram.worldgen.SchalIndustriesGenerator;
import de.schal.spaceprogram.worldgen.ZenithpolisGenerator;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public final class SchalSpaceProgram implements ModInitializer {
    public static final String MOD_ID = "schal_space_program";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(MOD_ID);
    private static final RegistryKey<World> MOON_WORLD = RegistryKey.of(
            RegistryKeys.WORLD, Identifier.of(MOD_ID, "moon"));

    @Override
    public void onInitialize() {
        SchalGameRules.initialize();
        ModBlocks.register();
        ModEntities.register();
        ModItems.register();
        Registry.register(Registries.CHUNK_GENERATOR,
                Identifier.of(MOD_ID, "moon"), MoonChunkGenerator.CODEC);
        Registry.register(Registries.CHUNK_GENERATOR,
                Identifier.of(MOD_ID, "space"), SpaceChunkGenerator.CODEC);
        ModScreenHandlers.register();
        PayloadTypeRegistry.playC2S().register(SchalOsAccountPayload.ID, SchalOsAccountPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(ShuttleRoutePayload.ID, ShuttleRoutePayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ShuttleRoutePayload.ID, (payload, context) ->
                context.server().execute(() -> {
                    var player = context.player();
                    var entity = player.getEntityWorld().getEntityById(payload.entityId());
                    if (entity instanceof PassengerShuttleEntity shuttle
                            && shuttle.requestRoute(player, payload.destination())) {
                        player.sendMessage(net.minecraft.text.Text.literal(
                                "Flug bestätigt. Bitte an Bord bleiben."), false);
                    } else {
                        player.sendMessage(net.minecraft.text.Text.literal(
                                "Flug konnte nicht gestartet werden. Prüfe, ob das Shuttle gelandet ist."), false);
                    }
                })
        );
        ServerPlayNetworking.registerGlobalReceiver(SchalOsAccountPayload.ID, (payload, context) ->
                context.server().execute(() -> {
                    var player = context.player();
                    SchalOsAccountState accounts = SchalOsAccountState.get(context.server());
                    if ("register".equals(payload.action())) {
                        boolean created = accounts.createAccount(player.getUuid(), payload.username(),
                                payload.password().toCharArray());
                        player.sendMessage(net.minecraft.text.Text.translatable(created
                                ? "message.schal_space_program.account_created"
                                : "message.schal_space_program.account_creation_failed"), false);
                    } else if ("login".equals(payload.action())) {
                        boolean nameMatches = accounts.hasAccount(player.getUuid())
                                && accounts.username(player.getUuid()).equals(payload.username().trim());
                        boolean authenticated = nameMatches
                                && accounts.authenticate(player.getUuid(), payload.password().toCharArray());
                        player.sendMessage(net.minecraft.text.Text.translatable(authenticated
                                ? "message.schal_space_program.login_success"
                                : "message.schal_space_program.login_failed"), false);
                    }
                })
        );
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(
                entries -> {
                    entries.add(ModBlocks.JOB_TERMINAL_ITEM);
                    entries.add(ModBlocks.HOME_LAPTOP_ITEM);
                    entries.add(ModBlocks.WIFI_ROUTER_ITEM);
                    entries.add(ModItems.SIM_CARD);
                    entries.add(ModItems.SHUTTLE_CALL);
                }
        );
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(
                entries -> {
                    entries.add(ModBlocks.LUNAR_REGOLITH_ITEM);
                    entries.add(ModBlocks.MOON_STONE_ITEM);
                }
        );
        CreditCommands.register();
        CitizenCommands.register();
        CitizenSimulation.register();
        SchalIndustriesGenerator.register();
        ZenithpolisGenerator.register();

        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (MOON_WORLD.equals(world.getRegistryKey())) {
                world.setWeather(12_000, 0, false, false);
            }
        });

        LOGGER.info("Schal Space Program initialised.");
    }
}
