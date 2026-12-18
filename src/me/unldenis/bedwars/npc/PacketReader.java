package me.unldenis.bedwars.npc;

import me.unldenis.bedwars.Bedwars;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;

/**
 * Port: upstream injected a Netty handler to read PacketPlayInUseEntity.
 * Replaced with a Bukkit listener; inject/uninject are no-ops kept for
 * API compatibility, and the listener is registered once from Bedwars.
 */
public class PacketReader implements Listener {
    private final Bedwars main;
    private static boolean registered = false;

    public PacketReader(final Bedwars main) { this.main = main; }

    public void inject(final Player player) {
        if (!registered) {
            registered = true;
            Bukkit.getPluginManager().registerEvents(this, main);
        }
    }

    public void uninject(final Player player) { }

    @EventHandler
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        NPC npc = NPC.byEntity(event.getRightClicked(), main);
        if (npc != null) {
            event.setCancelled(true);
            Bukkit.getPluginManager().callEvent(new RightClickNPC(event.getPlayer(), npc));
        }
    }
}
