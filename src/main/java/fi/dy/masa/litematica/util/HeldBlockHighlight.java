package fi.dy.masa.litematica.util;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import fi.dy.masa.malilib.util.data.Color4f;
import fi.dy.masa.litematica.config.Configs;

/**
 * Keeps a render-thread snapshot of the currently held block, the highlight color
 * and whether the highlight is enabled. The chunk meshes are built on worker
 * threads, so they read this snapshot instead of querying the client player
 * directly. A generation counter is bumped whenever the rendered result would
 * change, so that the schematic chunk meshes can be rebuilt.
 */
public final class HeldBlockHighlight
{
    private static volatile boolean enabled;
    private static volatile Block block;
    private static volatile Color4f color = Color4f.WHITE;
    private static volatile int generation;

    private HeldBlockHighlight()
    {
    }

    /**
     * Must be called from the render thread, before the chunk renderers are
     * updated for the current frame.
     */
    public static void update()
    {
        Minecraft mc = Minecraft.getInstance();
        ItemStack stack = mc.player != null ? mc.player.getMainHandItem() : ItemStack.EMPTY;
        Block currentBlock = stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock() : null;
        boolean currentEnabled = Configs.Visuals.HIGHLIGHT_HELD_BLOCK.getBooleanValue() && currentBlock != null;
        Color4f currentColor = Configs.Colors.HIGHLIGHT_HELD_BLOCK_COLOR.getColor();

        // While the feature is disabled we don't care about the held block or
        // the configured color, so avoid needless mesh rebuilds.
        if (!currentEnabled)
        {
            currentBlock = null;
            currentColor = color;
        }

        if (currentEnabled != enabled ||
            currentBlock != block ||
            currentColor.getIntValue() != color.getIntValue())
        {
            enabled = currentEnabled;
            block = currentBlock;
            color = currentColor;
            ++generation;
        }
    }

    public static int getGeneration()
    {
        return generation;
    }

    public static boolean isEnabled()
    {
        return enabled;
    }

    public static Block getBlock()
    {
        return block;
    }

    public static Color4f getColor()
    {
        return color;
    }

    public static boolean matches(BlockState state)
    {
        return enabled && block != null && state.getBlock() == block;
    }
}
