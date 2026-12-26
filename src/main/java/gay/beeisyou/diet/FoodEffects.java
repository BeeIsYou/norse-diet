package gay.beeisyou.diet;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.effects.AttributeFoodEffect;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public record FoodEffects(int maxDuration, List<AttributeFoodEffect> effects) { // todo dispatch
    public static Codec<FoodEffects> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("maxDuration").forGetter(f -> f.maxDuration),
                    AttributeFoodEffect.CODEC.listOf().fieldOf("effects").forGetter(f -> f.effects)
            ).apply(instance, FoodEffects::new)
    );

    public static StreamCodec<RegistryFriendlyByteBuf, FoodEffects> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            f -> f.maxDuration,
            AttributeFoodEffect.STREAM_CODEC.apply(ByteBufCodecs.list()),
            f -> f.effects,
            FoodEffects::new
    );

    public FoodEffects(int maxDuration) { // todo debug
        this(maxDuration, List.of(
                new AttributeFoodEffect(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(NorseDiet.id("test"), 5, AttributeModifier.Operation.ADD_VALUE)
                )
        ));
    }

    public void apply(Player player, EatenFood food) {
        for (AttributeFoodEffect effect : this.effects) {
            effect.apply(player, food);
        }
    }

    public void tick(Player player, EatenFood food) {
        for (AttributeFoodEffect effect : this.effects) {
            effect.tick(player, food);
        }
    }

    public void remove(Player player, EatenFood food) {
        for (AttributeFoodEffect effect : this.effects) {
            effect.remove(player, food);
        }
    }
}
