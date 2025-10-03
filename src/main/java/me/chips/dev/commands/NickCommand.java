package me.chips.dev.commands;

import me.chips.dev.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class NickCommand implements CommandExecutor {
    private Main plugin;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Player p = (Player) sender;
        if (p.hasPermission("uvanish.nick")) {
            if (args[0].length() > 3) {
                String nick = args[0];
                sender.sendMessage(plugin.getConfig().getString("messages.nick").replace("&", "§").replace("%name%", nick));
                p.setDisplayName(nick);
                p.setPlayerListName(nick);
                p.setCustomName(nick);

            } else if (args.length == 0) {
                String defaultName = p.getName();
                sender.sendMessage(plugin.getConfig().getString("messages.unnick").replace("&", "§").replace("%name%", defaultName));
                p.setDisplayName(defaultName);
                p.setPlayerListName(defaultName);
                p.setCustomName(defaultName);
            } else {
                sender.sendMessage("§cUsage: /nick <name>");
            }
        } else {
            sender.sendMessage(plugin.getConfig().getString("messages.no-permission").replace("&", "§"));
        }

        return false;
    }
}
