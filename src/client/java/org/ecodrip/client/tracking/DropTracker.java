package org.ecodrip.client.tracking;
public final class DropTracker {
  private int count, goal = 1;
  private boolean active;
  public synchronized void start(int g) { if (g < 1) throw new IllegalArgumentException(); goal = g; count = 0; active = true; }
  public synchronized void stop() { active = false; }
  public synchronized void reset() { count = 0; active = false; }
  public synchronized boolean recordManualDrop() { if (!active || count >= goal) return false; count++; if (count >= goal) active = false; return true; }
  public synchronized void setGoal(int g) { if (g < 1) throw new IllegalArgumentException(); goal = g; if (count >= goal) active = false; }
  public synchronized int count() { return count; }
  public synchronized int goal() { return goal; }
  public synchronized boolean active() { return active; }
  public synchronized boolean complete() { return count >= goal; }
}
