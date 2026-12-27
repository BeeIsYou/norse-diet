package gay.beeisyou.client.gui;

import gay.beeisyou.NorseDiet;
import gay.beeisyou.client.DietConfig;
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

    public static void renderListHud(final Player player, final GuiGraphicsExtractor guiGraphics, DietConfig.HudPositioning position) {
        final Optional<EatenFoodList> foodList = ((DietDataHolder)player).diet$get().getFoodList();
        if (foodList.isEmpty()) {
            return;
        }
        int x = position.getStartX(guiGraphics.guiWidth());
        int y = position.getStartY(guiGraphics.guiHeight());
        final int dx = position.dx();
        final int dy = position.dy();
        for (int i = 0; i < foodList.get().size(); i++) {
            renderFoodSlot(guiGraphics, foodList.get().get(i).orElse(null), x, y, DietConfig.HUD_DEPLETION);
            x += dx;
            y += dy;
        }
    }

    public static void renderFoodSlot(final GuiGraphicsExtractor guiGraphics, @Nullable final EatenFood food, final int x, final int y, DietConfig.DepletionDir depletionDir) {
        guiGraphics.blitSprite(GuiPipeline.TEXTURED, SLOT_BG, x, y, 20, 20);
        if (food != null) {
            guiGraphics.item(food.item, x + 2, y + 2);
            final float progress = Math.clamp((float) food.getTimeLeft() / food.effects.duration(), 0, 1);
            final int size = (int) Math.ceil(20 * progress);
            depletionDir.blit(guiGraphics, SLOT_FG, x, y, 20, 20, size,  -1);
        }
    }
}
