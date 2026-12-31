package gay.beeisyou.client.datagen;

import gay.beeisyou.DietAttributes;
import gay.beeisyou.DietTags;
import gay.beeisyou.NorseDiet;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class NorseDietLang extends FabricLanguageProvider {
    protected NorseDietLang(final FabricPackOutput packOutput, final CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(final HolderLookup.Provider registryLookup, final TranslationBuilder translationBuilder) {
        translationBuilder.add(NorseDiet.lang("tooltip.when_eaten_timer"), "(%s) When Eaten:");
        translationBuilder.add(NorseDiet.lang("tooltip.when_eaten"), "When Eaten:");
        translationBuilder.add(NorseDiet.lang("tooltip.clears_effects"), "Clears All Food Effects");
        translationBuilder.addAttribute(DietAttributes.FOOD_SLOTS, "Food Slots");
        translationBuilder.addAttribute(DietAttributes.HEALTH_PER_MINUTE, "Health Per Minute");
        translationBuilder.addAttribute(DietAttributes.DAMAGE_TAKEN, "Damage Taken");
        translationBuilder.add(DietTags.DIET_CLEANSER, "Food Effect Clearer");
    }
}
