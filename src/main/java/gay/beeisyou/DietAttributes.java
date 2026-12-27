package gay.beeisyou;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class DietAttributes {
    public static final Holder<Attribute> FOOD_SLOTS = register(
            "food_slots", new RangedAttribute(NorseDiet.lang("attribute.name.food_slots"),
                    0, 0, 6).setSyncable(true)
    );

    public static final Holder<Attribute> HEALTH_PER_MINUTE = register(
            "health_per_minute", new RangedAttribute(NorseDiet.lang("attribute.name.health_per_minute"),
                    0, -1200, 1200).setSyncable(true)
    );

    public static final Holder<Attribute> DAMAGE_TAKEN = register(
            "damage_taken", new RangedAttribute(NorseDiet.lang("attribute.name.damage_taken"),
                    1, 0, 100).setSentiment(Attribute.Sentiment.NEGATIVE).setSyncable(true)
    );

    public static void init() {}

    private static Holder<Attribute> register(final String name, final Attribute attribute) {
        return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, NorseDiet.id(name), attribute);
    }

    public static void addPlayerAttributes(final AttributeSupplier.Builder builder) {
        builder
                .add(FOOD_SLOTS, 3);
    }

    public static void addLivingEntityAttributes(final AttributeSupplier.Builder builder) {
        builder
                .add(HEALTH_PER_MINUTE, 0)
                .add(DAMAGE_TAKEN, 1);
    }
}
