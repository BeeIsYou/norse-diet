package gay.beeisyou;

import gay.beeisyou.diet.effects.AbstractFoodEffect;
import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import gay.beeisyou.networking.ClientboundDietDataPacket;
import gay.beeisyou.networking.ClientboundFoodEffectsPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NorseDiet implements ModInitializer {
	public static final String MOD_ID = "norse_diet";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DietCommands.init();
		AbstractFoodEffect.init();
		DietAttributes.init();
		PayloadTypeRegistry.clientboundPlay().register(ClientboundDietDataPacket.TYPE, ClientboundDietDataPacket.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(ClientboundFoodEffectsPacket.TYPE, ClientboundFoodEffectsPacket.CODEC);
		ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(id("food_data"), new FoodEffectReloadListener());
	}

	public static Identifier id(final String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static String lang(final String postKey) {
		return MOD_ID + "." + postKey;
	}
}
