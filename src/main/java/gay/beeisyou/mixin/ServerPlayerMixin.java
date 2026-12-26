package gay.beeisyou.mixin;

import gay.beeisyou.mixinterface.DietDataHolder;
import gay.beeisyou.networking.ClientboundDietDataPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(method = "doTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getHealth()F", ordinal = 0))
    private void diet$syncFood(CallbackInfo ci) {
        // todo no packet spam
        ServerPlayNetworking.send((ServerPlayer)(Object)this,
            new ClientboundDietDataPacket(
                    ((DietDataHolder)this).diet$get().getFoodList()
            )
        );
    }
}
