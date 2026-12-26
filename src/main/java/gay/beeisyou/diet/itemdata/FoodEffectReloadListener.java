package gay.beeisyou.diet.itemdata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.FoodEffects;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.minecraft.core.Holder;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class FoodEffectReloadListener extends SimpleReloadListener<HashMap<Holder<Item>, FoodEffects>> {
    public static HashMap<Item, FoodEffects> effectsMap = new HashMap<>();

    private final FileToIdConverter lister = FileToIdConverter.json("food_effect");

    @Override
    protected HashMap<Holder<Item>, FoodEffects> prepare(SharedState state) {
        HashMap<Holder<Item>, FoodEffects> effectsMap = new HashMap<>();
        for (Map.Entry<Identifier, Resource> entry : this.lister.listMatchingResources(state.resourceManager()).entrySet()) {
            Identifier location = entry.getKey();
            Identifier id = this.lister.fileToId(location);

            try (Reader reader = entry.getValue().openAsReader()) {
                FoodEffectListing.CODEC.parse(JsonOps.INSTANCE, StrictJsonParser.parse(reader)).ifSuccess(foodEffect -> {
                    foodEffect.foods.items().forEach(itemHolder -> {
                        // todo: rework how effects exist to be composable
                        if (effectsMap.containsKey(itemHolder)) {
                            NorseDiet.LOGGER.warn("Duplicate food effect entry for '{}' from '{}'", itemHolder.value(), location);
                            return;
                        }
                        effectsMap.put(itemHolder, foodEffect.effects);
                    });
                });
            } catch (IOException e) {
                NorseDiet.LOGGER.error("Couldn't parse data file '{}' from '{}'", id, location, e);
            }
        }
        return effectsMap;
    }

    @Override
    protected void apply(HashMap<Holder<Item>, FoodEffects> prepared, SharedState state) {
        effectsMap.clear();
        prepared.forEach((holder, effects) -> effectsMap.put(holder.value(), effects));
    }

    public static class FoodEffectListing {
        Ingredient foods;
        FoodEffects effects;

        public FoodEffectListing(Ingredient foods, FoodEffects effects) {
            this.foods = foods;
            this.effects = effects;
        }

        public static Codec<FoodEffectListing> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Ingredient.CODEC.fieldOf("food").forGetter(f -> f.foods),
                        FoodEffects.CODEC.fieldOf("effects").forGetter(f -> f.effects)
                ).apply(instance, FoodEffectListing::new)
        );
    }
}
