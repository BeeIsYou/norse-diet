package gay.beeisyou.diet.effects;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.diet.EatenFood;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class AttributeFoodEffect extends AbstractFoodEffect {
    public final Holder<Attribute> attribute;
    public final AttributeModifier modifier;

    public static MapCodec<AttributeFoodEffect> CODEC = RecordCodecBuilder.mapCodec(instance ->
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
    public MapCodec<? extends AbstractFoodEffect> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, ? extends AbstractFoodEffect> streamCodec() {
        return STREAM_CODEC;
    }

    @Override
    public void apply(Player player, EatenFood food) {
        if (!player.level().isClientSide()) {
            player.getAttribute(attribute).addOrReplacePermanentModifier(modifier);
        }
    }

    @Override
    public void remove(Player player, EatenFood food) {
        if (!player.level().isClientSide()) {
            player.getAttribute(attribute).removeModifier(modifier);
        }
    }

    @Override
    public void appendToTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder) {
        ItemAttributeModifiers.Display.attributeModifiers().apply(builder, player, this.attribute, this.modifier);
    }
}
