package gay.beeisyou.mixin;

import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodProperties.class)
public class FoodPropertiesMixin {
    @Inject(method = "onConsume", at = @At("TAIL"))
    private void diet$testingConsume(final Level level, final LivingEntity user, final ItemStack stack, final Consumable consumable, final CallbackInfo ci) {
        if (user instanceof final ServerPlayer player) {
            final DietData data = ((DietDataHolder)player).diet$get();
            if (data.isActive()) {
                data.getFoodList().get().tryConsume(stack.copy(), player);
            }
        }
    }
}
