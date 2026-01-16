package com.example.deathlogger;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Plugin: DeathLogger
 * Purpose: Logs player death events to console for later processing.
 * Notes: Built for Paper 1.21.x (Java 21).
 */

public final class DeathLoggerPlugin extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("DeathLogger enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("DeathLogger disabled");
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        String name = event.getEntity().getName();
        String uuid = event.getEntity().getUniqueId().toString();
        String world = event.getEntity().getWorld().getName();
        String cause = event.getEntity().getLastDamageCause() != null
                ? event.getEntity().getLastDamageCause().getCause().toString()
                : "UNKNOWN";
        String msg = event.getDeathMessage();
        if (msg == null) {
            msg = "";
        }
        getLogger().info("[PLAN-DEATH] player=" + name + " uuid=" + uuid + " world=" + world + " cause=" + cause + " msg=\"" + msg + "\"");
    }
}
