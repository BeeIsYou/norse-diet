package gay.beeisyou.diet;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record EatenFoodList(List<Optional<EatenFood>> foods) {
    public static final Codec<EatenFoodList> CODEC =
            EatenFood.CODEC.optionalFieldOf("food").codec()
            .listOf().xmap(EatenFoodList::new, EatenFoodList::foods);

    public static final StreamCodec<RegistryFriendlyByteBuf, EatenFoodList> STREAM_CODEC =
            EatenFood.STREAM_CODEC
                    .apply(ByteBufCodecs::optional)
                    .apply(ByteBufCodecs.list())
                    .map(EatenFoodList::new, EatenFoodList::foods);

    public EatenFoodList(List<Optional<EatenFood>> foods) {
        this.foods = new ArrayList<>(foods);
    }

    public int size() {
        return this.foods.size();
    }

    public Optional<EatenFood> get(int i) {
        return this.foods.get(i);
    }

    public EatenFoodList(Player player) {
        this(new ArrayList<>());
        for (int i = 0; i < 3; i++) { // todo custom food limit
            this.foods.add(Optional.empty());
        }
    }

    public boolean setFood(int i, ItemStack itemStack, Player player) {
        EatenFood food = EatenFood.tryGet(itemStack);
        if (food != null) {
            food.effects.apply(player, food);
            this.foods.set(i, Optional.of(food));
            return true;
        }
        return false;
    }

    public boolean tryConsume(ItemStack itemStack, Player player) {
        for (int i = 0; i < this.foods.size(); i++) {
            Optional<EatenFood> food = this.foods.get(i);
            if (food.isEmpty()) {
                return this.setFood(i, itemStack, player);
            } else if (itemStack.is(food.get().item.getItem())) {
                return false;
            }
        }

        return false;
    }
}
