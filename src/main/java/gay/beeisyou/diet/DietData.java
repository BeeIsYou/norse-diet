package gay.beeisyou.diet;

import gay.beeisyou.NorseDiet;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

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

    public DietData(Optional<EatenFoodList> foodList) {
        this.foodList = foodList;
    }

    public Optional<EatenFoodList> getFoodList() {
        return this.foodList;
    }

    public void replaceFoodList(Optional<EatenFoodList> foodList, Player player) {
        if (this.isActive()) {
            for (Optional<EatenFood> food : this.foodList.get().foods()) {
                if (food.isPresent()) {
                    food.get().effects.remove(player, food.get());
                }
            }
        }
        this.foodList = foodList;
        if (foodList.isPresent()) {
            for (Optional<EatenFood> food : foodList.get().foods()) {
                if (food.isPresent()) {
                    food.get().effects.apply(player, food.get());
                }
            }
        }
    }

    public boolean isActive() {
        return this.foodList.isPresent();
    }

    public void activate(Player player) {
        if (this.foodList.isEmpty()) {
            this.foodList = Optional.of(new EatenFoodList(player));
        }
        player.getAttribute(Attributes.MAX_HEALTH).addOrReplacePermanentModifier(HEALTH_PENALTY);
    }

    public void deactivate(Player player) {
        if (this.foodList.isPresent()) {
            for (Optional<EatenFood> food : this.foodList.get().foods()) {
                food.ifPresent(eatenFood -> eatenFood.effects.remove(player, eatenFood));
            }
        }
        this.foodList = Optional.empty();
        player.getAttribute(Attributes.MAX_HEALTH).removeModifier(HEALTH_PENALTY);
    }

    public void readAdditionalSaveData(final ValueInput input) {
         this.foodList = input.read("norse-diet:foodList", EatenFoodList.CODEC);
    }

    public void addAdditionalSaveData(final ValueOutput output) {
        this.foodList.ifPresent(eatenFoodList -> output.store("norse-diet:foodList", EatenFoodList.CODEC, eatenFoodList));
    }
}
