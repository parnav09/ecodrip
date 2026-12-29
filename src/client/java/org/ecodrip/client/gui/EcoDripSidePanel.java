package org.ecodrip.client.gui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.ecodrip.client.EcoDripClientState;
import org.ecodrip.client.tracking.DropTracker;

public final class EcoDripSidePanel {
    private boolean open;
    private int x;
    private int y;
    private final int width = 148;
    private final int height = 128;

    public boolean isOpen() {
        return open;
    }

    public void toggle() {
        open = !open;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void render(GuiGraphicsExtractor graphics, Font font) {
        if (!open) return;

        DropTracker drops = EcoDripClientState.drops();
        graphics.fill(x, y, x + width, y + height, 0xE612151C);
        graphics.fill(x, y, x + width, y + 1, 0xFF67E8F9);

        graphics.text(font, "EcoDrip (26.3)", x + 8, y + 8, 0xFFFFFFFF, false);
        graphics.text(font, "Goal: " + drops.goal() + " drops", x + 8, y + 26, 0xFFCBD5E1, false);
        graphics.text(font, "Count: " + drops.count(), x + 8, y + 40, 0xFFCBD5E1, false);
        graphics.text(font, drops.active() ? "Status: ARMED" : "Status: IDLE", x + 8, y + 54, 0xFF67E8F9, false);

        drawButton(graphics, font, x + 8, y + 74, 62, 18, drops.active() ? "Stop" : "Start");
        drawButton(graphics, font, x + 76, y + 74, 64, 18, "+1 Drop");
        drawButton(graphics, font, x + 8, y + 98, 132, 18, "Reset");
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!open || button != 0) return false;

        DropTracker drops = EcoDripClientState.drops();
        if (inside(mouseX, mouseY, x + 8, y + 74, 62, 18)) {
            if (drops.active()) drops.stop();
            else drops.start(drops.goal());
            return true;
        }
        if (inside(mouseX, mouseY, x + 76, y + 74, 64, 18)) {
            if (!drops.active()) drops.start(drops.goal());
            drops.recordManualDrop();
            return true;
        }
        if (inside(mouseX, mouseY, x + 8, y + 98, 132, 18)) {
            drops.reset();
            return true;
        }
        return inside(mouseX, mouseY, x, y, width, height);
    }

    private static void drawButton(GuiGraphicsExtractor g, Font font, int bx, int by, int bw, int bh, String label) {
        g.fill(bx, by, bx + bw, by + bh, 0xFF232936);
        g.text(font, label, bx + 6, by + 5, 0xFFFFFFFF, false);
    }

    private static boolean inside(double mx, double my, int bx, int by, int bw, int bh) {
        return mx >= bx && mx <= bx + bw && my >= by && my <= by + bh;
    }
}
