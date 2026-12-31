package gay.beeisyou.client.datagen;

import gay.beeisyou.DietTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.ItemIds;

import java.util.concurrent.CompletableFuture;

public class NorseDietTags extends FabricTagsProvider.ItemTagsProvider {
    public NorseDietTags(final FabricPackOutput output, final CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(final HolderLookup.Provider registries) {
        this.builder(DietTags.DIET_CLEANSER)
                .add(ItemIds.ROTTEN_FLESH, ItemIds.POISONOUS_POTATO, ItemIds.SPIDER_EYE, ItemIds.PUFFERFISH);
    }
}
