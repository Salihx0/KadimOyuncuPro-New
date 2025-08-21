package me.kadim;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class EventCommand implements TabExecutor {

    private final KadimPlugin plugin;

    public EventCommand(KadimPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(plugin.getMesaj("event-usage"));
            return true;
        }

        String subCommand = args[0].toLowerCase();
        switch (subCommand) {
            case "baslat":
                if (!sender.hasPermission("kadimoyuncuplus.event.start")) {
                    sender.sendMessage(plugin.getMesaj("no-permission-event-start"));
                    return true;
                }
                handleStartCommand(sender, args);
                break;
            case "bitir":
                if (!sender.hasPermission("kadimoyuncuplus.event.stop")) {
                    sender.sendMessage(plugin.getMesaj("no-permission-event-stop"));
                    return true;
                }
                handleStopCommand(sender);
                break;
            case "reload":
                 if (!sender.hasPermission("kadimoyuncuplus.event.reload")) {
                    sender.sendMessage(plugin.getMesaj("no-permission-event-reload"));
                    return true;
                }
                plugin.reloadConfig();
                sender.sendMessage(plugin.getMesaj("event-reloaded"));
                break;
            default:
                sender.sendMessage(plugin.getMesaj("event-usage"));
                break;
        }
        return true;
    }
    
    private void handleStartCommand(CommandSender sender, String[] args) {
        if (plugin.eventManager.isEventActive()) {
            sender.sendMessage(plugin.getMesaj("event-already-active"));
            return;
        }
        
        if (args.length < 2) {
            sender.sendMessage(plugin.getMesaj("event-start-usage"));
            return;
        }
        
        long duration;
        try {
            duration = parseDuration(args[1]);
        } catch (IllegalArgumentException e) {
            sender.sendMessage(plugin.getMesaj("invalid-time-format"));
            return;
        }

        String title = plugin.getConfig().getString("event-timer.default-title", "Etkinlik");
        if (args.length > 2) {
            title = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        }

        plugin.eventManager.startEvent(duration, title);
        String startMessage = plugin.getMesaj("event-started");
        if (!startMessage.isEmpty()) {
            sender.sendMessage(startMessage.replace("%event_title%", title).replace("%time%", args[1]));
        }
    }
    
    private void handleStopCommand(CommandSender sender) {
        if (!plugin.eventManager.isEventActive()) {
            sender.sendMessage(plugin.getMesaj("no-active-event"));
            return;
        }
        plugin.eventManager.stopEvent();
        sender.sendMessage(plugin.getMesaj("event-stopped"));
    }

    private long parseDuration(String timeString) {
        try {
            char unit = timeString.toLowerCase().charAt(timeString.length() - 1);
            int time = Integer.parseInt(timeString.substring(0, timeString.length() - 1));
            switch (unit) {
                case 's': return time;
                case 'm': return time * 60L;
                case 'h': return time * 3600L;
                default: throw new IllegalArgumentException("Invalid time unit");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid time format");
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            if (sender.hasPermission("kadimoyuncuplus.event.start")) completions.add("baslat");
            if (sender.hasPermission("kadimoyuncuplus.event.stop")) completions.add("bitir");
            if (sender.hasPermission("kadimoyuncuplus.event.reload")) completions.add("reload");
            return completions.stream().filter(s -> s.startsWith(args[0].toLowerCase())).collect(Collectors.toList());
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("baslat")) {
            return Arrays.asList("1m", "5m", "10m", "30m", "1h");
        }
        return Collections.emptyList();
    }
}