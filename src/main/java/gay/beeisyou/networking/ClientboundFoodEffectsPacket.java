package gay.beeisyou.networking;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.FoodEffects;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.HashMap;

public record ClientboundFoodEffectsPacket(HashMap<Holder<Item>, FoodEffects> effectsMap) implements CustomPacketPayload {
    public static Identifier IDENTIFIER = NorseDiet.id("client_food_effects");
    public static CustomPacketPayload.Type<ClientboundFoodEffectsPacket> TYPE = new Type<>(IDENTIFIER);

    public static ClientboundFoodEffectsPacket holderless(HashMap<Item, FoodEffects> effectsMap) {
        HashMap<Holder<Item>, FoodEffects> holderMap = new HashMap<>();
        effectsMap.forEach(((item, effects) -> {
            holderMap.put(Holder.direct(item), effects);
        }));
        return new ClientboundFoodEffectsPacket(holderMap);
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, ClientboundFoodEffectsPacket> CODEC =
            ByteBufCodecs.map(
                    HashMap::new,
                    Item.STREAM_CODEC,
                    FoodEffects.STREAM_CODEC
            ).map(ClientboundFoodEffectsPacket::new, ClientboundFoodEffectsPacket::effectsMap);


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
