package com.comp301.a07zombie;

import java.util.Random;

public class Survivor implements ISurvivor {

  private final Base base;

  private volatile boolean running;

  private boolean defending;

  private final Random rng = new Random();

  public Survivor(Base base) {
    if (base == null) {
      throw new IllegalArgumentException("Base cannot be null");
    }
    this.base = base;
    running = true;
    defending = false;
  }

  // pick task or defend
  protected void performAction() throws InterruptedException {
    if (base.isUnderAttack()) {
      defend();
      return;
    }

    int r = rng.nextInt(3);
    if (r == 0) {
      fortify();
    } else if (r == 1) {
      scavenge();
    } else {
      rest();
    }
  }

  // build walls
  protected void fortify() throws InterruptedException {
    System.out.println(Thread.currentThread().getName() + " fortifying the base");
    base.useTool("fortification");
    Thread.sleep(2000);
  }

  // go outside
  protected void scavenge() throws InterruptedException {
    System.out.println(Thread.currentThread().getName() + " scavenging for resources");
    int wait = 1000 * (1 + rng.nextInt(4));
    Thread.sleep(wait);
    base.addSupplies(2);
  }

  // rest
  protected void rest() throws InterruptedException {
    System.out.println(Thread.currentThread().getName() + " resting");
    Thread.sleep(12000);
  }

  // defend
  protected void defend() throws InterruptedException {
    defending = true;
    System.out.println(Thread.currentThread().getName() + " defending the base");
    Thread.sleep(2000);
    defending = false;
  }

  // check defense flag
  public boolean isDefending() {
    return defending;
  }

  @Override
  public void stop() {
    running = false;
    Thread.currentThread().interrupt();
  }


  // main loop
  @Override
  public void run() {
    while (running) {
      try {
        performAction();
      } catch (InterruptedException e) {
        running = false;
        Thread.currentThread().interrupt();
      }
    }
  }
}








