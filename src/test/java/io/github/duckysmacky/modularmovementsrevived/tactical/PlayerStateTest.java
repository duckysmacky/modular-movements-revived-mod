package io.github.duckysmacky.modularmovementsrevived.tactical;

import net.minecraft.util.math.Vec3d;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PlayerStateTest {

    private static final double EPSILON = 1e-4;

    // Minecraft looks along (-sin yaw, 0, cos yaw), so the right-hand side is (-cos yaw, 0, -sin yaw)
    private static Vec3d right(float yaw) {
        double rad = Math.toRadians(yaw);
        return new Vec3d(-Math.cos(rad), 0, -Math.sin(rad));
    }

    @Test
    public void leanVectorPointsToTheLeaningSide() {
        for (float yaw = -180; yaw <= 360; yaw += 45) {
            Vec3d right = right(yaw);

            Vec3d leanRight = PlayerState.leanVector(1, yaw, 0.6);
            assertEquals("right x at yaw " + yaw, right.x * 0.6, leanRight.x, EPSILON);
            assertEquals("right z at yaw " + yaw, right.z * 0.6, leanRight.z, EPSILON);

            Vec3d leanLeft = PlayerState.leanVector(-1, yaw, 0.6);
            assertEquals("left x at yaw " + yaw, -right.x * 0.6, leanLeft.x, EPSILON);
            assertEquals("left z at yaw " + yaw, -right.z * 0.6, leanLeft.z, EPSILON);
        }
    }

    @Test
    public void leanVectorIsZeroWhenNotLeaning() {
        Vec3d lean = PlayerState.leanVector(0, 37, 0.6);

        assertEquals(0, lean.x, EPSILON);
        assertEquals(0, lean.y, EPSILON);
        assertEquals(0, lean.z, EPSILON);
    }
}
