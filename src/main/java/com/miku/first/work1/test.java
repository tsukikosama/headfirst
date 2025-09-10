package com.miku.first.work1;


public class test {
    public static void main(String[] args) {
        Character character = new Queen();
        character.setWeaponBehavior(new BowAndArrowBehavior());
        character.fight();
    }
}
