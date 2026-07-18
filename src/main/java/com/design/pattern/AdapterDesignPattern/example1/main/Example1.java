package com.design.pattern.AdapterDesignPattern.example1.main;

import com.design.pattern.AdapterDesignPattern.example1.PayD.PayD;
import com.design.pattern.AdapterDesignPattern.example1.impl.XpayImpl;
import com.design.pattern.AdapterDesignPattern.example1.impl.XpayToPayDAdapter;
import com.design.pattern.AdapterDesignPattern.example1.xpay.Xpay;

public class Example1 {
    public static void main(String[] args) {

        // Object for Xpay
        Xpay xpay = new XpayImpl();
        xpay.setCreditCardNo("4789565874102365");
        xpay.setCustomerName("Max Warner");
        xpay.setCardExpMonth("09");
        xpay.setCardExpYear("25");
        xpay.setCardCVVNo((short) 235);
        xpay.setAmount(2565.23);
        System.out.println("Xpay Object without Adapter Design pattern : " + xpay);

        PayD payD = new XpayToPayDAdapter(xpay);
        System.out.println("PayD Object with Adapter Design pattern : " + payD);
    }
}
