package io.github.duckysmacky.modularmovementsrevived.compat;

import com.fuzs.aquaacrobatics.entity.EntitySize;
import com.fuzs.aquaacrobatics.entity.player.IPlayerResizeable;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Loader;

/**
 * Support for Aqua Acrobatics, which replaces vanilla player resizing with its pose system
 */
public class AquaAcrobaticsCompat {

    private static Boolean loaded;

    public static boolean isLoaded() {
        if (loaded == null) {
            loaded = Loader.isModLoaded("aquaacrobatics");
        }
        return loaded;
    }

    /**
     * Size Aqua Acrobatics expects for the player's current pose
     */
    public static EntitySize getPoseSize(EntityPlayer player) {
        IPlayerResizeable resizeable = (IPlayerResizeable) player;
        return resizeable.getSize(resizeable.getPose());
    }

    public static boolean isActuallySwimming(EntityPlayer player) {
        return ((IPlayerResizeable) player).isActuallySwimming();
    }
}
