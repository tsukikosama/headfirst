package com.miku.third.coffeeDemo;


public class Espresso extends Beverage{

    public Espresso() {
        description = "Espresso";
    }

    @Override
    public double cost() {
        return 20;
    }
}
