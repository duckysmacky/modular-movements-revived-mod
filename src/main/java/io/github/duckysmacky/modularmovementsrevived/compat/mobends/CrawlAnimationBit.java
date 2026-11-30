package io.github.duckysmacky.modularmovementsrevived.compat.mobends;

import goblinbob.mobends.core.animation.bit.AnimationBit;
import goblinbob.mobends.standard.data.BipedEntityData;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Prone pose with arms forward, which turns into an army crawl driven by the player's movement
 */
@SideOnly(Side.CLIENT)
public class CrawlAnimationBit extends AnimationBit<BipedEntityData<?>> {

    private static final String[] ACTIONS = new String[] { "crawling" };

    // Body layout matches Mo'Bends' horizontal swimming pose
    private static final float BODY_TILT = 80F;
    private static final float OFFSET_Y = 14F;
    private static final float OFFSET_Z = -20F;
    private static final float HEAD_TILT = -80F;

    private static final float ARM_FORWARD = -160F;
    private static final float ARM_SWING = 25F;
    private static final float FOREARM_BEND = 15F;
    private static final float LEG_SWING = 15F;
    private static final float KNEE_BEND = 35F;

    // Crawling is slow, so the limb swing amount is scaled up to reach a full stroke
    private static final float MOVEMENT_SCALE = 2.5F;

    @Override
    public String[] getActions(BipedEntityData<?> data) {
        return ACTIONS;
    }

    @Override
    public void perform(BipedEntityData<?> data) {
        float amount = Math.min(data.limbSwingAmount.get() * MOVEMENT_SCALE, 1F);
        float cycle = MathHelper.cos(data.limbSwing.get() * 0.6662F) * amount;
        float leftKnee = Math.max(0F, -cycle);
        float rightKnee = Math.max(0F, cycle);

        data.centerRotation.setSmoothness(.3F).orientZero();
        data.renderRotation.setSmoothness(.3F).orientX(BODY_TILT);
        data.globalOffset.slideY(OFFSET_Y, .7F);
        data.globalOffset.slideZ(OFFSET_Z, .7F);
        data.localOffset.slideToZero(.3F);

        data.head.rotation.setSmoothness(1F).orientX(data.headPitch.get())
                .rotateY(data.headYaw.get())
                .rotateX(HEAD_TILT);
        data.body.rotation.setSmoothness(.5F).orientZero();

        data.leftArm.rotation.setSmoothness(.3F).orientX(ARM_FORWARD + cycle * ARM_SWING).rotateZ(-10F);
        data.rightArm.rotation.setSmoothness(.3F).orientX(ARM_FORWARD - cycle * ARM_SWING).rotateZ(10F);
        data.leftForeArm.rotation.setSmoothness(.3F).orientX(-FOREARM_BEND - rightKnee * FOREARM_BEND);
        data.rightForeArm.rotation.setSmoothness(.3F).orientX(-FOREARM_BEND - leftKnee * FOREARM_BEND);

        data.leftLeg.rotation.setSmoothness(.3F).orientX(-leftKnee * LEG_SWING).rotateZ(-5F);
        data.rightLeg.rotation.setSmoothness(.3F).orientX(-rightKnee * LEG_SWING).rotateZ(5F);
        data.leftForeLeg.rotation.setSmoothness(.4F).orientX(5F + leftKnee * KNEE_BEND);
        data.rightForeLeg.rotation.setSmoothness(.4F).orientX(5F + rightKnee * KNEE_BEND);
    }
}
