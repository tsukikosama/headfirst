package com.miku.first.demo;


public class ZfbPay implements PayPower{
    @Override
    public void pay() {
        System.out.println("我使用了支付宝pay");
    }
}
