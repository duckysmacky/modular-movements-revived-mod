package io.github.duckysmacky.modularmovementsrevived.compat.mobends;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import goblinbob.mobends.core.animation.bit.AnimationBit;
import goblinbob.mobends.standard.animation.controller.PlayerController;
import goblinbob.mobends.standard.data.BipedEntityData;
import goblinbob.mobends.standard.data.PlayerData;
import io.github.duckysmacky.modularmovementsrevived.compat.AquaAcrobaticsCompat;
import io.github.duckysmacky.modularmovementsrevived.compat.MoBendsCompat;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Plays the crawl animation while crawling and Mo'Bends' sitting animation while sitting
 */
@SideOnly(Side.CLIENT)
public class TacticalPlayerController extends PlayerController {

    private final CrawlAnimationBit bitCrawl = new CrawlAnimationBit();

    @Override
    public Collection<String> perform(PlayerData data) {
        AbstractClientPlayer player = data.getEntity();

        if (player.isEntityAlive() && !player.isPlayerSleeping()) {
            if (MoBendsCompat.isCrawling(player)) {
                return performPose(data, player, bitCrawl);
            }
            if (MoBendsCompat.isSitting(player)) {
                return performPose(data, player, bitSitting);
            }

            // Same as Aqua Acrobatics' own Mo'Bends integration, which this controller replaces
            if (AquaAcrobaticsCompat.isLoaded() && !player.isRiding()) {
                if (data.isUnderwater()) {
                    return performPose(data, player, bitSwimming);
                }
                if (data.isFlying() && (!data.isOnGround() || data.getTicksAfterTouchdown() < 1)) {
                    return performPose(data, player, bitFlying);
                }
            }
        }

        return super.perform(data);
    }

    private Collection<String> performPose(PlayerData data, AbstractClientPlayer player,
            AnimationBit<? extends BipedEntityData<?>> bit) {
        layerCape.playOrContinueBit(bitCape, data);
        layerBase.playOrContinueBit(bit, data);
        layerSneak.clearAnimation();
        layerTorch.clearAnimation();

        data.renderLeftItemRotation.orientZero();
        data.renderRightItemRotation.orientZero();

        List<String> actions = new ArrayList<>();
        layerBase.perform(data, actions);
        layerSneak.perform(data, actions);
        layerTorch.perform(data, actions);
        this.performActionAnimations(data, player);
        layerCape.perform(data, actions);
        return actions;
    }
}
