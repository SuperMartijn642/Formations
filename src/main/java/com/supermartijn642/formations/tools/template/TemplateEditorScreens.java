package com.supermartijn642.formations.tools.template;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import com.supermartijn642.formations.tools.template.screen.TemplateEditingScreen;
import org.jetbrains.annotations.Nullable;

// Not part of the item as that also loads on dedicated servers, nor of FormationsClient as that has to load without Core Lib
public class TemplateEditorScreens {

    public static void open(@Nullable Template template){
        ClientUtils.displayScreen(WidgetScreen.of(new TemplateEditingScreen(template)));
    }
}
