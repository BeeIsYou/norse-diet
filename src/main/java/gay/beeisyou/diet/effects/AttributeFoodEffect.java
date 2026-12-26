package gay.beeisyou.diet.effects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.diet.EatenFood;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

public class AttributeFoodEffect extends FoodEffect {
    public final Holder<Attribute> attribute;
    public final AttributeModifier modifier;

    public static Codec<AttributeFoodEffect> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Attribute.CODEC.fieldOf("attribute").forGetter(f -> f.attribute),
                    AttributeModifier.CODEC.fieldOf("modifier").forGetter(f -> f.modifier)
            ).apply(instance, AttributeFoodEffect::new)
    );

    public static StreamCodec<RegistryFriendlyByteBuf, AttributeFoodEffect> STREAM_CODEC = StreamCodec.composite(
            Attribute.STREAM_CODEC,
            f -> f.attribute,
            AttributeModifier.STREAM_CODEC,
            f -> f.modifier,
            AttributeFoodEffect::new
    );

    public AttributeFoodEffect(Holder<Attribute> attribute, AttributeModifier modifier) {
        this.attribute = attribute;
        this.modifier = modifier;
    }

    @Override
    public void apply(Player player, EatenFood food) {
        player.getAttribute(attribute).addOrReplacePermanentModifier(modifier);
    }

    @Override
    public void remove(Player player, EatenFood food) {
        player.getAttribute(attribute).removeModifier(modifier);
    }
}
