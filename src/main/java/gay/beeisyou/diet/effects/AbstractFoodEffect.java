package gay.beeisyou.diet.effects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.EatenFood;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.minecraft.core.Registry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;
import java.util.function.Function;

public abstract class AbstractFoodEffect {
    public static final ResourceKey<Registry<MapCodec<? extends AbstractFoodEffect>>> DISPATCH_CODEC =
            ResourceKey.createRegistryKey(NorseDiet.id("effect_registry_codec"));
    public static final Registry<MapCodec<? extends AbstractFoodEffect>> DISPATCH_CODEC_REGISTRY = FabricRegistryBuilder
            .create(DISPATCH_CODEC).buildAndRegister();
    public static final Codec<AbstractFoodEffect> CODEC = DISPATCH_CODEC_REGISTRY.byNameCodec().dispatch(
            AbstractFoodEffect::codec,
            Function.identity()
    );

    public static final ResourceKey<Registry<StreamCodec<RegistryFriendlyByteBuf, ? extends AbstractFoodEffect>>> DISPATCH_STREAM_CODEC =
            ResourceKey.createRegistryKey(NorseDiet.id("effect_registry_stream_codec"));
    public static final Registry<StreamCodec<RegistryFriendlyByteBuf, ? extends AbstractFoodEffect>> DISPATCH_STREAM_CODEC_REGISTRY = FabricRegistryBuilder
            .create(DISPATCH_STREAM_CODEC).buildAndRegister();
    public static final StreamCodec<RegistryFriendlyByteBuf, AbstractFoodEffect> STREAM_CODEC =
            ByteBufCodecs.registry(DISPATCH_STREAM_CODEC).dispatch(
                    AbstractFoodEffect::streamCodec,
                    Function.identity()
            );

    public static void register(final Identifier identifier, final MapCodec<? extends AbstractFoodEffect> codec, final StreamCodec<RegistryFriendlyByteBuf, ? extends AbstractFoodEffect> streamCodec) {
        Registry.register(DISPATCH_CODEC_REGISTRY, identifier, codec);
        Registry.register(DISPATCH_STREAM_CODEC_REGISTRY, identifier, streamCodec);
    }

    public static void init() {
        register(NorseDiet.id("attribute"), AttributeFoodEffect.CODEC, AttributeFoodEffect.STREAM_CODEC);
        register(NorseDiet.id("potion"), PotionFoodEffect.CODEC, PotionFoodEffect.STREAM_CODEC);
    }

    public abstract MapCodec<? extends AbstractFoodEffect> codec();
    public abstract StreamCodec<RegistryFriendlyByteBuf, ? extends AbstractFoodEffect> streamCodec();
    public void apply(final Player player, final EatenFood food) {}
    public void tick(final Player player, final EatenFood food) {}
    public void remove(final Player player, final EatenFood food) {}
    public void appendToTooltip(final Item.TooltipContext context, final TooltipDisplay display, @Nullable final Player player, final TooltipFlag tooltipFlag, final Consumer<Component> builder) {}
}
