package com.supermartijn642.formations;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import com.supermartijn642.formations.tools.StructureVoidHighlighter;
import com.supermartijn642.formations.tools.loot_table.LootTableEditingScreen;
import com.supermartijn642.formations.tools.template.Template;
import com.supermartijn642.formations.tools.template.TemplateRenderer;
import com.supermartijn642.formations.tools.template.screen.TemplateEditingScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;

/**
 * Created 7/1/2021 by SuperMartijn642
 */
public class FormationsClient {

    public static void onInitializeClient(){
        // Only register dev stuff if we're in a development environment
        if(ModList.get().isLoaded("supermartijn642corelib") && !FMLEnvironment.isProduction()){
            TemplateRenderer.registerListeners();
            StructureVoidHighlighter.registerListeners();
        }
    }

    public static void openLootTableScreen(BlockPos pos, Identifier original){
        ClientUtils.displayScreen(WidgetScreen.of(new LootTableEditingScreen(pos, original)));
    }

    public static void openTemplateEditingScreen(Template template){
        ClientUtils.displayScreen(WidgetScreen.of(new TemplateEditingScreen(template)));
    }
}
