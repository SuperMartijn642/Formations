package com.supermartijn642.formations.tools.loot_table;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

/**
 * Keeps the client-only screen classes out of {@link OpenLootTableScreenPacket}, so that the packet can be loaded on a dedicated server
 * in a development environment, where Forge refuses to load client classes.
 */
public class LootTableScreenOpener {

    public static void open(BlockPos pos, Identifier original){
        ClientUtils.displayScreen(WidgetScreen.of(new LootTableEditingScreen(pos, original)));
    }
}
