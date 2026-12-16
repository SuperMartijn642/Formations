package com.supermartijn642.formations.tools;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.supermartijn642.core.TextComponents;
import com.supermartijn642.core.util.Pair;
import com.supermartijn642.formations.tools.template.TemplateManager;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.function.Consumer;

/**
 * Created 27/08/2023 by SuperMartijn642
 */
public class FormationsCommand {

    private static final PermissionCheck ADMIN_PERMISSION = new PermissionCheck.Require(Permissions.COMMANDS_ADMIN);

    public static void register(){
        NeoForge.EVENT_BUS.addListener((Consumer<RegisterCommandsEvent>)event ->
            event.getDispatcher().register(
                Commands.literal("formations")
                    .requires(Commands.hasPermission(ADMIN_PERMISSION))
                    .then(registerExportTemplates())
                    .then(registerDevMode())
            )
        );
    }

    private static LiteralArgumentBuilder<CommandSourceStack> registerExportTemplates(){
        return Commands.literal("export")
            .requires(Commands.hasPermission(ADMIN_PERMISSION))
            .executes(context -> {
                CommandSourceStack source = context.getSource();
                // NeoForge 26.4 only accepts PermissionProviderCheck as a requirement, so the player check moved here
                source.getPlayerOrException();
                Pair<Integer,Integer> successes = TemplateManager.get(source.getLevel()).exportAll();
                if(successes.left() > 0 && successes.right() > 0)
                    source.sendFailure(TextComponents.translation("formations.command.export.success_fail", successes.left()).get());
                else if(successes.left() > 0)
                    source.sendSuccess(() -> TextComponents.translation("formations.command.export.success", successes.left(), successes.right()).get(), true);
                else if(successes.right() > 0)
                    source.sendFailure(TextComponents.translation("formations.command.export.fail", successes.right()).get());
                else
                    source.sendFailure(TextComponents.translation("formations.command.export.no_templates").get());
                return Command.SINGLE_SUCCESS;
            });
    }

    private static LiteralArgumentBuilder<CommandSourceStack> registerDevMode(){
        return Commands.literal("dev_mode")
            .executes(context -> {
                context.getSource().sendSuccess(() -> TextComponents.translation("formations.command.dev_mode.query", TextComponents.translation("formations.command.dev_mode." + (FormationsLevelData.SERVER.isDevMode() ? "true" : "false")).color(FormationsLevelData.SERVER.isDevMode() ? ChatFormatting.GREEN : ChatFormatting.RED).get()).get(), false);
                return Command.SINGLE_SUCCESS;
            })
            .then(
                Commands.argument("enabled", BoolArgumentType.bool())
                    .executes(context -> {
                        FormationsLevelData.SERVER.setDevMode(BoolArgumentType.getBool(context, "enabled"));
                        context.getSource().sendSuccess(() -> TextComponents.translation("formations.command.dev_mode.set", TextComponents.translation("formations.command.dev_mode." + (FormationsLevelData.SERVER.isDevMode() ? "true" : "false")).color(FormationsLevelData.SERVER.isDevMode() ? ChatFormatting.GREEN : ChatFormatting.RED).get()).get(), false);
                        return Command.SINGLE_SUCCESS;
                    })
            );
    }
}
