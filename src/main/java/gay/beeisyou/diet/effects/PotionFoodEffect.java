package gay.beeisyou.diet.effects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.diet.EatenFood;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class PotionFoodEffect extends AbstractFoodEffect {
    public final Holder<MobEffect> effect;
    public final int amplifier;

    public static final MapCodec<PotionFoodEffect> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    MobEffect.CODEC.fieldOf("effect").forGetter(p -> p.effect),
                    Codec.INT.fieldOf("amplifier").forGetter(p -> p.amplifier)
            ).apply(instance, PotionFoodEffect::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PotionFoodEffect> STREAM_CODEC = StreamCodec.composite(
            MobEffect.STREAM_CODEC,
            p -> p.effect,
            ByteBufCodecs.INT,
            p -> p.amplifier,
            PotionFoodEffect::new
    );

    public PotionFoodEffect(Holder<MobEffect> effect, int amplifier) {
        this.effect = effect;
        this.amplifier = amplifier;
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
            player.addEffect(new MobEffectInstance(this.effect, food.getTimeLeft(), this.amplifier, true, true));
        }
    }

    @Override
    public void tick(Player player, EatenFood food) {
        if (!player.level().isClientSide()) {
            MobEffectInstance effectInstance = player.getEffect(this.effect);
            if (effectInstance != null && effectInstance.getAmplifier() <= this.amplifier && effectInstance.getDuration() < food.getTimeLeft()) {
                player.addEffect(new MobEffectInstance(this.effect, food.getTimeLeft(), this.amplifier, true, true));
            }
        }
    }

    @Override
    public void remove(Player player, EatenFood food) {
        if (!player.level().isClientSide()) {
            player.removeEffect(this.effect);
        }
    }

    @Override
    public void appendToTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder) {
        builder.accept(getEffectName(this.effect, this.amplifier).withStyle(ChatFormatting.BLUE));
    }

    public static MutableComponent getEffectName(final Holder<MobEffect> effect, int amplifier) {
        MutableComponent name = effect.value().getDisplayName().copy();
        if (amplifier >= 1 && amplifier <= 9) {
            name.append(CommonComponents.SPACE).append(Component.translatable("enchantment.level." + (amplifier + 1)));
        }

        return name;
    }
}
