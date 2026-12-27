package gay.beeisyou.diet;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import gay.beeisyou.diet.effects.AbstractFoodEffect;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public record FoodEffects(int duration, List<AbstractFoodEffect> effects) {
    public static Codec<FoodEffects> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("duration").forGetter(FoodEffects::duration),
                    AbstractFoodEffect.CODEC.listOf().fieldOf("effects").forGetter(FoodEffects::effects)
            ).apply(instance, FoodEffects::new)
    );

    public static StreamCodec<RegistryFriendlyByteBuf, FoodEffects> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            FoodEffects::duration,
            AbstractFoodEffect.STREAM_CODEC.apply(ByteBufCodecs.list()),
            FoodEffects::effects,
            FoodEffects::new
    );

    public void apply(Player player, EatenFood food) {
        for (AbstractFoodEffect effect : this.effects) {
            effect.apply(player, food);
        }
    }

    public void tick(Player player, EatenFood food) {
        for (AbstractFoodEffect effect : this.effects) {
            effect.tick(player, food);
        }
    }

    public void remove(Player player, EatenFood food) {
        for (AbstractFoodEffect effect : this.effects) {
            effect.remove(player, food);
        }
    }

    public void appendEffects(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag flag, Consumer<Component> consumer) {
        for (AbstractFoodEffect effect : this.effects) {
            effect.appendToTooltip(context, display, player, flag, consumer);
        }
    }
}
