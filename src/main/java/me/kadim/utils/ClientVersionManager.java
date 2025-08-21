package me.kadim.utils;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.EnumWrappers;
import me.kadim.KadimPlugin;
import org.bukkit.entity.Player;

import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ClientVersionManager {

    private final KadimPlugin plugin;
    private final Map<UUID, String> playerVersionMap = new ConcurrentHashMap<>();
    private final Map<String, Integer> addressToProtocolMap = new ConcurrentHashMap<>();
    private final Map<Integer, String> protocolVersionMap;

    public ClientVersionManager(KadimPlugin plugin) {
        this.plugin = plugin;

        // Net ve tam sürüm listesi
        this.protocolVersionMap = new HashMap<Integer, String>() {{
            put(47, "1.8");
            put(107, "1.9");
            put(108, "1.9.1");
            put(109, "1.9.2");
            put(110, "1.9.4");
            put(210, "1.10");
            put(315, "1.11");
            put(316, "1.11.2");
            put(335, "1.12");
            put(338, "1.12.1");
            put(340, "1.12.2");
            put(393, "1.13");
            put(401, "1.13.1");
            put(404, "1.13.2");
            put(477, "1.14");
            put(480, "1.14.1");
            put(485, "1.14.2");
            put(490, "1.14.3");
            put(498, "1.14.4");
            put(573, "1.15");
            put(575, "1.15.1");
            put(578, "1.15.2");
            put(735, "1.16");
            put(736, "1.16.1");
            put(751, "1.16.2");
            put(753, "1.16.3");
            put(754, "1.16.5");
            put(755, "1.17");
            put(756, "1.17.1");
            put(757, "1.18.1");
            put(758, "1.18.2");
            put(759, "1.19");
            put(760, "1.19.2");
            put(761, "1.19.3");
            put(762, "1.19.4");
            put(763, "1.20.1");
            put(764, "1.20.2");
            put(765, "1.20.4");
            put(766, "1.20.6");
            put(767, "1.21");
        }};
        
        registerPacketListener();
    }

    private void registerPacketListener() {
        ProtocolLibrary.getProtocolManager().addPacketListener(
            new PacketAdapter(plugin, PacketType.Handshake.Client.SET_PROTOCOL) {
                @Override
                public void onPacketReceiving(PacketEvent event) {
                    if (event.getPacket().getProtocols().read(0) != EnumWrappers.Protocol.LOGIN) {
                        return;
                    }

                    InetSocketAddress address = event.getPlayer().getAddress();
                    if (address == null) return;

                    String ip = address.getAddress().getHostAddress();
                    int protocolVersion = event.getPacket().getIntegers().read(0);
                    
                    addressToProtocolMap.put(ip, protocolVersion);
                }
            }
        );
    }
    
    public String getPlayerVersion(Player player) {
        if (player == null || !player.isOnline()) {
            return "Bilinmiyor";
        }

        InetSocketAddress address = player.getAddress();
        if (address != null) {
            String ip = address.getAddress().getHostAddress();
            if (addressToProtocolMap.containsKey(ip)) {
                int protocolVersion = addressToProtocolMap.get(ip);
                String detectedVersion = protocolVersionMap.getOrDefault(protocolVersion, "Bilinmiyor (P: " + protocolVersion + ")");
                
                playerVersionMap.put(player.getUniqueId(), detectedVersion);
                addressToProtocolMap.remove(ip);
                return detectedVersion;
            }
        }

        if (!playerVersionMap.containsKey(player.getUniqueId())) {
             try {
                int protocolVersion = ProtocolLibrary.getProtocolManager().getProtocolVersion(player);
                String fallbackVersion = protocolVersionMap.getOrDefault(protocolVersion, "Bilinmiyor (P: " + protocolVersion + ")");
                playerVersionMap.put(player.getUniqueId(), fallbackVersion);
                return fallbackVersion;
            } catch (Exception e) {
                plugin.errorLogger.logError("ProtocolLib ile yedek sürüm alınırken hata oluştu: ".concat(e.getMessage()));
            }
        }

        return playerVersionMap.getOrDefault(player.getUniqueId(), "Bilinmiyor");
    }

    public void onPlayerQuit(Player player) {
        playerVersionMap.remove(player.getUniqueId());
        if (player.getAddress() != null && player.getAddress().getAddress() != null) {
             addressToProtocolMap.remove(player.getAddress().getAddress().getHostAddress());
        }
    }
}