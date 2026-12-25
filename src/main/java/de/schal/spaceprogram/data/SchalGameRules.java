package de.schal.spaceprogram.data;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRule;

/**
 * Gamerules used by SchalOS services.
 */
public final class SchalGameRules {
    private SchalGameRules() {
    }

    /**
     * Forces class initialization so the gamerule is registered during mod startup.
     */
    public static void initialize() {
    }

    /**
     * When enabled, the free tier of Schal Music may show in-game advertisements.
     * Premium remains ad-free regardless of this setting.
     */
    public static final GameRule<Boolean> SCHAL_MUSIC_ADS =
            GameRuleBuilder.forBoolean(true)
                    .buildAndRegister(Identifier.of("schal_space_program", "schal_music_ads"));

    /**
     * Returns whether Schal Music is allowed to display advertisements in this world.
     */
    public static boolean areMusicAdsEnabled(World world) {
        return world instanceof ServerWorld serverWorld
                ? serverWorld.getGameRules().getValue(SCHAL_MUSIC_ADS)
                : true;
    }
}
