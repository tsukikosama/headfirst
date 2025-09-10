package com.miku.first.inte;


public class NoFlyWay implements FlyBehavior{
    @Override
    public void fly() {
        System.out.println("不会飞");
    }
}
