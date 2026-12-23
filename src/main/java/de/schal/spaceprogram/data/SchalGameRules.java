package de.schal.spaceprogram.data;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;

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
    public static final GameRules.Key<GameRules.BooleanRule> SCHAL_MUSIC_ADS =
            GameRuleRegistry.register(
                    "schalMusicAds",
                    GameRules.Category.MISC,
                    GameRuleFactory.createBooleanRule(true)
            );

    /**
     * Returns whether Schal Music is allowed to display advertisements in this world.
     */
    public static boolean areMusicAdsEnabled(World world) {
        return world.getGameRules().getBoolean(SCHAL_MUSIC_ADS);
    }
}
