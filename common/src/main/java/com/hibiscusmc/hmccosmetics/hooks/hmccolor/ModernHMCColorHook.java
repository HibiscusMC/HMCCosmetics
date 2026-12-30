package com.hibiscusmc.hmccosmetics.hooks.hmccolor;

import com.hibiscusmc.hmccolor.HMCColorAPI;
import com.hibiscusmc.hmccosmetics.gui.special.DyeMenu;
import com.hibiscusmc.hmccosmetics.gui.special.impl.HMCColorDyeMenu;
import org.bukkit.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

/**
 * Hook for HMCColor 3.x.
 */
public class ModernHMCColorHook implements HMCColorHook {

    @Override
    public @NotNull DyeMenu createDyeMenu() {
        return new HMCColorDyeMenu();
    }

    @Override
    public @NotNull Set<String> getColorNames() {
        return HMCColorAPI.instance().colorNames();
    }

    @Override
    public @Nullable Color getNamedColor(@NotNull String name) {
        return HMCColorAPI.instance().namedColor(name);
    }
}