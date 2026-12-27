package gay.beeisyou.client.gui;

import gay.beeisyou.client.DietConfig;
import gay.beeisyou.client.mixin.AbstractContainerScreenMixin;
import gay.beeisyou.diet.DietData;
import gay.beeisyou.diet.EatenFood;
import gay.beeisyou.diet.EatenFoodList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class DietWidget extends AbstractWidget {
    private final DietData data;
    private final AbstractRecipeBookScreen<?> screen;
    private final Supplier<Boolean> shouldHide;

    public DietWidget(final int x, final int y, final DietData data, final AbstractRecipeBookScreen<?> screen, final Supplier<Boolean> shouldHide) {
        super(x, y, 0, 0, CommonComponents.EMPTY);
        this.data = data;
        this.screen = screen;
        this.shouldHide = shouldHide;
    }

    @Override
    protected void extractWidgetRenderState(final GuiGraphicsExtractor graphics) {
        if (!this.shouldHide.get() && this.data.isActive()) {
            final AbstractContainerScreenMixin accessor = (AbstractContainerScreenMixin)this.screen;
            this.setX(accessor.getLeftPos() - 22);
            this.setY(accessor.getTopPos() + accessor.getImageHeight() - 46);
            int currentX = this.getX();
            int currentY = this.getY();
            final int dx = 0;
            final int dy = -20;
            final EatenFoodList foodList = this.data.getFoodList().get();
            for (int i = 0; i < foodList.size(); i++) {
                DietRenderer.renderFoodSlot(graphics, foodList.get(i).orElse(null), currentX, currentY, DietConfig.DepletionDir.RIGHT);
                currentX += dx;
                currentY += dy;
            }
        }

        this.setTooltip(null);
        final int hoveredSlot = this.getHoveredSlot(graphics.mouseX(), graphics.mouseY());
        if (hoveredSlot != -1) {
            final Optional<EatenFood> food = this.data.getFoodList().get().foods().get(hoveredSlot);
            if (food.isPresent()) {
                final ItemStack item = food.get().item;
                final int timeLeft = food.get().getTimeLeft();
                final int min = timeLeft / (20*60);
                final int sec = (timeLeft / 20) % 60;

                final List<Component> lines = new ArrayList<>();
                lines.add(
                        Component.literal("(%d:%02d)".formatted(min, sec)).append(CommonComponents.SPACE)
                        .append(item.getStyledHoverName())
                );
                final TooltipDisplay display = item.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
                food.get().effects.appendEffects(
                        Item.TooltipContext.of(Minecraft.getInstance().level),
                        display,
                        Minecraft.getInstance().player,
                        Minecraft.getInstance().options.advancedItemTooltips ? TooltipFlag.Default.ADVANCED : TooltipFlag.Default.NORMAL,
                        lines::add
                );
                this.setTooltip(Tooltip.createForItem(lines, item));
            }
        }
    }

    // returns -1 for no index
    public int getHoveredSlot(final double x, final double y) {
        if (this.data.isActive()) {
            if (x >= this.getX() && x <= this.getX() + 20) {
                final int i = Mth.ceil((this.getY() - y) / 20);
                if (i >= 0 && i < this.data.getFoodList().get().size()) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    protected boolean areCoordinatesInRectangle(final double x, final double y) {
        return this.getHoveredSlot(x, y) != -1;
    }

    @Override
    protected void updateWidgetNarration(final NarrationElementOutput output) {

    }
}
