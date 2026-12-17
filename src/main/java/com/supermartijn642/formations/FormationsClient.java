package com.supermartijn642.formations;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import com.supermartijn642.formations.tools.StructureVoidHighlighter;
import com.supermartijn642.formations.tools.loot_table.LootTableEditingScreen;
import com.supermartijn642.formations.tools.template.Template;
import com.supermartijn642.formations.tools.template.TemplateRenderer;
import com.supermartijn642.formations.tools.template.screen.TemplateEditingScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

/**
 * Created 7/1/2021 by SuperMartijn642
 */
public class FormationsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient(){
        // Only register dev stuff if we're in a development environment
        if(FabricLoader.getInstance().isModLoaded("supermartijn642corelib") && FabricLoader.getInstance().isDevelopmentEnvironment()){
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
