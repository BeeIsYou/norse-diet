package gay.beeisyou.client;

import gay.beeisyou.mixinterface.DietDataHolder;
import gay.beeisyou.networking.ClientboundDietDataPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class NorseDietClient implements ClientModInitializer {
	public static boolean REPLACE_HUNGER = true; // todo
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(ClientboundDietDataPacket.TYPE, ((payload, context) -> {
			((DietDataHolder)context.player()).diet$get().replaceFoodList(payload.foodList(), context.player());
		}));
	}
}