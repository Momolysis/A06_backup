package com.comp301.a07zombie;

public class QuietDayStrategy implements IDayStrategy {

  @Override
  public void execute(Base base, int milliseconds) throws InterruptedException {
    Thread.sleep(milliseconds);
  }
}


