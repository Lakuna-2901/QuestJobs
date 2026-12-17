package com.khazovgames.questjobs.packets;
import org.bukkit.Location;
import org.bukkit.Particle;
public class PacketParticleData extends PacketData {
    private final Particle particleType; private final Location location;
    private final float offsetX, offsetY, offsetZ; private final int speed, count;
    public PacketParticleData(Particle particleType, Location location, int speed, int count) { this(particleType, location, 0,0,0, speed, count); }
    public PacketParticleData(Particle particleType, Location location, float offsetX, float offsetY, float offsetZ, int speed, int count) {
        this.particleType=particleType; this.location=location.clone();
        this.offsetX=offsetX; this.offsetY=offsetY; this.offsetZ=offsetZ; this.speed=speed; this.count=count;
    }
    public Particle getParticleType() { return particleType; }
    public Location getLocation() { return location; }
    public float getOffsetX() { return offsetX; } public float getOffsetY() { return offsetY; } public float getOffsetZ() { return offsetZ; }
    public int getSpeed() { return speed; } public int getCount() { return count; }
}
