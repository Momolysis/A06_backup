package com.comp301.a07zombie;

// main controller
public class ZombieApocalypse {

  // shared base
  protected static Base base;

  // survivors
  protected static Survivor[] survivors;

  // survivor threads
  protected static Thread[] threads;


  // start sim
  public static void startSimulation(int n) {
    base = new Base();
    survivors = new Survivor[n];
    threads = new Thread[n];

    for (int i = 0; i < n; i++) {
      survivors[i] = new Survivor(base);
      threads[i] = new Thread(survivors[i], "Survivor-" + (i + 1));
      threads[i].start();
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

  // stop

  public static void endSimulation() {
    System.out.println("Simulation ending...");
    for (Survivor s : survivors) {
      s.stop();
    }
    for (Thread t : threads) {
      try {
        t.join();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }
    System.out.println("All survivors stopped. Simulation over.");
  }

  // entry point
  public static void main(String[] args) {
    startSimulation(55);
    simulateDayNightCycle(30000, new MyDayMyWayStrategy());
    endSimulation();
  }
}









