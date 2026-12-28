package com.supermartijn642.formations.tools.loot_table;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

// Not part of the packet as that also loads on dedicated servers, nor of FormationsClient as that has to load without Core Lib
public class LootTableScreenOpener {

    public static void open(BlockPos pos, Identifier original){
        ClientUtils.displayScreen(WidgetScreen.of(new LootTableEditingScreen(pos, original)));
    }
}
