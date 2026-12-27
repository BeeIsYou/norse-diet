package gay.beeisyou.client.datagen;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.itemdata.FoodEffectReloadListener;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

import static gay.beeisyou.DietAttributes.DAMAGE_TAKEN;
import static gay.beeisyou.DietAttributes.HEALTH_PER_MINUTE;
import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.*;
import static net.minecraft.world.entity.ai.attributes.Attributes.*;

public class NorseDietFoods extends FoodDataGenerator {
    public NorseDietFoods(final FabricPackOutput output, final CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    public String getName() {
        return "Norse Diet Food Generator";
    }

    @Override
    protected void configure(final BiConsumer<Identifier, FoodEffectReloadListener.FoodEffectListing> provider, final HolderLookup.Provider registryLookup) {
        final int minute = 20*60;
        // fruits prioritize regeneration
        new Builder(NorseDiet.id("basic_fruits"), minute * 3)
                .item(Items.APPLE, Items.MELON_SLICE, Items.SWEET_BERRIES)
                .attributeEffect(MAX_HEALTH, 2, ADD_VALUE)
                .attributeEffect(HEALTH_PER_MINUTE, 4, ADD_VALUE)
                .apply(provider);
        new Builder(Items.GLOW_BERRIES, minute * 3)
                .attributeEffect(HEALTH_PER_MINUTE, 6, ADD_VALUE)
                .potionEffect(MobEffects.GLOWING, 0)
                .apply(provider);
        // exclude (enchanted) golden apple, chorus fruit (because extra effects?)

        // veggies prioritize damage resistance
        new Builder(NorseDiet.id("basic_veggies"), minute * 3)
                .item(Items.CARROT, Items.POTATO, Items.BEETROOT)
                .attributeEffect(DAMAGE_TAKEN, -0.1, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.GOLDEN_CARROT, minute * 10)
                .attributeEffect(MAX_HEALTH, 2, ADD_VALUE)
                .attributeEffect(DAMAGE_TAKEN, -0.3, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.BAKED_POTATO, minute * 5)
                .attributeEffect(MAX_HEALTH, 2, ADD_VALUE)
                .attributeEffect(DAMAGE_TAKEN, -0.2, ADD_MULTIPLIED_TOTAL)
                .apply(provider);

        // seafoods prioritize aquatic stuff maybe
        new Builder(NorseDiet.id("raw_fishes"), minute * 3)
                .item(Items.COD, Items.SALMON, Items.TROPICAL_FISH)
                .attributeEffect(WATER_MOVEMENT_EFFICIENCY, 0.33, ADD_VALUE)
                .apply(provider);
        new Builder(NorseDiet.id("cooked_fishes"), minute * 5)
                .item(Items.COOKED_COD, Items.COOKED_SALMON)
                .attributeEffect(MAX_HEALTH, 2, ADD_VALUE)
                .attributeEffect(WATER_MOVEMENT_EFFICIENCY, 0.15, ADD_VALUE)
                .attributeEffect(ATTACK_DAMAGE, 0.1, ADD_MULTIPLIED_BASE)
                .apply(provider);
        new Builder(Items.DRIED_KELP, minute * 3)
                .attributeEffect(OXYGEN_BONUS, 1, ADD_VALUE)
                .apply(provider);

        // stews prioritize max health
        new Builder(Items.MUSHROOM_STEW, minute * 10)
                .attributeEffect(MAX_HEALTH, 8, ADD_VALUE)
                .attributeEffect(HEALTH_PER_MINUTE, 2, ADD_VALUE)
                .apply(provider);
        new Builder(Items.BEETROOT_SOUP, minute * 10)
                .attributeEffect(MAX_HEALTH, 6, ADD_VALUE)
                .attributeEffect(DAMAGE_TAKEN, -0.2, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.RABBIT_STEW, minute * 10)
                .attributeEffect(MAX_HEALTH, 6, ADD_VALUE)
                .attributeEffect(ATTACK_DAMAGE, 0.2, ADD_MULTIPLIED_BASE)
                .apply(provider);
        // exclude suspicious stew, too sus

        // meats prioritize damage
        new Builder(NorseDiet.id("raw_meats"), minute * 3)
                .item(Items.BEEF, Items.PORKCHOP, Items.MUTTON, Items.RABBIT)
                .attributeEffect(ATTACK_DAMAGE, 0.1, ADD_MULTIPLIED_BASE)
                .apply(provider);
        new Builder(Items.COOKED_BEEF, minute * 10)
                .attributeEffect(ATTACK_DAMAGE, 0.15, ADD_MULTIPLIED_BASE)
                .attributeEffect(MAX_HEALTH, 4, ADD_VALUE)
                .apply(provider);
        new Builder(Items.COOKED_PORKCHOP, minute * 10)
                .attributeEffect(ATTACK_DAMAGE, 0.25, ADD_MULTIPLIED_BASE)
                .apply(provider);
        new Builder(Items.COOKED_MUTTON, minute * 10)
                .attributeEffect(ATTACK_DAMAGE, 0.15, ADD_MULTIPLIED_BASE)
                .attributeEffect(DAMAGE_TAKEN, -0.05, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.COOKED_CHICKEN, minute * 10)
                .attributeEffect(ATTACK_DAMAGE, 0.15, ADD_MULTIPLIED_BASE)
                .attributeEffect(MOVEMENT_SPEED, 0.1, ADD_MULTIPLIED_BASE)
                .apply(provider);
        new Builder(Items.COOKED_RABBIT, minute * 10)
                .attributeEffect(ATTACK_DAMAGE, 0.15, ADD_MULTIPLIED_BASE)
                .attributeEffect(LUCK, 1, ADD_VALUE) // surely some other mod will make it useful right
                .apply(provider);

        // treats prioritize speeeed
        new Builder(Items.COOKIE, minute * 3)
                .attributeEffect(MOVEMENT_SPEED, 0.3, ADD_MULTIPLIED_BASE)
                .apply(provider);
        new Builder(Items.CAKE, minute * 3)
                .attributeEffect(MOVEMENT_SPEED, 0.3, ADD_MULTIPLIED_BASE)
                .attributeEffect(MINING_EFFICIENCY, 0.5, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.PUMPKIN_PIE, minute * 5)
                .attributeEffect(MOVEMENT_SPEED, 0.2, ADD_MULTIPLIED_BASE)
                .attributeEffect(MAX_HEALTH, 2, ADD_VALUE)
                .attributeEffect(DAMAGE_TAKEN, -0.1, ADD_MULTIPLIED_TOTAL)
                .apply(provider);
        new Builder(Items.HONEY_BOTTLE, minute * 10)
                .attributeEffect(MOVEMENT_SPEED, 0.25, ADD_MULTIPLIED_BASE)
                .apply(provider);

        new Builder(Items.BREAD, minute * 5)
                .attributeEffect(MAX_HEALTH, 4, ADD_VALUE)
                .attributeEffect(HEALTH_PER_MINUTE, 3, ADD_VALUE)
                .apply(provider);
    }
}
