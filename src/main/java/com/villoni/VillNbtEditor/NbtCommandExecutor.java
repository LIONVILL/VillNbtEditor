package com.villoni.VillNbtEditor;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NbtCommandExecutor implements CommandExecutor, TabCompleter {

    private final PlayerNbtManager nbtManager;

    public NbtCommandExecutor(PlayerNbtManager nbtManager) {
        this.nbtManager = nbtManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("VillNbtEditor.cmd")) {
            sender.sendMessage(ChatColor.RED + "У вас нет прав на использование этой команды.");
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Использование: /vn <игрок> <тег> [значение]");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Игрок не найден или оффлайн.");
            return true;
        }
        String tag = args[1];

        if (args.length == 2) {
            if (nbtManager.removeTag(target, tag)) {
                sender.sendMessage(ChatColor.GREEN + "Тег '" + tag + "' успешно удален у " + target.getName());
            } else {
                sender.sendMessage(ChatColor.RED + "Тег '" + tag + "' не найден у игрока " + target.getName());
            }
            return true;
        }

        if (args.length == 3) {
            String valueStr = args[2];
            try {
                nbtManager.setTag(target, tag, valueStr);
                sender.sendMessage(ChatColor.GREEN + "Тег '" + tag + "' успешно изменен на '" + valueStr + "' для " + target.getName());
            } catch (Exception e) {
                sender.sendMessage(ChatColor.RED + "Ошибка при записи NBT: " + e.getMessage());
            }
            return true;
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (!sender.hasPermission("VillNbtEditor.cmd")) {
            return completions;
        }

        if (args.length == 1) {
            List<String> playerNames = new ArrayList<>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                playerNames.add(player.getName());
            }
            return StringUtil.copyPartialMatches(args[0], playerNames, new ArrayList<>());
        } else if (args.length == 2) {
            return StringUtil.copyPartialMatches(args[1], nbtManager.getAllTags(), new ArrayList<>());
        } else if (args.length == 3) {
            return StringUtil.copyPartialMatches(args[2], Arrays.asList("1", "0", "true", "false"), new ArrayList<>());
        }

        return completions;
    }
}