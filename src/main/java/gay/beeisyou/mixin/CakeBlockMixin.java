package gay.beeisyou.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CakeBlock.class)
public class CakeBlockMixin {
    @WrapOperation(method = "eat", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z"))
    private static boolean diet$preventFullEating(final Player instance, final boolean canAlwaysEat, final Operation<Boolean> original,
                                                  @Local(argsOnly = true, name = "level") final LevelAccessor level,
                                                  @Local(argsOnly = true, name = "pos") final BlockPos pos,
                                                  @Local(argsOnly = true, name = "state") final BlockState state) {
        final DietData data = ((DietDataHolder)instance).diet$get();
        if (data.isActive()) {
            return data.getFoodList().get().canConsume(state.getCloneItemStack(level, pos, false), instance);
        }
        return original.call(instance, canAlwaysEat);
    }

    @Inject(method = "eat", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/food/FoodData;eat(IF)V"))
    private static void diet$eatCake(final LevelAccessor level, final BlockPos pos, final BlockState state, final Player player, final CallbackInfoReturnable<InteractionResult> cir) {
        if (player instanceof ServerPlayer) {
            final DietData data = ((DietDataHolder)player).diet$get();
            if (data.isActive()) {
                data.getFoodList().get().tryConsume(state.getCloneItemStack(level, pos, false), player);
            }
        }
    }
}
