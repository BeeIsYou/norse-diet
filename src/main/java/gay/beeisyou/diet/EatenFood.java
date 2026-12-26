package gay.beeisyou.diet;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public class EatenFood {
    public final ItemStack item;
    private int timeLeft;
    public final FoodEffects effects;

    public static Codec<EatenFood> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
                ItemStack.CODEC.fieldOf("item").forGetter(f -> f.item),
                Codec.INT.fieldOf("timeLeft").forGetter(f -> f.timeLeft),
                FoodEffects.CODEC.fieldOf("effects").forGetter(f -> f.effects)
        ).apply(instance, EatenFood::new)
    );

    public static StreamCodec<RegistryFriendlyByteBuf, EatenFood> STREAM_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC,
            f -> f.item,
            ByteBufCodecs.INT,
            f -> f.timeLeft,
            FoodEffects.STREAM_CODEC,
            f -> f.effects,
            EatenFood::new
    );

    public EatenFood(ItemStack source, int timeLeft, FoodEffects effects) {
        this.item = source;
        this.timeLeft = timeLeft;
        this.effects = effects;
    }

    public EatenFood(ItemStack source) {
        this(source, 20*60*5, new FoodEffects(20*60*5)); // todo
    }

    public int getTimeLeft() {
        return this.timeLeft;
    }
}
