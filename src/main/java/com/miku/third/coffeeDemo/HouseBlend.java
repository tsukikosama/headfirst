package com.miku.third.coffeeDemo;


public class HouseBlend extends Beverage {


    public HouseBlend() {
        description = "House Blend Coffee";
    }

    @Override
    public double cost() {
        return 9.9;
    }

}
