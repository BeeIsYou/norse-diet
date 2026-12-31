package gay.beeisyou.diet;

import com.mojang.serialization.Codec;
import gay.beeisyou.DietTags;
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

    public EatenFoodList(final List<Optional<EatenFood>> foods) {
        this.foods = new ArrayList<>(foods);
    }

    public int size() {
        return this.foods.size();
    }

    public Optional<EatenFood> get(final int i) {
        return this.foods.get(i);
    }

    public void resizeTo(final Player player, final int size) {
        if (this.foods.size() != size) {
            if (size == 0) {
                throw new RuntimeException("Trying to resize food list to 0! Disable via DietData instead");
            }
            while (this.foods.size() > size) {
                this.foods.removeLast().ifPresent(f -> f.remove(player));
            }
            while (this.foods.size() < size) {
                this.foods.add(Optional.empty());
            }
        }
    }

    public boolean setFood(final int i, final ItemStack itemStack, final Player player) {
        final EatenFood food = EatenFood.tryGet(itemStack);
        if (food != null) {
            this.foods.get(i).ifPresent(oldFood -> oldFood.remove(player));
            food.effects.apply(player, food);
            this.foods.set(i, Optional.of(food));
            return true;
        }
        return false;
    }

    public boolean canConsume(final ItemStack itemStack, final Player player) {
        if (itemStack.is(DietTags.DIET_CLEANSER)) {
            return true;
        }

        for (final Optional<EatenFood> food : this.foods) {
            if (food.isPresent()) {
                if (food.get().item.is(itemStack.getItem())) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean tryConsume(final ItemStack itemStack, final Player player) {
        if (itemStack.is(DietTags.DIET_CLEANSER)) {
            this.clear(player);
            return true;
        }

        for (int i = 0; i < this.foods.size(); i++) {
            final Optional<EatenFood> food = this.foods.get(i);
            if (food.isEmpty() || itemStack.is(food.get().item.getItem())) {
                return this.setFood(i, itemStack, player);
            }
        }

        return false;
    }

    private void clear(final Player player) {
        this.foods.replaceAll(food -> {
            food.ifPresent(eatenFood -> eatenFood.remove(player));
            return Optional.empty();
        });
    }

    public void tick(final Player player) {
        for (final Optional<EatenFood> food : this.foods) {
            food.ifPresent(eatenFood -> eatenFood.tick(player));
        }
        int realI = 0;
        for (int i = 0; i < this.foods.size(); i++) {
            final Optional<EatenFood> food = this.foods.get(i);
            if (food.isPresent()) {
                if (food.get().getTimeLeft() <= 0) {
                    this.foods.set(i, Optional.empty());
                    food.get().remove(player);
                } else {
                    if (realI != i) {
                        this.foods.set(realI, food);
                        this.foods.set(i, Optional.empty());
                    }
                    realI++;
                }
            }
        }
    }
}
