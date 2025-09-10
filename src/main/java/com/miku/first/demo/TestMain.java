package com.miku.first.demo;


public class TestMain {
    public static void main(String[] args) {
        PayContext pay = new PayContext();
        pay.setPayPower(new WxPay());
        pay.pay();
    }
}
