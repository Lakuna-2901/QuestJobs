package com.khazovgames.questjobs.packets;
/** Former NMS packet factory; now just passes data through to PacketSender (Bukkit API). */
public final class PacketCreator {
    public static PacketTitleData createTitlePacket(PacketTitleData data) { return data; }
    public static PacketChatData createChatPacket(PacketChatData data) { return data; }
    public static PacketParticleData createParticlePacket(PacketParticleData data) { return data; }
}
