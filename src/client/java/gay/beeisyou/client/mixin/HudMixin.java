package gay.beeisyou.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import gay.beeisyou.client.NorseDietClient;
import gay.beeisyou.client.gui.DietRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Hud.class)
public class HudMixin {
    @WrapOperation(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    private int diet$stopHungerRender(Hud instance, LivingEntity vehicle, Operation<Integer> original) {
        if (NorseDietClient.REPLACE_HUNGER) {
            return 1;
        }
        return original.call(instance, vehicle);
    }

    @WrapOperation(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V"))
    private void diet$drawFoodStats(ProfilerFiller instance, Operation<Void> original,
                                    @Local(name = "player") Player player, @Local(argsOnly = true) GuiGraphicsExtractor guiGraphics) {
        if (NorseDietClient.REPLACE_HUNGER) {
            DietRenderer.renderListHud(player, guiGraphics);
        }

        original.call(instance);
    }
}
