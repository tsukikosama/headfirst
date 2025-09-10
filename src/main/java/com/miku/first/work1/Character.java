package com.miku.first.work1;


public abstract class Character {

    WeaponBehavior weaponBehavior;

    protected void fight(){
        weaponBehavior.useWeapon();
    }

    public void setWeaponBehavior(WeaponBehavior weaponBehavior) {
        this.weaponBehavior = weaponBehavior;
    }

}
