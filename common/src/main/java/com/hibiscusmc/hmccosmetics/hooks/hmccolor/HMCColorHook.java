package com.hibiscusmc.hmccosmetics.hooks.hmccolor;

import com.hibiscusmc.hmccosmetics.gui.special.DyeMenu;
import org.bukkit.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

/**
 * Access to the installed HMCColor version, whose API differs between 2.x and 3.x.
 */
public interface HMCColorHook {

    /**
     * Creates a dye menu that opens the menu of the installed HMCColor version.
     */
    @NotNull
    DyeMenu createDyeMenu();

    /**
     * The names of the colors configured in HMCColor.
     */
    @NotNull
    Set<String> getColorNames();

    /**
     * The base color with that name, or null if there's none.
     */
    @Nullable
    Color getNamedColor(@NotNull String name);
}