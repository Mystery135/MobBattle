package me.mxtery.mobbattle.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityRemoveEvent;
import org.bukkit.event.entity.EntityTargetEvent;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

/**
 * Clearing a mob's target is not enough to end a fight with a player: iron golems stay angry for a while and hostile
 * mobs just pick the player again. Mobs in here leave the player alone until the player hits them.
 */
public class ForgetPlayerEvents implements Listener {
    private static final HashMap<UUID, HashSet<UUID>> mobToForgottenPlayers = new HashMap<>();

    public static void forgetPlayer(Collection<UUID> fighters, UUID player) {
        for (UUID uuid : fighters) {
            if (Bukkit.getEntity(uuid) instanceof Mob) {
                mobToForgottenPlayers.computeIfAbsent(uuid, k -> new HashSet<>()).add(player);
            }
        }
    }

    @EventHandler
    public void onMobTarget(EntityTargetEvent event) {
        if (!(event.getTarget() instanceof Player)) {
            return;
        }
        HashSet<UUID> players = mobToForgottenPlayers.get(event.getEntity().getUniqueId());
        if (players != null && players.contains(event.getTarget().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerHitMob(EntityDamageByEntityEvent event) {
        HashSet<UUID> players = mobToForgottenPlayers.get(event.getEntity().getUniqueId());
        Entity attacker = event.getDamageSource().getCausingEntity();
        if (players != null && attacker != null) {
            players.remove(attacker.getUniqueId());
        }
    }

    @EventHandler
    public void onMobRemove(EntityRemoveEvent event) {
        if (event.getCause() != EntityRemoveEvent.Cause.UNLOAD) {
            mobToForgottenPlayers.remove(event.getEntity().getUniqueId());
        }
    }
}
