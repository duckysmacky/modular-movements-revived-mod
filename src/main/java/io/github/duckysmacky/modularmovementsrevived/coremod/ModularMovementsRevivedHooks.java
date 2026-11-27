package io.github.duckysmacky.modularmovementsrevived.coremod;

import io.github.duckysmacky.modularmovementsrevived.tactical.PlayerState;
import io.github.duckysmacky.modularmovementsrevived.tactical.server.ServerListener;
import io.github.duckysmacky.modularmovementsrevived.tactical.client.ClientLitener;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;

public class ModularMovementsRevivedHooks {

    public static Vec3d onGetPositionEyes(EntityPlayer player, float partialTicks) {
        Vec3d vec3d;
        if (partialTicks == 1.0F) {
            vec3d = new Vec3d(player.posX, player.posY + (double) player.getEyeHeight(), player.posZ);
        } else {
            double d0 = player.prevPosX + (player.posX - player.prevPosX) * (double) partialTicks;
            double d1 = player.prevPosY + (player.posY - player.prevPosY) * (double) partialTicks
                    + (double) player.getEyeHeight();
            double d2 = player.prevPosZ + (player.posZ - player.prevPosZ) * (double) partialTicks;
            vec3d = new Vec3d(d0, d1, d2);
        }
        
        if(FMLCommonHandler.instance().getSide()==Side.CLIENT) {
            vec3d = ClientLitener.onGetPositionEyes(player, partialTicks, vec3d);
        }else {
            vec3d = ServerListener.onGetPositionEyes(player, partialTicks, vec3d);
        }
        return vec3d;
    }

    public static AxisAlignedBB getEntityBoundingBox(Entity entity,AxisAlignedBB bb)
    {
        // ClientLitener does not exist on a dedicated server
        if (entity.world == null || !entity.world.isRemote) {
            return bb;
        }
        return ClientLitener.getEntityBoundingBox(entity, bb);
    }

    /**
     * Moves a weaponlib projectile fired by a leaning player to the leaned eye position
     */
    public static void onProjectilePositioned(Entity projectile, EntityLivingBase thrower) {
        if (projectile.world.isRemote || !(thrower instanceof EntityPlayer)) {
            return;
        }

        float offset = (float) ServerListener.getCameraProbeOffset(thrower.getEntityId());
        if (offset != 0) {
            Vec3d lean = PlayerState.leanVector(offset, thrower.rotationYaw, 0.6);
            projectile.setPosition(projectile.posX + lean.x, projectile.posY, projectile.posZ + lean.z);
        }
    }

    /**
     * Server-side hitbox of a leaning player, used by weaponlib projectile hit tests
     */
    public static AxisAlignedBB getLeanHitbox(Entity entity) {
        AxisAlignedBB bb = entity.getEntityBoundingBox();
        if (entity.world.isRemote || !(entity instanceof EntityPlayer)) {
            return bb;
        }

        float offset = (float) ServerListener.getCameraProbeOffset(entity.getEntityId());
        if (offset == 0) {
            return bb;
        }

        Vec3d lean = PlayerState.leanVector(offset, entity.rotationYaw, 0.5);
        return bb.offset(lean.x, 0, lean.z);
    }
}
