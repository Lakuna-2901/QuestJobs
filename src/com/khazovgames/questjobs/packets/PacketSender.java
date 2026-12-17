package com.khazovgames.questjobs.packets;
import java.util.Iterator;
import java.util.List;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import com.khazovgames.questjobs.QuestJobs;
/** Bukkit-API replacement for the 1.10 NMS packet sender. */
public final class PacketSender {
    public static void SendPacket(Player player, PacketChatData data) {
        if (data == null) return;
        if (data.getChatAction() == EnumChatAction.ActionBar)
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(data.getText()));
        else player.sendMessage(data.getText());
    }
    public static void SendTitle(Player player, PacketTitleData title, PacketTitleData subtitle, int fadeIn, int stay, int fadeOut) {
        player.sendTitle(title == null ? "" : title.getColor() + title.getText(),
                subtitle == null ? "" : subtitle.getColor() + subtitle.getText(), fadeIn, stay, fadeOut);
    }
    public static void SendPacket(Player player, PacketParticleData data) {
        player.spawnParticle(data.getParticleType(), data.getLocation(), data.getCount(),
                data.getOffsetX(), data.getOffsetY(), data.getOffsetZ(), data.getSpeed());
    }
    public static void SendPacketsInSequence(Player player, List<PacketParticleData> packets, int ticksBetweenPackets) {
        Iterator<PacketParticleData> it = packets.iterator();
        int taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask(QuestJobs.getPlugin(QuestJobs.class), () -> {
            if (it.hasNext()) SendPacket(player, it.next());
        }, 0, ticksBetweenPackets);
        Bukkit.getScheduler().scheduleSyncDelayedTask(QuestJobs.getPlugin(QuestJobs.class),
                () -> Bukkit.getScheduler().cancelTask(taskID), (long) ticksBetweenPackets * packets.size());
    }
}
