package com.miku.third.coffeeDemo;


public class Soy extends Beverage{

    public Soy() {
        description = "豆浆";
    }

    @Override
    public double cost() {
        return 30;
    }
}
