package org.ecodrip.client.gui;

import org.ecodrip.client.EcoDripClientState;
import org.ecodrip.client.tracking.DropTracker;

public final class EcoDripSidePanel {
    private boolean open;
    private int x;
    private int y;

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

    public String summaryText() {
        DropTracker drops = EcoDripClientState.drops();
        return "EcoDrip | " + drops.count() + "/" + drops.goal() + (drops.active() ? " ARMED" : " IDLE");
    }

    public boolean handleAction(int actionIndex) {
        DropTracker drops = EcoDripClientState.drops();
        return switch (actionIndex) {
            case 0 -> {
                if (drops.active()) drops.stop();
                else drops.start(drops.goal());
                yield true;
            }
            case 1 -> {
                if (!drops.active()) drops.start(drops.goal());
                yield drops.recordManualDrop();
            }
            case 2 -> {
                drops.reset();
                yield true;
            }
            default -> false;
        };
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }
}
