package io.devbobcorn.nekoration.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.devbobcorn.nekoration.blocks.UntintedBreakParticles;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Fabric counterpart of vanilla's grass-block particle exception.
 *
 * <p>{@link TerrainParticle} always applies block color index 0 to its color, which is wrong
 * when the model's {@code particle} texture is untinted (see {@link UntintedBreakParticles}).
 * Reset the color after construction for blocks that opt out.
 */
@Mixin(TerrainParticle.class)
public abstract class TerrainParticleMixin {
    @Inject(
            method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
            at = @At("TAIL"))
    private void nekoration$clearUntintedBreakParticleColor(ClientLevel level, double x, double y, double z,
            double xSpeed, double ySpeed, double zSpeed, BlockState state, BlockPos pos, CallbackInfo ci) {
        if (state.getBlock() instanceof UntintedBreakParticles) {
            ((Particle) (Object) this).setColor(0.6F, 0.6F, 0.6F);
        }
    }
}
