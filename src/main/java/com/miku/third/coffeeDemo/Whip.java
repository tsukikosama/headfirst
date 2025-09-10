package com.miku.third.coffeeDemo;


public class Whip extends Beverage{
    Beverage beverage;

    public Whip(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ",whip";
    }

    @Override
    public double cost() {
        return 50;
    }
}
