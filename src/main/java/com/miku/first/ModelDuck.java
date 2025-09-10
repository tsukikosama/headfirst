package com.miku.first;


import com.miku.first.inte.Duck;
import com.miku.first.inte.FlyAndSwimWay;
import com.miku.first.inte.NoFlyWay;
import com.miku.first.inte.Quack;

public class ModelDuck extends Duck {
    public ModelDuck(){
        flyBehavior=new NoFlyWay();
        quackBehavior=new Quack();
    }
    @Override
    public void display(){
        System.out.println("我是模型鸭子");
    }

}
