package com.comp301.a07zombie;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Base implements IBase {

  // total supply count
  private int stock;

  // lock for tool
  private final Lock toolLock = new ReentrantLock();

  // attack flag
  private boolean underAttack;

  public Base() {
    stock = 0;
    underAttack = false;
  }



  // add supplies safely
  @Override
  public synchronized void addSupplies(int count) {
    if (count <= 0) {
      throw new IllegalArgumentException("Count must be positive");
    }
    stock += count;
    String who = Thread.currentThread().getName();
    System.out.println(who + " added " + count + " supplies. total = " + stock);
  }

  // get supply count
  @Override
  public synchronized int getSupplyCount() {
    return stock;
  }

  // use shared tool
  @Override
  public void useTool(String task) {
    toolLock.lock();
    try {
      String who = Thread.currentThread().getName();
      System.out.println(who + " using tool for " + task);
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      System.out.println(who + " done with tool");
    } finally {
      toolLock.unlock();
    }
  }



  // check if under attack
  public synchronized boolean isUnderAttack() {
    return underAttack;
  }

  // start attack
  public synchronized void startAttack() {
    if (!underAttack) {
      underAttack = true;
      System.out.println("Zombies are attacking the base!");
    }
  }

  // end attack
  public synchronized void endAttack() {
    if (underAttack) {
      underAttack = false;
      System.out.println("Attack ended. Survivors held the line.");
    }
  }
}




