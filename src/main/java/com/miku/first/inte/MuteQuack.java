package com.miku.first.inte;


public class MuteQuack implements QuackBehavior{
    @Override
    public void quack() {
        System.out.println("......");
    }
}
