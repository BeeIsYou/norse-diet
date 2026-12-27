package gay.beeisyou.mixin;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.FoodEffects;
import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow
    public abstract Item getItem();

    @Inject(method = "addDetailsToTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/TooltipFlag;isAdvanced()Z"))
    private void diet$addFoodDetails(final Item.TooltipContext context, final TooltipDisplay display, @Nullable final Player player, final TooltipFlag tooltipFlag, final Consumer<Component> builder, final CallbackInfo ci) {
        final FoodEffects effects = FoodEffectReloadListener.effectsMap.get(this.getItem());
        if (effects != null) {
            final int min = effects.duration() / (20*60);
            final int sec = (effects.duration() / 20) % 60;
            builder.accept(Component.translatable(
                    NorseDiet.lang("tooltip.when_eaten"), String.format("%d:%02d", min, sec)
            ).withStyle(ChatFormatting.GRAY));
            effects.appendEffects(context, display, player, tooltipFlag, builder);
        }
    }
}
