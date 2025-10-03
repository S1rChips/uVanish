package me.chips.dev.commands;

import me.chips.dev.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ReloadCommand implements CommandExecutor {
    private Main plugin;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("reloadvanish")) {
            if (sender.hasPermission("uvanish.reload")) {
                if (args.length == 0) {
                    sender.sendMessage("§aConfiguration reloaded successfully.");
                    plugin.reloadConfig();
                } else {
                    sender.sendMessage("§cUsage: /reloadconfig");
                }
            } else {
                return true;
            }
            return true;
        }
        return false;
    }
}
