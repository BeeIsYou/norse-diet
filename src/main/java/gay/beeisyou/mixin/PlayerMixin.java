package gay.beeisyou.mixin;

import gay.beeisyou.DietAttributes;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin implements DietDataHolder {
    @Unique
    private DietData diet$foodData = new DietData();

    @Override
    public DietData diet$get() {
        return this.diet$foodData;
    }

    @Override
    public void diet$set(DietData data) {
        this.diet$foodData = data;
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void diet$readFoodData(ValueInput input, CallbackInfo ci) {
        this.diet$foodData.readAdditionalSaveData(input);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void diet$addFoodData(ValueOutput output, CallbackInfo ci) {
        this.diet$foodData.addAdditionalSaveData(output);
    }

    @Inject(method = "createAttributes", at = @At("TAIL"))
    private static void diet$addAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.getReturnValue()
                .add(DietAttributes.FOOD_SLOTS, 0)
                .add(DietAttributes.HEALTH_PER_MINUTE, 0);
    }
}
