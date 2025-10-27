package com.comp301.a07zombie;

// main controller
public class ZombieApocalypse {

  protected static Base base;
  protected static Survivor[] survivors;
  protected static Thread[] survivorThreads;

  public static void startSimulation(int n) {
    base = new Base();
    survivors = new Survivor[n];
    survivorThreads = new Thread[n];
    for (int i = 0; i < n; i++) {
      survivors[i] = new Survivor(base);
      survivorThreads[i] = new Thread(survivors[i], "Survivor-" + (i + 1));
      survivorThreads[i].start();
    }
    System.out.println("Simulation started with " + n + " survivors");
  }

  public static void simulateDayNightCycle(int ms, IDayStrategy plan) {
    try {
      plan.execute(base, ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  public static void endSimulation() {
    System.out.println("Simulation ending...");
    for (Survivor s : survivors) {
      s.stop();
    }
    for (Thread t : survivorThreads) {
      t.interrupt(); // wake any sleeping survivor
    }
    for (Thread t : survivorThreads) {
      try {
        t.join(); // wait for each to fully terminate
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }
    System.out.println("All survivors stopped. Simulation over.");
  }

  public static void main(String[] args) {
    startSimulation(55);
    simulateDayNightCycle(30000, new MyDayMyWayStrategy());
    endSimulation();
  }
}
