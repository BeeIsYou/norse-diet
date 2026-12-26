package gay.beeisyou;

import com.mojang.brigadier.context.CommandContext;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

public class DietCommands {
    public static Identifier COMMAND_SLOTS = NorseDiet.id("command_slots");

    public static void init() {
        CommandRegistrationCallback.EVENT.register((
                (dispatcher, buildContext, selection) -> {
                    dispatcher.register(
                            Commands.literal("norse_diet")
                                    .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                                    .executes(DietCommands::toggleDiet)
                    );
                }
        ));
    }

    // todo lang
    private static int toggleDiet(CommandContext<CommandSourceStack> context) {
        if (context.getSource().getEntity() instanceof Player player) {
            DietData data = ((DietDataHolder)player).diet$get();
            AttributeInstance attribute = player.getAttribute(DietAttributes.FOOD_SLOTS);
            if (attribute.hasModifier(COMMAND_SLOTS)) {
                attribute.removeModifier(COMMAND_SLOTS);
                context.getSource().sendSuccess(() -> Component.literal("Deactivated"), false);
            } else {
                attribute.addOrReplacePermanentModifier(new AttributeModifier(COMMAND_SLOTS, 3, AttributeModifier.Operation.ADD_VALUE));
            }
            return 1;
        }
        return 0;
    }
}
