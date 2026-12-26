package gay.beeisyou.mixin;

import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodData.class)
public class FoodDataMixin {
    @Shadow
    private int foodLevel;

    @Inject(method = "tick", at = @At("TAIL"))
    private void diet$resetFood(ServerPlayer player, CallbackInfo ci) {
        if (((DietDataHolder)player).diet$get().isActive()) {
            this.foodLevel = 10;
        }
    }
}
