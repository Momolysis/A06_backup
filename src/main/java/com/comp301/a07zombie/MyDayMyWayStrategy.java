package com.comp301.a07zombie;

import java.util.Random;

// custom attack plan
public class MyDayMyWayStrategy implements IDayStrategy {
  
  @Override
  public void execute(Base base, int milliseconds) throws InterruptedException {
    Random rng = new Random();
    int total = milliseconds;
    int used = 0;

    //  random attacks
    for (int i = 0; i < 3; i++) {
      int calm = total / 12 + rng.nextInt(total / 12);
      Thread.sleep(calm);
      used += calm;

      base.startAttack();
      int attack = total / 10 + rng.nextInt(total / 10);
      Thread.sleep(attack);
      base.endAttack();
      used += attack;
    }

    // Remaining calm time
    int rest = total - used;
    if (rest > 0) {
      Thread.sleep(rest);
    }
  }
}





