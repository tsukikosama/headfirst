package com.miku.first.demo;


public class WxPay implements PayPower {
    @Override
    public void pay() {
        System.out.println("微信支付");
    }
}
