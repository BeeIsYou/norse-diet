package gay.beeisyou.client;

import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import gay.beeisyou.mixinterface.DietDataHolder;
import gay.beeisyou.networking.ClientboundDietDataPacket;
import gay.beeisyou.networking.ClientboundFoodEffectsPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class NorseDietClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(ClientboundDietDataPacket.TYPE, ((payload, context) -> {
			((DietDataHolder)context.player()).diet$get().replaceFoodList(payload.foodList(), context.player());
		}));
		ClientPlayNetworking.registerGlobalReceiver(ClientboundFoodEffectsPacket.TYPE, ((payload, context) -> {
			FoodEffectReloadListener.effectsMap.clear();
			payload.effectsMap().forEach((holder, effects) -> FoodEffectReloadListener.effectsMap.put(holder.value(), effects));
		}));
	}
}