package gay.beeisyou.diet.effects;

import gay.beeisyou.diet.EatenFood;
import net.minecraft.world.entity.player.Player;

public abstract class FoodEffect {
    public void apply(Player player, EatenFood food) {}
    public void tick(Player player, EatenFood food) {}
    public void remove(Player player, EatenFood food) {}
}
