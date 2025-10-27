package com.comp301.a07zombie;

public class ZombieApocalypse {

  protected static Base base;

  protected static Survivor[] survivors;

  protected static Thread[] survivorThreads;

  // start sim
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

  // run day-night cycle
  public static void simulateDayNightCycle(int ms, IDayStrategy plan) {
    try {
      plan.execute(base, ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  // stop all
  public static void endSimulation() {
    System.out.println("Simulation ending...");
    for (Survivor s : survivors) {
      s.stop();
    }
    for (Thread t : survivorThreads) {
      try {
        t.join();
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
