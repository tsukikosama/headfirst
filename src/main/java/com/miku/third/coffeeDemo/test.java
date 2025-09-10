package com.miku.third.coffeeDemo;


public class test {
    public static void main(String[] args) {
        Beverage beverage = new Espresso();

        System.out.println(beverage.description);

        Beverage beverage1 = new HouseBlend();
        beverage1 = new Mocha(beverage1);
        beverage1 = new Whip(beverage1);
    }
}
