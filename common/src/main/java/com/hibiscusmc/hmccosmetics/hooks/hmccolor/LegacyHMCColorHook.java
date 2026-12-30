package com.hibiscusmc.hmccosmetics.hooks.hmccolor;

import com.hibiscusmc.hmccolor.HMCColorConfig;
import com.hibiscusmc.hmccolor.HMCColorContextKt;
import com.hibiscusmc.hmccosmetics.gui.special.DyeMenu;
import com.hibiscusmc.hmccosmetics.gui.special.impl.LegacyHMCColorDyeMenu;
import org.bukkit.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

/**
 * Hook for HMCColor 2.x.
 */
public class LegacyHMCColorHook implements HMCColorHook {

    @Override
    public @NotNull DyeMenu createDyeMenu() {
        return new LegacyHMCColorDyeMenu();
    }

    @Override
    public @NotNull Set<String> getColorNames() {
        return HMCColorContextKt.getHmcColor().getConfig().getColors().keySet();
    }

    @Override
    public @Nullable Color getNamedColor(@NotNull String name) {
        HMCColorConfig.Colors colors = HMCColorContextKt.getHmcColor().getConfig().getColors().get(name);
        if (colors == null) {
            return null;
        }

        return colors.getBaseColor().getColor();
    }
}