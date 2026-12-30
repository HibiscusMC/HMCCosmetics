package com.hibiscusmc.hmccosmetics.gui.special.impl;

import com.hibiscusmc.hmccolor.HMCColorAPI;
import com.hibiscusmc.hmccolor.menu.MenuRequest;
import com.hibiscusmc.hmccosmetics.HMCCosmeticsPlugin;
import com.hibiscusmc.hmccosmetics.config.Settings;
import com.hibiscusmc.hmccosmetics.cosmetic.Cosmetic;
import com.hibiscusmc.hmccosmetics.cosmetic.CosmeticHolder;
import com.hibiscusmc.hmccosmetics.gui.special.DyeMenu;
import me.lojosho.hibiscuscommons.hooks.Hooks;
import me.lojosho.hibiscuscommons.util.AdventureUtils;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Dye menu for HMCColor 3.x, which places the slots with its own config.
 */
public class HMCColorDyeMenu implements DyeMenu {

    @Override
    public void openMenu(@NotNull Player viewer, @NotNull CosmeticHolder cosmeticHolder, @NotNull Cosmetic cosmetic) {
        ItemStack originalItem = cosmetic.getItem();
        if (originalItem == null || !cosmetic.isDyeable()) {
            return;
        }

        MenuRequest request = MenuRequest.builder()
                .title(AdventureUtils.MINI_MESSAGE.deserialize(Hooks.processPlaceholders(viewer, Settings.getDyeMenuName())))
                .preview(originalItem)
                .onSelect(color -> addCosmetic(cosmeticHolder, cosmetic, color))
                .build();

        HMCColorAPI.instance().openColorMenu(viewer, request);
    }

    @Override
    public void reload() {
    }

    private void addCosmetic(@NotNull CosmeticHolder cosmeticHolder, @NotNull Cosmetic cosmetic, @NotNull Color color) {
        cosmeticHolder.addCosmetic(cosmetic, color);
        Bukkit.getScheduler().runTaskLater(HMCCosmeticsPlugin.getInstance(), () -> cosmeticHolder.updateCosmetic(cosmetic.getSlot()), 2);
    }
}