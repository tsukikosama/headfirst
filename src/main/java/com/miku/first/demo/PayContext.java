package com.miku.first.demo;


public class PayContext {
    private PayPower payPower;

    public void setPayPower(PayPower payPower) {
        this.payPower = payPower;
    }

    public void pay(){
        if (payPower == null) {
            throw new IllegalStateException("请先设置支付方式");
        }
        payPower.pay();
    }
}
