package io.devbobcorn.nekoration.blocks;

import io.devbobcorn.nekoration.blocks.cement.DyeablePotBlock;

/**
 * Dyeable flower basket that can host plants and drops itself when broken.
 */
public class FlowerBasketBlock extends DyeablePotBlock implements UntintedBreakParticles {
    public FlowerBasketBlock(Properties properties) {
        super(properties, 6.0D);
    }
}
