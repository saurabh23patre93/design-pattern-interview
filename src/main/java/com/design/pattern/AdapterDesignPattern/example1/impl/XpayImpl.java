package com.design.pattern.AdapterDesignPattern.example1.impl;

import com.design.pattern.AdapterDesignPattern.example1.xpay.Xpay;

public class XpayImpl implements Xpay {

    private String creditCardNo;
    private String customerName;
    private String cardExpMonth;
    private String cardExpYear;
    private Short cardCVVNo;
    private Double amount;

    /**
     * @return
     */
    @Override
    public String getCreditCardNo() {
        return creditCardNo;
    }

    /**
     * @return
     */
    @Override
    public String getCustomerName() {
        return customerName;
    }

    /**
     * @return
     */
    @Override
    public String getCardExpMonth() {
        return cardExpMonth;
    }

    /**
     * @return
     */
    @Override
    public String getCardExpYear() {
        return cardExpYear;
    }

    /**
     * @return
     */
    @Override
    public Short getCardCVVNo() {
        return cardCVVNo;
    }

    /**
     * @return
     */
    @Override
    public Double getAmount() {
        return amount;
    }

    /**
     * @param creditCardNo
     */
    @Override
    public void setCreditCardNo(String creditCardNo) {
        this.creditCardNo = creditCardNo;
    }

    /**
     * @param customerName
     */
    @Override
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * @param cardExpMonth
     */
    @Override
    public void setCardExpMonth(String cardExpMonth) {
        this.cardExpMonth = cardExpMonth;
    }

    /**
     * @param cardExpYear
     */
    @Override
    public void setCardExpYear(String cardExpYear) {
        this.cardExpYear = cardExpYear;
    }

    /**
     * @param cardCVVNo
     */
    @Override
    public void setCardCVVNo(Short cardCVVNo) {
        this.cardCVVNo = cardCVVNo;
    }

    /**
     * @param amount
     */
    @Override
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "XpayImpl{" +
                "creditCardNo='" + creditCardNo + '\'' +
                ", customerName='" + customerName + '\'' +
                ", cardExpMonth='" + cardExpMonth + '\'' +
                ", cardExpYear='" + cardExpYear + '\'' +
                ", cardCVVNo=" + cardCVVNo +
                ", amount=" + amount +
                '}';
    }
}
