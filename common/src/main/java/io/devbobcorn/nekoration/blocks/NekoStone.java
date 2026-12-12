package io.devbobcorn.nekoration.blocks;

import java.util.List;

import javax.annotation.Nullable;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * Vanilla stone-derived properties for stone blocks (one block id per stone type).
 */
public enum NekoStone {
    // Vanilla Stone Types
    GRANITE(true, false, true, true, true),
    DIORITE(true, false, true, true, true),
    ANDESITE(true, false, true, true, true),
    CALCITE(true, true, true, true, true),
    DRIPSTONE(true, true, true, true, true),
    TUFF(true, false, false, false, false),
    SANDSTONE(false, true, true, false, true),
    RED_SANDSTONE(false, true, true, false, true),
    STONE(false, true, false, true, false);

    private final boolean needsSmoothVariant;
    private final boolean needsPolishedVariant;
    private final boolean needsBricksVariant;
    private final boolean needsChiseledVariant;
    private final boolean needsChiseledBricksVariant;

    NekoStone(boolean needsSmoothVariant, boolean needsPolishedVariant, boolean needsBricksVariant,
            boolean needsChiseledVariant, boolean needsChiseledBricksVariant) {
        this.needsSmoothVariant = needsSmoothVariant;
        this.needsPolishedVariant = needsPolishedVariant;
        this.needsBricksVariant = needsBricksVariant;
        this.needsChiseledVariant = needsChiseledVariant;
        this.needsChiseledBricksVariant = needsChiseledBricksVariant;
    }

    public String id() {
        return name().toLowerCase();
    }

    /** Vanilla-style singular stair/slab base id for a block-set id ({@code granite_bricks} -> {@code granite_brick}). */
    public static String singularizedSetId(String setId) {
        if (setId.endsWith("_bricks")) {
            return setId.substring(0, setId.length() - "_bricks".length()) + "_brick";
        }
        if (setId.endsWith("_tiles")) {
            return setId.substring(0, setId.length() - "_tiles".length()) + "_tile";
        }
        return setId;
    }

    public boolean needsSmoothVariant() {
        return needsSmoothVariant;
    }

    public boolean needsPolishedVariant() {
        return needsPolishedVariant;
    }

    public boolean needsBricksVariant() {
        return needsBricksVariant;
    }

    public boolean needsChiseledVariant() {
        return needsChiseledVariant;
    }

    public boolean needsChiseledBricksVariant() {
        return needsChiseledBricksVariant;
    }

    public BlockBehaviour.Properties stoneProperties() {
        return BlockBehaviour.Properties.ofFullCopy(vanillaStoneBlock());
    }

    /** Wall-style properties for this stone type (vanilla walls use the base stone properties, forced non-solid). */
    public BlockBehaviour.Properties wallStoneProperties() {
        return BlockBehaviour.Properties.ofFullCopy(vanillaStoneBlock()).forceSolidOn();
    }

    /** Vanilla stone block for this type (icons, sounds, creative filter). */
    public Block vanillaStoneBlock() {
        return switch (this) {
            case STONE -> Blocks.STONE;
            case GRANITE -> Blocks.GRANITE;
            case DIORITE -> Blocks.DIORITE;
            case ANDESITE -> Blocks.ANDESITE;
            case CALCITE -> Blocks.CALCITE;
            case DRIPSTONE -> Blocks.DRIPSTONE_BLOCK;
            case TUFF -> Blocks.TUFF;
            case SANDSTONE -> Blocks.SANDSTONE;
            case RED_SANDSTONE -> Blocks.RED_SANDSTONE;
        };
    }

    /** Vanilla smooth block set for this stone type (block, stairs, slab). */
    public List<Block> vanillaSmoothStoneBlockSet() {
        return switch (this) {
            case STONE -> List.of(Blocks.SMOOTH_STONE);
            case SANDSTONE -> List.of(Blocks.SMOOTH_SANDSTONE, Blocks.SMOOTH_SANDSTONE_STAIRS, Blocks.SMOOTH_SANDSTONE_SLAB);
            case RED_SANDSTONE -> List.of(Blocks.SMOOTH_RED_SANDSTONE, Blocks.SMOOTH_RED_SANDSTONE_STAIRS, Blocks.SMOOTH_RED_SANDSTONE_SLAB);
            default -> List.of();
        };
    }

    /** Vanilla polished block set for this stone type (block, stairs, slab). */
    public List<Block> vanillaPolishedStoneBlockSet() {
        return switch (this) {
            case GRANITE -> List.of(Blocks.POLISHED_GRANITE, Blocks.POLISHED_GRANITE_STAIRS, Blocks.POLISHED_GRANITE_SLAB);
            case DIORITE -> List.of(Blocks.POLISHED_DIORITE, Blocks.POLISHED_DIORITE_STAIRS, Blocks.POLISHED_DIORITE_SLAB);
            case ANDESITE -> List.of(Blocks.POLISHED_ANDESITE, Blocks.POLISHED_ANDESITE_STAIRS, Blocks.POLISHED_ANDESITE_SLAB);
            case TUFF -> List.of(Blocks.POLISHED_TUFF, Blocks.POLISHED_TUFF_STAIRS, Blocks.POLISHED_TUFF_SLAB);

            default -> List.of(Blocks.POLISHED_TUFF, Blocks.POLISHED_TUFF_STAIRS, Blocks.POLISHED_TUFF_SLAB);
        };
    }

    /** Vanilla bricks block set for this stone type (block, stairs, slab). */
    public List<Block> vanillaBricksStoneBlockSet() {
        return switch (this) {
            case TUFF -> List.of(Blocks.TUFF_BRICKS, Blocks.TUFF_BRICK_STAIRS, Blocks.TUFF_BRICK_SLAB);
            case STONE -> List.of(Blocks.STONE_BRICKS, Blocks.STONE_BRICK_STAIRS, Blocks.STONE_BRICK_SLAB);
            default -> List.of();
        };
    }

    /** Vanilla polished block for this stone type (when the mod doesn't register its own). */
    public Block vanillaPolishedStoneBlock() {
        return switch (this) {
            case GRANITE -> Blocks.POLISHED_GRANITE;
            case DIORITE -> Blocks.POLISHED_DIORITE;
            case ANDESITE -> Blocks.POLISHED_ANDESITE;
            case TUFF -> Blocks.POLISHED_TUFF;
            default -> throw new IllegalStateException("No vanilla polished block for " + this);
        };
    }

    /** Vanilla polished slab for this stone type (when the mod doesn't register its own). */
    public Block vanillaPolishedSlabBlock() {
        return switch (this) {
            case GRANITE -> Blocks.POLISHED_GRANITE_SLAB;
            case DIORITE -> Blocks.POLISHED_DIORITE_SLAB;
            case ANDESITE -> Blocks.POLISHED_ANDESITE_SLAB;
            default -> throw new IllegalStateException("No vanilla polished slab block for " + this);
        };
    }

    /** Vanilla bricks block for this stone type (when the mod doesn't register its own). */
    public Block vanillaBricksStoneBlock() {
        return switch (this) {
            case TUFF -> Blocks.TUFF_BRICKS;
            case STONE -> Blocks.STONE_BRICKS;
            default -> throw new IllegalStateException("No vanilla bricks block for " + this);
        };
    }

    /** Vanilla smooth slab block for this stone type (when the mod doesn't register its own). */
    public Block vanillaSmoothSlabBlock() {
        return switch (this) {
            case STONE -> Blocks.SMOOTH_STONE_SLAB;
            case SANDSTONE -> Blocks.SMOOTH_SANDSTONE_SLAB;
            case RED_SANDSTONE -> Blocks.SMOOTH_RED_SANDSTONE_SLAB;
            default -> throw new IllegalStateException("No vanilla smooth slab block for " + this);
        };
    }

    /** Vanilla stairs block for this stone type ({@code null} when vanilla provides none). */
    @Nullable
    public Block vanillaStairsBlock() {
        return switch (this) {
            case GRANITE -> Blocks.GRANITE_STAIRS;
            case DIORITE -> Blocks.DIORITE_STAIRS;
            case ANDESITE -> Blocks.ANDESITE_STAIRS;
            case TUFF -> Blocks.TUFF_STAIRS;
            case SANDSTONE -> Blocks.SANDSTONE_STAIRS;
            case RED_SANDSTONE -> Blocks.RED_SANDSTONE_STAIRS;
            case STONE -> Blocks.STONE_STAIRS;
            default -> null;
        };
    }

    /** Vanilla slab block for this stone type ({@code null} when vanilla provides none). */
    @Nullable
    public Block vanillaSlabBlock() {
        return switch (this) {
            case GRANITE -> Blocks.GRANITE_SLAB;
            case DIORITE -> Blocks.DIORITE_SLAB;
            case ANDESITE -> Blocks.ANDESITE_SLAB;
            case TUFF -> Blocks.TUFF_SLAB;
            case SANDSTONE -> Blocks.SANDSTONE_SLAB;
            case RED_SANDSTONE -> Blocks.RED_SANDSTONE_SLAB;
            case STONE -> Blocks.STONE_SLAB;
            default -> null;
        };
    }

    /** Vanilla chiseled block for this stone type. */
    public Block vanillaChiseledStoneBlock() {
        return switch (this) {
            case SANDSTONE -> Blocks.CHISELED_SANDSTONE;
            case RED_SANDSTONE -> Blocks.CHISELED_RED_SANDSTONE;
            case TUFF -> Blocks.CHISELED_TUFF;
            default -> throw new IllegalStateException("No vanilla chiseled block for " + this);
        };
    }

    /** Vanilla chiseled bricks block for this stone type. */
    public Block vanillaChiseledBricksStoneBlock() {
        return switch (this) {
            case STONE -> Blocks.CHISELED_STONE_BRICKS;
            case TUFF -> Blocks.CHISELED_TUFF_BRICKS;
            default -> throw new IllegalStateException("No vanilla chiseled bricks block for " + this);
        };
    }

    /** Vanilla wall block for this stone type ({@code null} when vanilla provides none). */
    @Nullable
    public Block vanillaWallBlock() {
        return switch (this) {
            case GRANITE -> Blocks.GRANITE_WALL;
            case DIORITE -> Blocks.DIORITE_WALL;
            case ANDESITE -> Blocks.ANDESITE_WALL;
            case TUFF -> Blocks.TUFF_WALL;
            case SANDSTONE -> Blocks.SANDSTONE_WALL;
            case RED_SANDSTONE -> Blocks.RED_SANDSTONE_WALL;
            default -> null;
        };
    }

    /** Vanilla polished wall block for this stone type ({@code null} when vanilla provides none). */
    @Nullable
    public Block vanillaPolishedWallBlock() {
        return switch (this) {
            case TUFF -> Blocks.POLISHED_TUFF_WALL;
            default -> null;
        };
    }

    /** Vanilla brick wall block for this stone type ({@code null} when vanilla provides none). */
    @Nullable
    public Block vanillaBrickWallBlock() {
        return switch (this) {
            case STONE -> Blocks.STONE_BRICK_WALL;
            case TUFF -> Blocks.TUFF_BRICK_WALL;
            default -> null;
        };
    }

    /** Vanilla tile wall block for this stone type ({@code null} when vanilla provides none; only deepslate has one). */
    @Nullable
    public Block vanillaTileWallBlock() {
        return null;
    }

    /** Vanilla texture path of this stone's base block (e.g. {@code block/dripstone_block}). */
    public String vanillaStoneTextureId() {
        if (this == DRIPSTONE) {
            return "block/dripstone_block";
        }
        return "block/" + id();
    }

    /** {@code block.minecraft.<id>} (e.g. {@code block.minecraft.granite}). */
    public String vanillaStoneDescriptionId() {
        if (this == DRIPSTONE) {
            return "block.minecraft.dripstone_block";
        }
        return "block.minecraft." + id();
    }
}
