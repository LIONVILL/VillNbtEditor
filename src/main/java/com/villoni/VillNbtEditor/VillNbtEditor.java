package com.villoni.VillNbtEditor;

import org.bukkit.plugin.java.JavaPlugin;

public class VillNbtEditor extends JavaPlugin {

    @Override
    public void onEnable() {
        PlayerNbtManager nbtManager = new PlayerNbtManager();

        NbtCommandExecutor nbtCmd = new NbtCommandExecutor(nbtManager);
        if (this.getCommand("vn") != null) {
            this.getCommand("vn").setExecutor(nbtCmd);
            this.getCommand("vn").setTabCompleter(nbtCmd);
        }

        getLogger().info("VillNbtEditor успешно запущен!");
    }
}