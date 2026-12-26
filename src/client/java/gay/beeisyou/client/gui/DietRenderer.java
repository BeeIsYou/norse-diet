package gay.beeisyou.client.gui;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.diet.EatenFood;
import gay.beeisyou.diet.EatenFoodList;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class DietRenderer {
    private static final Identifier SLOT_BG = NorseDiet.id("slot_bg");
    private static final Identifier SLOT_FG = NorseDiet.id("slot_fg");

    public static void renderListHud(Player player, GuiGraphicsExtractor guiGraphics) {
        Optional<EatenFoodList> foodList = ((DietDataHolder)player).diet$get().getFoodList();
        if (foodList.isEmpty()) {
            return;
        }
        int x = 0;
        int y = guiGraphics.guiHeight() - 20;
        int dx = 0;
        int dy = -20;
        for (int i = 0; i < foodList.get().size(); i++) {
            renderFoodSlot(guiGraphics, foodList.get().get(i).orElse(null), x, y);
            x += dx;
            y += dy;
        }
    }

    public static void renderFoodSlot(GuiGraphicsExtractor guiGraphics, @Nullable EatenFood food, int x, int y) {
        guiGraphics.blitSprite(GuiPipeline.TEXTURED, SLOT_BG, x, y, 20, 20);
        if (food != null) {
            guiGraphics.item(food.item, x + 2, y + 2);
            float progress = Math.clamp((float) food.getTimeLeft() / food.effects.maxDuration(), 0, 1);
            int width = (int) Math.ceil(20 * progress);
            guiGraphics.blitSprite(GuiPipeline.TEXTURED, SLOT_FG, x, y, width, 20);
        }
    }
}
