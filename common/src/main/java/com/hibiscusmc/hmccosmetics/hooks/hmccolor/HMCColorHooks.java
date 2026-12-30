package com.hibiscusmc.hmccosmetics.hooks.hmccolor;

import me.lojosho.hibiscuscommons.hooks.Hooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Finds the {@link HMCColorHook} for the installed HMCColor version.
 */
public class HMCColorHooks {
    private static final String MODERN_API_CLASS = "com.hibiscusmc.hmccolor.HMCColorAPI";

    private static HMCColorHook hook;

    /**
     * The hook matching the installed HMCColor version, or null if HMCColor isn't active.
     */
    public static @Nullable HMCColorHook getActiveHook() {
        if (!Hooks.isActiveHook("HMCColor")) {
            return null;
        }

        if (hook == null) {
            hook = createHook();
        }

        return hook;
    }

    private static @NotNull HMCColorHook createHook() {
        try {
            Class.forName(MODERN_API_CLASS, false, HMCColorHooks.class.getClassLoader());
        } catch (ClassNotFoundException e) {
            return new LegacyHMCColorHook();
        }

        return new ModernHMCColorHook();
    }
}