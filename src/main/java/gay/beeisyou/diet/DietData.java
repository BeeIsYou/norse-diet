package gay.beeisyou.diet;

import gay.beeisyou.DietAttributes;
import gay.beeisyou.NorseDiet;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;
import java.util.Optional;

public class DietData {
    private Optional<EatenFoodList> foodList;

    public static final AttributeModifier HEALTH_PENALTY = new AttributeModifier(
            NorseDiet.id("health_penalty"),
            -10,
            AttributeModifier.Operation.ADD_VALUE
    );

    public DietData() {
        this.foodList = Optional.empty();
    }

    public DietData(final Optional<EatenFoodList> foodList) {
        this.foodList = foodList;
    }

    public Optional<EatenFoodList> getFoodList() {
        return this.foodList;
    }

    public void replaceFoodList(final Optional<EatenFoodList> foodList, final Player player) {
        if (this.isActive()) {
            for (final Optional<EatenFood> food : this.foodList.get().foods()) {
                if (food.isPresent()) {
                    food.get().effects.remove(player, food.get());
                }
            }
        }
        this.foodList = foodList;
        if (foodList.isPresent()) {
            for (final Optional<EatenFood> food : foodList.get().foods()) {
                if (food.isPresent()) {
                    food.get().effects.apply(player, food.get());
                }
            }
        }
    }

    public boolean isActive() {
        return this.foodList.isPresent();
    }

    public void setFoodListSize(final Player player) {
        final int size = Mth.floor(player.getAttribute(DietAttributes.FOOD_SLOTS).getValue());
        if (size == 0) {
            if (this.foodList.isPresent()) {
                for (final Optional<EatenFood> food : this.foodList.get().foods()) {
                    food.ifPresent(eatenFood -> eatenFood.remove(player));
                }
            }
            this.foodList = Optional.empty();
            player.getAttribute(Attributes.MAX_HEALTH).removeModifier(HEALTH_PENALTY);
        } else {
            if (this.foodList.isEmpty()) {
                this.foodList = Optional.of(new EatenFoodList(List.of()));
            }
            this.foodList.get().resizeTo(player, size);
            player.getAttribute(Attributes.MAX_HEALTH).addOrReplacePermanentModifier(HEALTH_PENALTY);
        }
    }

    public void tick(final Player player) {
        this.foodList.ifPresent(eatenFoodList -> eatenFoodList.tick(player));
    }

    public void readAdditionalSaveData(final ValueInput input) {
         this.foodList = input.read("norse_diet:foodList", EatenFoodList.CODEC);
    }

    public void addAdditionalSaveData(final ValueOutput output) {
        this.foodList.ifPresent(eatenFoodList -> output.store("norse_diet:foodList", EatenFoodList.CODEC, eatenFoodList));
    }
}
