package gay.beeisyou;

import gay.beeisyou.networking.ClientboundDietDataPacket;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NorseDiet implements ModInitializer {
	public static final String MOD_ID = "norse-diet";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DietCommands.init();
		PayloadTypeRegistry.clientboundPlay().register(ClientboundDietDataPacket.TYPE, ClientboundDietDataPacket.CODEC);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
