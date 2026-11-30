package io.github.duckysmacky.modularmovementsrevived.compat.mobends;

import goblinbob.mobends.core.bender.EntityBender;
import goblinbob.mobends.core.bender.EntityBenderRegistry;
import goblinbob.mobends.core.data.IEntityDataFactory;
import goblinbob.mobends.core.data.LivingEntityData;
import goblinbob.mobends.core.mutators.Mutator;
import goblinbob.mobends.standard.PlayerBender;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MoBendsIntegration {

    /**
     * Replaces Mo'Bends' player bender, including the one Aqua Acrobatics registers, so it has to run after it
     */
    public static void register() {
        EntityBenderRegistry.instance.registerBender(new PlayerBender() {
            @Override
            public IEntityDataFactory<AbstractClientPlayer> getDataFactory() {
                return TacticalPlayerData::new;
            }
        });
    }

    public static boolean isAnimated(RenderLivingBase<?> renderer, EntityLivingBase entity) {
        return getData(renderer, entity) != null;
    }

    /**
     * Lines the crawl animation up with the ground, the same way Aqua Acrobatics does for its crawl
     */
    public static void applyCrawlOffset(RenderLivingBase<?> renderer, EntityLivingBase entity) {
        if (isAnimated(renderer, entity)) {
            GlStateManager.translate(0.0F, 0.2F, -0.9F);
        }
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static LivingEntityData<?> getData(RenderLivingBase<?> renderer, EntityLivingBase entity) {
        EntityBender<EntityLivingBase> bender = EntityBenderRegistry.instance.getForEntity(entity);
        if (bender == null || !bender.isAnimated()) {
            return null;
        }

        Mutator mutator = bender.getMutator(renderer);
        return mutator == null ? null : (LivingEntityData<?>) mutator.getData(entity);
    }
}
