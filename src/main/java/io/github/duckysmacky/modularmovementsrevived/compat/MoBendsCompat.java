package io.github.duckysmacky.modularmovementsrevived.compat;

import io.github.duckysmacky.modularmovementsrevived.tactical.PlayerState;
import io.github.duckysmacky.modularmovementsrevived.tactical.client.ClientLitener;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Support for Mo'Bends. Classes touching Mo'Bends itself live in the mobends package and are only used when it is loaded
 */
@SideOnly(Side.CLIENT)
public class MoBendsCompat {

    private static Boolean loaded;

    public static boolean isLoaded() {
        if (loaded == null) {
            loaded = Loader.isModLoaded("mobends");
        }
        return loaded;
    }

    public static boolean isCrawling(Entity player) {
        PlayerState state = getState(player);
        return state != null && state.isCrawling;
    }

    public static boolean isSitting(Entity player) {
        PlayerState state = getState(player);
        return state != null && state.isSitting;
    }

    private static PlayerState getState(Entity player) {
        if (player == Minecraft.getMinecraft().player) {
            return ClientLitener.clientPlayerState;
        }
        return ClientLitener.ohterPlayerStateMap.get(player.getEntityId());
    }
}
