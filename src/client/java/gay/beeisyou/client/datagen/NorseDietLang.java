package gay.beeisyou.client.datagen;

import gay.beeisyou.DietAttributes;
import gay.beeisyou.NorseDiet;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class NorseDietLang extends FabricLanguageProvider {
    protected NorseDietLang(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(NorseDiet.lang("tooltip.when_eaten"), "(%s) When Eaten:");
        translationBuilder.addAttribute(DietAttributes.FOOD_SLOTS, "Food Slots");
        translationBuilder.addAttribute(DietAttributes.HEALTH_PER_MINUTE, "Health Per Minute");
    }
}
