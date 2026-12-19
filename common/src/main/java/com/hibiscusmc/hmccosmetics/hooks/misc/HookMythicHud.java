package com.hibiscusmc.hmccosmetics.hooks.misc;

import com.hibiscusmc.hmccosmetics.api.events.PlayerWardrobeEnterEvent;
import com.hibiscusmc.hmccosmetics.api.events.PlayerWardrobeLeaveEvent;
import com.hibiscusmc.hmccosmetics.config.Settings;
import io.lumine.mythichud.api.HudHolder;
import io.lumine.mythichud.api.element.layout.HudLayout;
import io.lumine.mythichud.api.hud.active.element.ActiveLayout;
import me.lojosho.hibiscuscommons.hooks.Hook;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class HookMythicHud extends Hook {

    private final Map<UUID, List<HudLayout>> hiddenLayouts = new ConcurrentHashMap<>();

    public HookMythicHud() {
        super("MythicHUD");
        setActive(true);
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onPlayerEnterWardrobe(@NotNull PlayerWardrobeEnterEvent event) {
        if (!Settings.isWardrobeHideMythicHud()) return;
        Player player = event.getUser().getPlayer();
        if (!HudHolder.has(player)) return;
        HudHolder holder = HudHolder.get(player);

        List<HudLayout> removed = new ArrayList<>();
        for (ActiveLayout active : List.copyOf(holder.getActiveLayouts())) {
            if (holder.removeLayout(active.getParent())) removed.add(active.getParent());
        }
        if (removed.isEmpty()) return;

        hiddenLayouts.put(player.getUniqueId(), removed);
        holder.send();
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onPlayerLeaveWardrobe(@NotNull PlayerWardrobeLeaveEvent event) {
        restore(event.getUser().getPlayer());
    }

    // MythicHUD drops the holder on quit before the wardrobe is left, and removed layouts are persisted on the player
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerQuit(@NotNull PlayerQuitEvent event) {
        restore(event.getPlayer());
    }

    private void restore(Player player) {
        if (player == null) return;
        List<HudLayout> layouts = hiddenLayouts.remove(player.getUniqueId());
        if (layouts == null || !HudHolder.has(player)) return;
        HudHolder holder = HudHolder.get(player);

        layouts.forEach(holder::addLayout);
        holder.update();
    }
}
