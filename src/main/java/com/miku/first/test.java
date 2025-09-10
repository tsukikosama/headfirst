package com.miku.first;


import com.miku.first.inte.Duck;
import com.miku.first.inte.GaGaMachine;
import com.miku.first.inte.UseRocketFlyWay;

public class test {
    public static void main(String[] args) {
//        Duck duck = new MallardDuck();
//        duck.performFly();
//        duck.performQuack();
//        duck.display();

        Duck modelDuck = new ModelDuck();
        modelDuck.swim();
        modelDuck.performFly();
        modelDuck.performQuack();
        modelDuck.setFlyBehavior(new UseRocketFlyWay());
        modelDuck.performFly();
        modelDuck.setQuackBehavior(new GaGaMachine());
        modelDuck.performQuack();
    }
}
