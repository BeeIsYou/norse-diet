package gay.beeisyou.mixin;

import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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
}
