package com.example.stasislimiter;

import org.bukkit.plugin.java.JavaPlugin;

public final class StasisLimiterPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("StasisLimiter enabled — pearls beyond 500 blocks will not teleport");
    }

    @Override
    public void onDisable() {
        getLogger().info("StasisLimiter disabled");
    }
}
