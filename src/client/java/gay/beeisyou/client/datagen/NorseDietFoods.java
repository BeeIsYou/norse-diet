package gay.beeisyou.client.datagen;

import gay.beeisyou.DietAttributes;
import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class NorseDietFoods extends FoodDataGenerator {
    public NorseDietFoods(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    public String getName() {
        return "Norse Diet Food Generator";
    }

    @Override
    protected void configure(BiConsumer<Identifier, FoodEffectReloadListener.FoodEffectListing> provider, HolderLookup.Provider registryLookup) {
        new Builder(NorseDiet.id("bread"), 20*60*5)
                .item(Items.BREAD)
                .attributeEffect(Attributes.MAX_HEALTH, 4, AttributeModifier.Operation.ADD_VALUE)
                .apply(provider);

        new Builder(NorseDiet.id("carrot"), 20*60*5)
                .item(Items.CARROT)
                .attributeEffect(Attributes.MAX_HEALTH, 2, AttributeModifier.Operation.ADD_VALUE)
                .potionEffect(MobEffects.GLOWING, 0)
                .apply(provider);

        new Builder(NorseDiet.id("honey_bottle"), 20*60*5)
                .item(Items.HONEY_BOTTLE)
                .attributeEffect(Attributes.MAX_HEALTH, 4, AttributeModifier.Operation.ADD_VALUE)
                .apply(provider);

        new Builder(Items.SWEET_BERRIES, 20*60*5)
                .attributeEffect(DietAttributes.HEALTH_PER_MINUTE, 2, AttributeModifier.Operation.ADD_VALUE)
                .apply(provider);
    }
}
