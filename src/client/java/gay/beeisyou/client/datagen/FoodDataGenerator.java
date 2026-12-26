package gay.beeisyou.client.datagen;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.FoodEffects;
import gay.beeisyou.diet.effects.AbstractFoodEffect;
import gay.beeisyou.diet.effects.AttributeFoodEffect;
import gay.beeisyou.diet.effects.PotionFoodEffect;
import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public abstract class FoodDataGenerator extends FabricCodecDataProvider<FoodEffectReloadListener.FoodEffectListing> {
    public FoodDataGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, PackOutput.Target.DATA_PACK, "food_effect", FoodEffectReloadListener.FoodEffectListing.CODEC);
    }

    public static class Builder {
        private final Identifier name;
        private final int duration;
        private final List<ItemLike> items = new ArrayList<>();
        private final List<AbstractFoodEffect> effects = new ArrayList<>();

        protected Builder(Identifier name, int duration) {
            this.name = name;
            this.duration = duration;
        }

        protected Builder(Item item, int duration) {
            this.name = NorseDiet.id(BuiltInRegistries.ITEM.getKey(item).getPath());
            this.duration = duration;
            this.item(item);
        }

        public Builder item(ItemLike... items) {
            this.items.addAll(List.of(items));
            return this;
        }

        public Builder effects(AbstractFoodEffect... effects) {
            this.effects.addAll(List.of(effects));
            return this;
        }

        public Ingredient buildItems() {
            return Ingredient.of(this.items.stream());
        }

        public FoodEffects buildEffects() {
            return new FoodEffects(this.duration, this.effects);
        }

        public void apply(BiConsumer<Identifier, FoodEffectReloadListener.FoodEffectListing> provider) {
            provider.accept(this.name, new FoodEffectReloadListener.FoodEffectListing(
                    this.buildItems(), this.buildEffects()
            ));
        }

        public Builder attributeEffect(Holder<Attribute> attribute, double value, AttributeModifier.Operation operation) {
            Identifier attributeID = attribute.unwrapKey().get().identifier();
            return this.effects(new AttributeFoodEffect(
                attribute,
                new AttributeModifier(
                    Identifier.fromNamespaceAndPath(
                        this.name.getNamespace(),
                        this.name.getPath() + "_" + attributeID.getNamespace() + "_" + attributeID.getPath()
                    ),
                    value,
                    operation
                )
            ));
        }

        public Builder potionEffect(Holder<MobEffect> effect, int amplifier) {
            return this.effects(new PotionFoodEffect(effect, amplifier));
        }
    }
}
