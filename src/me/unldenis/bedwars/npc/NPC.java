package me.unldenis.bedwars.npc;

import me.unldenis.bedwars.Bedwars;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

/**
 * Port: upstream used v1_16_R3 NMS fake-player packets with skins.
 * Replaced with a real invulnerable Villager entity tagged in PDC;
 * clicks are detected via PlayerInteractEntityEvent (see PacketReader).
 * Skin support is dropped.
 */
public class NPC {
    private static final List<NPC> NPCS = new ArrayList<>();
    public static final String PDC_KEY = "bedwars-npc-type";

    private final Bedwars main;
    private final String name;
    private final Location location;
    private final String skin;
    private Villager entity;

    public NPC(final Bedwars main, final String name, final Location location, final String skin) {
        this.main = main;
        this.name = name;
        this.location = location;
        this.skin = skin;
        NPCS.add(this);
        spawn();
    }

    private void spawn() {
        if (location == null || location.getWorld() == null) return;
        entity = (Villager) location.getWorld().spawnEntity(location, EntityType.VILLAGER);
        entity.setAI(false);
        entity.setInvulnerable(true);
        entity.setSilent(true);
        entity.setCustomName(name);
        entity.setCustomNameVisible(true);
        entity.setPersistent(false);
        entity.getPersistentDataContainer().set(
                new NamespacedKey(main, PDC_KEY), PersistentDataType.STRING, name);
    }

    public void addNPCPacket(final Player player) {
        // Real entity: visible to everyone automatically.
        if (entity == null || !entity.isValid()) spawn();
    }

    public void removeNPCPacket(final Player player) {
        if (entity != null) { entity.remove(); entity = null; }
        NPCS.remove(this);
    }

    public void resetName(final Player player) {
        if (entity != null) entity.setCustomName(name);
    }

    public void sendSetNPCSkinPacket(final Player player) {
        // Skins not supported in the port.
    }

    public String getName() { return name; }
    public Villager getEntity() { return entity; }
    public static List<NPC> getNPCs() { return NPCS; }
    public boolean hasSkin() { return skin != null; }

    public static NPC byEntity(org.bukkit.entity.Entity e, Bedwars main) {
        String type = e.getPersistentDataContainer().get(
                new NamespacedKey(main, PDC_KEY), PersistentDataType.STRING);
        if (type == null) return null;
        for (NPC npc : NPCS) if (npc.entity != null && npc.entity.getUniqueId().equals(e.getUniqueId())) return npc;
        return null;
    }
}
