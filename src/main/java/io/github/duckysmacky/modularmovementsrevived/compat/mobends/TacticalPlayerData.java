package io.github.duckysmacky.modularmovementsrevived.compat.mobends;

import goblinbob.mobends.standard.animation.controller.PlayerController;
import goblinbob.mobends.standard.data.PlayerData;
import io.github.duckysmacky.modularmovementsrevived.compat.AquaAcrobaticsCompat;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Mirrors Aqua Acrobatics' swimming checks, since its own Mo'Bends player data gets replaced
 */
@SideOnly(Side.CLIENT)
public class TacticalPlayerData extends PlayerData {

    private final TacticalPlayerController controller = new TacticalPlayerController();

    public TacticalPlayerData(AbstractClientPlayer entity) {
        super(entity);
    }

    @Override
    public PlayerController getController() {
        return controller;
    }

    @Override
    public boolean isUnderwater() {
        if (AquaAcrobaticsCompat.isLoaded()) {
            return AquaAcrobaticsCompat.isActuallySwimming(entity);
        }
        return super.isUnderwater();
    }

    @Override
    public boolean isStillHorizontally() {
        if (AquaAcrobaticsCompat.isLoaded() && entity instanceof EntityPlayerSP) {
            return !AquaAcrobaticsCompat.isActuallySwimming(entity) && super.isStillHorizontally();
        }
        return super.isStillHorizontally();
    }
}
