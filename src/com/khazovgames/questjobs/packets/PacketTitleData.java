package com.khazovgames.questjobs.packets;
import org.bukkit.ChatColor;
public class PacketTitleData extends PacketData {
    private final String text; private final ChatColor color;
    public PacketTitleData(String text, ChatColor color) { this.text=text; this.color=color; }
    public String getText() { return text; }
    public ChatColor getColor() { return color; }
}
