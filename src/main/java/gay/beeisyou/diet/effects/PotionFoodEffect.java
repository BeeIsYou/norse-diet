package gay.beeisyou.diet.effects;

import gay.beeisyou.diet.EatenFood;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class PotionFoodEffect extends FoodEffect {
    public final Holder<MobEffect> effect;
    public final int amplifier;

    public PotionFoodEffect(Holder<MobEffect> effect, int amplifier) {
        this.effect = effect;
        this.amplifier = amplifier;
    }

    @Override
    public void apply(Player player, EatenFood food) {
        player.addEffect(new MobEffectInstance(this.effect, this.amplifier, food.getTimeLeft()));
    }

    @Override
    public void appendToTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder) {
        // todo
    }
}
