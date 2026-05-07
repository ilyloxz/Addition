package org.polyfrost.example.config;

import cc.polyfrost.oneconfig.config.annotations.Slider;
import org.polyfrost.example.Addition;
import cc.polyfrost.oneconfig.config.Config;
import cc.polyfrost.oneconfig.config.annotations.Switch;
import cc.polyfrost.oneconfig.config.data.Mod;
import cc.polyfrost.oneconfig.config.data.ModType;
import cc.polyfrost.oneconfig.config.data.OptionSize;

public class ModConfig extends Config {
    @Switch(
            name = "No jump delay",
            size = OptionSize.DUAL
    )
    public static boolean ndj = false;

    @Slider(
            name = "Jump ticks",
            min = 0, max = 10,
            step = 1
    )
    public static int jumpTicks = 3;

    @Switch(
            name = "Show nametags on shift"
    )
    public static boolean nametagsOnShift = false;

    @Switch(
            name = "Show invisible player nametags"
    )
    public static boolean invisNametags = false;

    @Switch(
            name = "Extend nametag range"
    )
    public static boolean extendNametagRange = false;

    @Switch(
            name = "Show nametags behind walls"
    )
    public static boolean nametagsThroughWalls = false;

    // Team Color Hitboxes
    @Switch(
            name = "Team Color Hitboxes",
            size = OptionSize.DUAL,
            category = "Hitboxes"
    )
    public static boolean teamHitboxes = false;

    @Slider(
            name = "Hitbox Line Width",
            min = 1, max = 5,
            step = 1,
            category = "Hitboxes"
    )
    public static int hitboxLineWidth = 2;

    @Slider(
            name = "Hitbox Opacity (%)",
            min = 10, max = 100,
            step = 5,
            category = "Hitboxes"
    )
    public static int hitboxOpacity = 75;

    @Switch(
            name = "Show Hitbox Through Walls",
            category = "Hitboxes"
    )
    public static boolean hitboxThroughWalls = false;

    @Switch(
            name = "Show Own Team Hitbox",
            category = "Hitboxes"
    )
    public static boolean hitboxShowOwnTeam = true;

    @Switch(
            name = "Show Invisible Players",
            category = "Hitboxes"
    )
    public static boolean hitboxShowInvisible = false;

    @Switch(
            name = "Eye Line",
            category = "Hitboxes"
    )
    public static boolean hitboxEyeLine = true;

    @Switch(
            name = "Filled Hitbox",
            category = "Hitboxes"
    )
    public static boolean hitboxFilled = false;

    @Slider(
            name = "Fill Opacity (%)",
            min = 5, max = 50,
            step = 5,
            category = "Hitboxes"
    )
    public static int hitboxFillOpacity = 20;

    public ModConfig() {
        super(new Mod(Addition.NAME, ModType.UTIL_QOL), Addition.MODID + ".json");
        initialize();
        addDependency("jumpTicks", "ndj");
        addDependency("hitboxLineWidth", "teamHitboxes");
        addDependency("hitboxOpacity", "teamHitboxes");
        addDependency("hitboxThroughWalls", "teamHitboxes");
        addDependency("hitboxShowOwnTeam", "teamHitboxes");
        addDependency("hitboxShowInvisible", "teamHitboxes");
        addDependency("hitboxEyeLine", "teamHitboxes");
        addDependency("hitboxFilled", "teamHitboxes");
        addDependency("hitboxFillOpacity", "hitboxFilled");
    }
}

