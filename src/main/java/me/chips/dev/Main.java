package me.chips.dev;

import me.chips.dev.commands.NickCommand;
import me.chips.dev.commands.ReloadCommand;
import me.chips.dev.commands.VanishCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        getCommand("vanish").setExecutor(new VanishCommand());
        getCommand("reloadvanish").setExecutor(new ReloadCommand());
        getCommand("nick").setExecutor(new NickCommand());

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
