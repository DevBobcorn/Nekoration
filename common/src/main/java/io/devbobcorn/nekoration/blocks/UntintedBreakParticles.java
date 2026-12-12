package io.devbobcorn.nekoration.blocks;

/**
 * Marks a block whose breaking particles must not be tinted with its block color.
 *
 * <p>Terrain particles always sample the model's {@code particle} texture but take their
 * tint from block color index 0. When that index is used to tint some model faces while
 * the {@code particle} texture itself is untinted (for example, the flower basket's metal
 * base or an awning's pre-colored cloth), the particle would incorrectly receive the
 * block's dye color. Vanilla avoids this for grass blocks with a hardcoded exception;
 * this marker provides the same opt-out for mod blocks.
 */
public interface UntintedBreakParticles {
}
