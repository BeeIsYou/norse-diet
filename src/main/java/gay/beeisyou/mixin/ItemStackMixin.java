package gay.beeisyou.mixin;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.FoodEffects;
import gay.beeisyou.diet.effects.AttributeFoodEffect;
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
    private void diet$addFoodDetails(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        FoodEffects effects = FoodEffectReloadListener.effectsMap.get(this.getItem());
        if (effects != null) {
            int min = effects.maxDuration() / (20*60);
            int sec = (effects.maxDuration() / 20) % 60;
            builder.accept(Component.translatable(
                    NorseDiet.lang("tooltip.when_eaten"), String.format("%d:%02d", min, sec)
            ).withStyle(ChatFormatting.GRAY));
            for (AttributeFoodEffect effect : effects.effects()) {
                effect.appendToTooltip(context, display, player, tooltipFlag, builder);
            }
        }
    }
}
