package org.ecodrip.client.gui;

public final class EcoDripSidePanel {
    private boolean open;
    private int x;
    private int y;
    private int count;
    private int goal = 1;
    private boolean active;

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

    public void sync(int count, int goal, boolean active) {
        this.count = count;
        this.goal = Math.max(1, goal);
        this.active = active;
    }

    public String summaryText() {
        return "EcoDrip | " + count + "/" + goal + (active ? " ARMED" : " IDLE");
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }
}
