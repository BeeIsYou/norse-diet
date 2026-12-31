package gay.beeisyou.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class NorseDietDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(final FabricDataGenerator fabricDataGenerator) {
        final FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(NorseDietFoods::new);
		pack.addProvider(NorseDietLang::new);
		pack.addProvider(NorseDietTags::new);
	}
}
