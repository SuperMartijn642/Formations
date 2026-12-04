package com.supermartijn642.formations.tools.template;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.WidgetScreen;
import com.supermartijn642.formations.tools.template.screen.TemplateEditingScreen;

import org.jetbrains.annotations.Nullable;

/**
 * Keeps the client-only screen classes out of {@link TemplateEditorItem}, so that the item can be loaded on a dedicated server in a
 * development environment, where Forge refuses to load client classes.
 */
public class TemplateEditorScreens {

    public static void open(@Nullable Template template){
        ClientUtils.displayScreen(WidgetScreen.of(new TemplateEditingScreen(template)));
    }
}
