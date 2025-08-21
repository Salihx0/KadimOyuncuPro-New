package me.kadim;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class EventManager {

    private final KadimPlugin plugin;
    private BossBar eventBar;
    private BukkitTask eventTask;
    private long endTime;
    private boolean isEventActive = false;

    public EventManager(KadimPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean isEventActive() {
        return isEventActive;
    }

    public void startEvent(long durationSeconds, String title) {
        if (isEventActive) return;

        eventBar = Bukkit.createBossBar(title, BarColor.PINK, BarStyle.SOLID);
        eventBar.setVisible(true);
        for (Player player : Bukkit.getOnlinePlayers()) {
            eventBar.addPlayer(player);
        }

        endTime = System.currentTimeMillis() + (durationSeconds * 1000);
        isEventActive = true;

        eventTask = new BukkitRunnable() {
            @Override
            public void run() {
                long timeLeftMillis = endTime - System.currentTimeMillis();
                if (timeLeftMillis <= 0) {
                    stopEvent();
                    return;
                }

                double progress = (double) timeLeftMillis / (durationSeconds * 1000);
                eventBar.setProgress(Math.max(0, Math.min(1, progress)));

                long totalSecondsLeft = timeLeftMillis / 1000;
                long hours = totalSecondsLeft / 3600;
                long minutes = (totalSecondsLeft % 3600) / 60;
                long seconds = totalSecondsLeft % 60;

                String timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds);
                eventBar.setTitle(plugin.renkCevir(title + " | Kalan Süre: " + timeString));
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }

    public void stopEvent() {
        if (!isEventActive) return;

        if (eventTask != null) {
            eventTask.cancel();
            eventTask = null;
        }
        if (eventBar != null) {
            eventBar.removeAll();
            eventBar.setVisible(false);
            eventBar = null;
        }
        isEventActive = false;
        String endMessage = plugin.getMesaj("event-ended");
        if(endMessage != null && !endMessage.isEmpty()){
            Bukkit.broadcastMessage(endMessage);
        }
    }
    
    public void addPlayerToBar(Player player){
        if(isEventActive && eventBar != null){
            eventBar.addPlayer(player);
        }
    }
}