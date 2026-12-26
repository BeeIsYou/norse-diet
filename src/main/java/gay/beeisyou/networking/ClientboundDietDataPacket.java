package gay.beeisyou.networking;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.EatenFoodList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public record ClientboundDietDataPacket(Optional<EatenFoodList> foodList) implements CustomPacketPayload {
    public static Identifier IDENTIFIER = NorseDiet.id("client_diet_data");
    public static CustomPacketPayload.Type<ClientboundDietDataPacket> TYPE = new Type<>(IDENTIFIER);

    public static final StreamCodec<RegistryFriendlyByteBuf, ClientboundDietDataPacket> CODEC =
            EatenFoodList.STREAM_CODEC
                    .apply(ByteBufCodecs::optional)
                    .map(ClientboundDietDataPacket::new, ClientboundDietDataPacket::foodList);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
