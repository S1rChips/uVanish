package me.chips.dev.commands;

import me.chips.dev.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public class VanishCommand implements CommandExecutor {
    private Main plugin;
    HashMap<UUID, Player> vanishedPlayers = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("vanish")) {
            if (sender instanceof Player){
                Player player = (Player) sender;
                if (player.hasPermission("command.vanish")) {
                    if (args.length == 0) {
                        for (Player target : player.getServer().getOnlinePlayers()) {
                            if (target.canSee(player)) {
                                target.hidePlayer(player);
                                player.sendMessage(plugin.getConfig().getString("messages.vanish").replace("&", "§"));
                                vanishedPlayers.put(player.getUniqueId(), target);
                            } else {
                                target.showPlayer(player);
                                player.sendMessage(plugin.getConfig().getString("messages.unvanish").replace("&", "§"));
                                vanishedPlayers.remove(player.getUniqueId(), target);
                            }
                        }
                    } else if (args[0].length() > 3) {
                        Player target = Bukkit.getPlayer(args[0]);
                        if (target == null) {
                            player.sendMessage(plugin.getConfig().getString("message.player_not_found".replace("&", "§").replace("%player%", args[0])));
                            return true;
                        }

                        if (target.canSee(player)) {
                            target.hidePlayer(player);
                            player.sendMessage(plugin.getConfig().getString("messages.vanish").replace("&", "§"));
                            vanishedPlayers.put(player.getUniqueId(), target);
                        } else {
                            target.showPlayer(player);
                            player.sendMessage(plugin.getConfig().getString("messages.unvanish").replace("&", "§"));
                            vanishedPlayers.remove(player.getUniqueId(), target);
                        }
                    } else {
                        player.sendMessage("§cUsage: /vanish [player]");
                    }
                } else {
                    player.sendMessage(plugin.getConfig().getString("messages.no-permission").replace("&", "§"));
                }
                return true;
            } else {
                sender.sendMessage("§cThis command can only be run by a player.");
                return true;
            }
        }
        return false;
    }
}
