package me.jellysquid.mods.sodium.mixin.features.render.particle;

import me.jellysquid.mods.sodium.client.render.vertex.VertexConsumerUtils;
import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.api.vertex.format.common.ParticleVertex;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BillboardParticle.class)
public abstract class BillboardParticleMixin extends Particle {
    @Shadow
    public abstract float getSize(float tickDelta);

    @Shadow
    protected abstract float getMinU();

    @Shadow
    protected abstract float getMaxU();

    @Shadow
    protected abstract float getMinV();

    @Shadow
    protected abstract float getMaxV();

    protected BillboardParticleMixin(ClientWorld world, double x, double y, double z) {
        super(world, x, y, z);
    }

    /**
     * @reason Optimize function
     * @author JellySquid
     */
    @Overwrite
    public void buildGeometry(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        final var writer = VertexConsumerUtils.convertOrLog(vertexConsumer);

        Vec3d vec3d = camera.getPos();

        float x = (float) (MathHelper.lerp(tickDelta, this.prevPosX, this.x) - vec3d.getX());
        float y = (float) (MathHelper.lerp(tickDelta, this.prevPosY, this.y) - vec3d.getY());
        float z = (float) (MathHelper.lerp(tickDelta, this.prevPosZ, this.z) - vec3d.getZ());

        Quaternionf quaternion;

        if (this.angle == 0.0F) {
            quaternion = camera.getRotation();
        } else {
            float angle = MathHelper.lerp(tickDelta, this.prevAngle, this.angle);

            quaternion = new Quaternionf(camera.getRotation());
            quaternion.rotateZ(angle);
        }

        float size = this.getSize(tickDelta);
        int light = this.getBrightness(tickDelta);

        float minU = this.getMinU();
        float maxU = this.getMaxU();
        float minV = this.getMinV();
        float maxV = this.getMaxV();

        int color = ColorABGR.pack(this.red, this.green, this.blue, this.alpha);

        // The four corners of the billboard quad, in the same order as the vanilla implementation
        final float[] cornerX = { -1.0F, -1.0F, 1.0F, 1.0F };
        final float[] cornerY = { -1.0F, 1.0F, 1.0F, -1.0F };

        // The texture coordinates of the four corners, in the same order as the vanilla implementation
        final float[] cornerU = { maxU, maxU, minU, minU };
        final float[] cornerV = { maxV, minV, minV, maxV };

        if (writer == null) {
            // The given vertex consumer is not supported by Sodium, so fall back to the vanilla vertex format.
            var position = new float[3];

            for (int i = 0; i < 4; i++) {
                sodium$computeCorner(quaternion, cornerX[i], cornerY[i], x, y, z, size, position);

                vertexConsumer.vertex(position[0], position[1], position[2])
                        .texture(cornerU[i], cornerV[i])
                        .color(this.red, this.green, this.blue, this.alpha)
                        .light(light)
                        .next();
            }

            return;
        }

        try (MemoryStack stack = MemoryStack.stackPush()) {
            long buffer = stack.nmalloc(4 * ParticleVertex.STRIDE);
            long ptr = buffer;

            var position = new float[3];

            for (int i = 0; i < 4; i++) {
                sodium$computeCorner(quaternion, cornerX[i], cornerY[i], x, y, z, size, position);

                ParticleVertex.put(ptr, position[0], position[1], position[2], cornerU[i], cornerV[i], color, light);
                ptr += ParticleVertex.STRIDE;
            }

            writer.push(stack, buffer, 4, ParticleVertex.FORMAT);
        }
    }

    /**
     * Computes the position of a single corner of the billboard quad, by rotating it with the camera's rotation
     * quaternion and scaling it by the size of the particle.
     */
    @Unique
    @SuppressWarnings("UnnecessaryLocalVariable")
    private static void sodium$computeCorner(Quaternionf rotation,
                                              float posX, float posY,
                                              float originX, float originY, float originZ,
                                              float size, float[] out) {
        // Quaternion q0 = new Quaternion(rotation);
        float q0x = rotation.x();
        float q0y = rotation.y();
        float q0z = rotation.z();
        float q0w = rotation.w();

        // q0.hamiltonProduct(x, y, 0.0f, 0.0f)
        float q1x = (q0w * posX) - (q0z * posY);
        float q1y = (q0w * posY) + (q0z * posX);
        float q1w = (q0x * posY) - (q0y * posX);
        float q1z = -(q0x * posX) - (q0y * posY);

        // Quaternion q2 = new Quaternion(rotation);
        // q2.conjugate()
        float q2x = -q0x;
        float q2y = -q0y;
        float q2z = -q0z;
        float q2w = q0w;

        // q2.hamiltonProduct(q1)
        float q3x = q1z * q2x + q1x * q2w + q1y * q2z - q1w * q2y;
        float q3y = q1z * q2y - q1x * q2z + q1y * q2w + q1w * q2x;
        float q3z = q1z * q2z + q1x * q2y - q1y * q2x + q1w * q2w;

        // Vector3f f = new Vector3f(q2.getX(), q2.getY(), q2.getZ())
        // f.multiply(size)
        // f.add(pos)
        out[0] = (q3x * size) + originX;
        out[1] = (q3y * size) + originY;
        out[2] = (q3z * size) + originZ;
    }
}
