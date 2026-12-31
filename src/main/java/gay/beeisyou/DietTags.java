package gay.beeisyou;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class DietTags {
    public static TagKey<Item> DIET_CLEANSER = TagKey.create(Registries.ITEM, NorseDiet.id("diet_cleanser"));
}
