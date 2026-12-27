package gay.beeisyou.mixin;

import com.mojang.authlib.GameProfile;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.mixinterface.DietDataHolder;
import gay.beeisyou.networking.ClientboundDietDataPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends Player {
    public ServerPlayerMixin(Level level, GameProfile gameProfile) {
        super(level, gameProfile);
    }

    @Inject(method = "doTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getHealth()F", ordinal = 0))
    private void diet$syncFood(CallbackInfo ci) {
        DietData data = ((DietDataHolder)this).diet$get();
        data.setFoodListSize(this);
        data.tick(this);

        // todo no packet spam
        ServerPlayNetworking.send((ServerPlayer)(Object)this,
            new ClientboundDietDataPacket(data.getFoodList())
        );
    }
}
