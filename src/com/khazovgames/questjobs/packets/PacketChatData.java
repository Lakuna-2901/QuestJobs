package com.khazovgames.questjobs.packets;
public class PacketChatData extends PacketData {
    private final String text; private final EnumChatAction chatAction;
    public PacketChatData(String text, EnumChatAction chatAction) { this.text=text; this.chatAction=chatAction; }
    public String getText() { return text; }
    public EnumChatAction getChatAction() { return chatAction; }
}
