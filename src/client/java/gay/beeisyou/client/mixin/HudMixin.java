package gay.beeisyou.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import gay.beeisyou.client.DietConfig;
import gay.beeisyou.client.gui.DietRenderer;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Hud.class)
public abstract class HudMixin {
    @Shadow
    @Nullable
    protected abstract Player getCameraPlayer();

    @WrapOperation(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    private int diet$stopHungerRender(Hud instance, LivingEntity vehicle, Operation<Integer> original) {
        if (((DietDataHolder)this.getCameraPlayer()).diet$get().isActive()) {
            return 1; // disables hunger rendering
        }
        return original.call(instance, vehicle);
    }

    @WrapOperation(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V"))
    private void diet$drawFoodStats(ProfilerFiller instance, Operation<Void> original,
                                    @Local(name = "player") Player player, @Local(argsOnly = true) GuiGraphicsExtractor guiGraphics) {
        if (((DietDataHolder)this.getCameraPlayer()).diet$get().isActive()) {
            DietRenderer.renderListHud(player, guiGraphics, DietConfig.POSITION);
        }

        original.call(instance);
    }
}
