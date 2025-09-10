package com.miku.first.inte;


public abstract class Duck {
    public abstract void display();

    /**
     * protected 受保护的 只有子类可以继承
     */
    protected QuackBehavior quackBehavior;

    protected FlyBehavior flyBehavior;

    public void performQuack(){
        quackBehavior.quack();
    }

    public void performFly(){
        flyBehavior.fly();
    }

    public void swim(){
        System.out.println("鸭子游泳");
    }

    public void setQuackBehavior(QuackBehavior quackBehavior) {
        this.quackBehavior = quackBehavior;
    }

    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }
}
