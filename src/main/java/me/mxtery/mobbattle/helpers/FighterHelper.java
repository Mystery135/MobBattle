package me.mxtery.mobbattle.helpers;

import org.bukkit.GameMode;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;

public class FighterHelper {
    /**
     * Mobs and players can both be put in a battle. Players are only ever attacked, they are not controlled.
     */
    public static boolean canFight(Entity entity) {
        return entity instanceof Mob || entity instanceof Player;
    }

    /**
     * Mobs ignore players in creative and spectator mode.
     */
    public static boolean canBeAttacked(Entity entity) {
        if (!(entity instanceof Player)) {
            return true;
        }
        GameMode gameMode = ((Player) entity).getGameMode();
        return gameMode != GameMode.CREATIVE && gameMode != GameMode.SPECTATOR;
    }

    /**
     * Sets the target if the attacker is a mob. Does nothing for players.
     */
    public static void setTarget(Entity attacker, LivingEntity target) {
        if (attacker instanceof Mob) {
            ((Mob) attacker).setTarget(target);
        }
    }
}
