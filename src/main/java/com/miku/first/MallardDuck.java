package com.miku.first;


import com.miku.first.inte.Duck;
import com.miku.first.inte.FlyAndSwimWay;
import com.miku.first.inte.NoFlyWay;
import com.miku.first.inte.Quack;

public class MallardDuck extends Duck {
    public MallardDuck() {
        flyBehavior = new NoFlyWay();
        quackBehavior = new Quack();
    }
    @Override
    public void display() {
        System.out.println("外观是绿头鸭");
    }

    @Override
    public void performQuack() {
        super.performQuack();
    }

    @Override
    public void performFly() {
        super.performFly();
    }

    @Override
    public void swim() {
        super.swim();
    }
}
