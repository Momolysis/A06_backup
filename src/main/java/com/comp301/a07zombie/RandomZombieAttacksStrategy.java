package com.comp301.a07zombie;

// two attacks, three calm phases
public class RandomZombieAttacksStrategy implements IDayStrategy {


  @Override
  public void execute(Base base, int milliseconds) throws InterruptedException {
    int part = milliseconds / 5;

    base.startAttack();
    Thread.sleep(part);

    base.endAttack();
    Thread.sleep(part);

    base.startAttack();
    Thread.sleep(part);

    base.endAttack();
    Thread.sleep(part);

    // last calm
    Thread.sleep(part);
  }
}
