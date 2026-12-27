package gay.beeisyou.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

public class DietConfig {

    // where it is placed in the HUD
    public enum HudAnchoring {
        BOTTOM_LEFT ( 20, -20,   0, -20),
        BOTTOM_RIGHT(-20, -20, -20,  20);

        public final int dx;
        public final int dy;
        public final int startX;
        public final int startY;

        HudAnchoring(final int dx, final int dy, final int startX, final int startY) {
            this.dx = dx;
            this.dy = dy;
            this.startX = startX;
            this.startY = startY;
        }

        public int getStartX(final int guiWidth) {
            if (this.startX < 0) {
                return guiWidth + this.startX;
            }
            return this.startX;
        }

        public int getStartY(final int guiHeight) {
            if (this.startY < 0) {
                return guiHeight + this.startY;
            }
            return this.startY;
        }
    }

    // placement + list growth direction
    public record HudPositioning(HudAnchoring anchoring, boolean horizontal) {
        public int dx() {
            return this.horizontal ? this.anchoring.dx : 0;
        }

        public int dy() {
            return this.horizontal ? 0 : this.anchoring.dy;
        }

        public int getStartX(final int guiWidth) {
            return this.anchoring.getStartX(guiWidth);
        }

        public int getStartY(final int guiHeight) {
            return this.anchoring.getStartY(guiHeight);
        }
    }

    // which direction the bars move
    public enum DepletionDir {
        DOWN (false, true ),
        UP   (false, false),
        LEFT (true,  false),
        RIGHT(true,  true );

        public final boolean horizontal;
        public final boolean negative;
        DepletionDir(final boolean horizontal, final boolean negative) {
            this.horizontal = horizontal;
            this.negative = negative;
        }

        public void blit(final GuiGraphicsExtractor guiGraphics, final Identifier sprite,
                         final int x, final int y, final int width, final int height, final int size, final int color) {

            guiGraphics.blitSprite(GuiPipeline.TEXTURED, sprite,
                    width, height, // sprite w/h
                    this.negative && this.horizontal ? width - size : 0, // texture x
                    this.negative && !this.horizontal ? width - size : 0, // texture y
                    x + (this.negative && this.horizontal ? width - size : 0), // x
                    y + (this.negative && !this.horizontal ? width - size : 0), // y
                    this.horizontal ? size : width, !this.horizontal ? size : height, // width/height
                    color
            );
        }
    }

    public static final HudPositioning POSITION = new HudPositioning(HudAnchoring.BOTTOM_LEFT, true);
    public static final DepletionDir HUD_DEPLETION = DepletionDir.DOWN;
}
