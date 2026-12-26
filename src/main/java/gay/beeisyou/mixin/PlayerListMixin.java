package gay.beeisyou.mixin;

import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import gay.beeisyou.networking.ClientboundFoodEffectsPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PlayerList.class)
public class PlayerListMixin {
    @Shadow
    @Final
    private List<ServerPlayer> players;

    @Inject(method = "placeNewPlayer", at = @At("TAIL"))
    private void diet$syncFoodEffectsJoin(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
        ServerPlayNetworking.send(player, ClientboundFoodEffectsPacket.holderless(FoodEffectReloadListener.effectsMap));
    }

    @Inject(method = "reloadResources", at = @At("TAIL"))
    private void diet$syncFoodEffectsReload(CallbackInfo ci) {
        ClientboundFoodEffectsPacket packet = ClientboundFoodEffectsPacket.holderless(FoodEffectReloadListener.effectsMap);
        for (ServerPlayer player : this.players) {
            ServerPlayNetworking.send(player, packet);
        }
    }
}
