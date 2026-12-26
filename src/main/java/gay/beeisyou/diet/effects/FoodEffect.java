package gay.beeisyou.diet.effects;

import gay.beeisyou.diet.EatenFood;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public abstract class FoodEffect {
    public void apply(Player player, EatenFood food) {}
    public void tick(Player player, EatenFood food) {}
    public void remove(Player player, EatenFood food) {}
    public void appendToTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder) {}
}
