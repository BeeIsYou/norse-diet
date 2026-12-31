package gay.beeisyou.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Consumable.class)
public class ConsumableMixin {
    @WrapOperation(method = "canConsume", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z"))
    private boolean diet$preventFullEating(final Player instance, final boolean canAlwaysEat, final Operation<Boolean> original, @Local(argsOnly = true, name = "stack") final ItemStack itemStack) {
        final DietData data = ((DietDataHolder)instance).diet$get();
        if (data.isActive()) {
            return data.getFoodList().get().canConsume(itemStack, instance);
        }
        return original.call(instance, canAlwaysEat);
    }
}
