package dev.dominique.blockname.scan;

import dev.dominique.blockname.config.BlockNameConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.TintedGlassBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.MyceliumBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.multiplayer.ClientLevel;

import java.util.LinkedHashMap;
import java.util.Map;

public class BlockScanner {

    // ── Cache LRU ────────────────────────────────────────────────────────────
    private static final Map<String, BlockInfo> CACHE = new LinkedHashMap<>() {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, BlockInfo> eldest) {
            return size() > BlockNameConfig.data.performance.cacheSize;
        }
    };

    public static BlockInfo scan(ClientLevel world, BlockPos pos, Player player) {
        BlockState state = world.getBlockState(pos);
        String cacheKey  = getCacheKey(state, pos);

        if (BlockNameConfig.data.performance.cacheEnabled) {
            BlockInfo cached = CACHE.get(cacheKey);
            if (cached != null) return cached;
        }

        BlockInfo info = compute(world, pos, state, player);
        if (info != null && BlockNameConfig.data.performance.cacheEnabled) {
            CACHE.put(cacheKey, info);
        }
        return info;
    }

    // ── Calcul principal ─────────────────────────────────────────────────────

    private static BlockInfo compute(ClientLevel world, BlockPos pos,
                                     BlockState state, Player player) {
        Block block = state.getBlock();
        if (block == null) return null;

        BlockInfo info = new BlockInfo();
        info.blockId           = getBlockId(state);
        info.blockName         = block.getName().getString();
        info.hardness          = state.getDestroySpeed(world, pos);
        info.blastResistance   = block.getExplosionResistance();
        info.requiredTool      = resolveRequiredTool(state);
        info.requiresSilkTouch = detectSilkTouch(state);
        info.fortuneApplies    = detectFortune(state);
        info.blockProperties   = state.toString();

        if (BlockNameConfig.data.debug.enabled) {
            info.lootTable = block.getLootTable().map(Object::toString).orElse("");
            info.tags      = collectTags(state);
        }

        return info;
    }

    // ── Outil requis ─────────────────────────────────────────────────────────

    private static String resolveRequiredTool(BlockState state) {
        if (state.is(BlockTags.NEEDS_DIAMOND_TOOL)) return "Pioche en diamant";
        if (state.is(BlockTags.NEEDS_IRON_TOOL))    return "Pioche en fer";
        if (state.is(BlockTags.NEEDS_STONE_TOOL))   return "Pioche en pierre";
        if (state.is(BlockTags.MINEABLE_WITH_AXE))  return "Hache";
        if (state.is(BlockTags.MINEABLE_WITH_SHOVEL)) return "Pelle";
        if (state.is(BlockTags.MINEABLE_WITH_HOE))  return "Houe";
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE)) return "Pioche";
        return "✋ Main";
    }

    // ── Silk Touch ───────────────────────────────────────────────────────────

    private static boolean detectSilkTouch(BlockState state) {
        Block b = state.getBlock();
        return b instanceof GlassBlock
            || b instanceof TintedGlassBlock
            || b instanceof IronBarsBlock
            || b instanceof IceBlock
            || b instanceof MushroomBlock
            || b instanceof GrassBlock
            || b instanceof MyceliumBlock;
    }

    // ── Fortune ──────────────────────────────────────────────────────────────

    private static boolean detectFortune(BlockState state) {
        return state.is(BlockTags.MINEABLE_WITH_PICKAXE)
            && (state.is(BlockTags.COAL_ORES)
                || state.is(BlockTags.DIAMOND_ORES)
                || state.is(BlockTags.EMERALD_ORES)
                || state.is(BlockTags.GOLD_ORES)
                || state.is(BlockTags.IRON_ORES)
                || state.is(BlockTags.LAPIS_ORES)
                || state.is(BlockTags.REDSTONE_ORES)
                || state.is(Blocks.GRAVEL));
    }

    // ── Tags (mode debug) ────────────────────────────────────────────────────

    private static String collectTags(BlockState state) {
        StringBuilder sb = new StringBuilder();
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE)) sb.append("mineable/pickaxe ");
        if (state.is(BlockTags.MINEABLE_WITH_AXE)) sb.append("mineable/axe ");
        if (state.is(BlockTags.MINEABLE_WITH_SHOVEL)) sb.append("mineable/shovel ");
        if (state.is(BlockTags.MINEABLE_WITH_HOE)) sb.append("mineable/hoe ");
        if (state.is(BlockTags.NEEDS_DIAMOND_TOOL))     sb.append("needs_diamond_tool ");
        if (state.is(BlockTags.NEEDS_IRON_TOOL))        sb.append("needs_iron_tool ");
        if (state.is(BlockTags.NEEDS_STONE_TOOL))       sb.append("needs_stone_tool ");
        if (state.is(BlockTags.LOGS))                   sb.append("logs ");
        if (state.is(BlockTags.LEAVES))                 sb.append("leaves ");
        if (state.is(BlockTags.PLANKS))                 sb.append("planks ");
        if (state.is(BlockTags.STONE_ORE_REPLACEABLES)) sb.append("stone_ore_replaceables ");
        return sb.toString().trim();
    }

    // ── Utilitaires ──────────────────────────────────────────────────────────

    private static String getBlockId(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
    }

    private static String getCacheKey(BlockState state, BlockPos pos) {
        return getBlockId(state) + "@" + state.toString();
    }

    public static void clearCache() {
        CACHE.clear();
    }
}
