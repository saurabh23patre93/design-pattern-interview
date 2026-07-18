package com.design.pattern.AdapterDesignPattern.example1.impl;

import com.design.pattern.AdapterDesignPattern.example1.PayD.PayD;
import com.design.pattern.AdapterDesignPattern.example1.xpay.Xpay;

public class XpayToPayDAdapter implements PayD {

    private String custCardNo;
    private String cardOwnerName;
    private String cardExpMonthDate;
    private Integer cVVNo;
    private Double totalAmount;

    private final Xpay xpay;

    public XpayToPayDAdapter(Xpay xpay) {
        this.xpay = xpay;
        setProp();
    }

    private void setProp() {
        setCardOwnerName(this.xpay.getCustomerName());
        setCustCardNo(this.xpay.getCreditCardNo());
        setCardExpMonthDate(this.xpay.getCardExpMonth()+"/"+this.xpay.getCardExpYear());
        setCVVNo(this.xpay.getCardCVVNo().intValue());
        setTotalAmount(this.xpay.getAmount());
    }

    @Override
    public String toString() {
        return "XpayToPayDAdapter{" +
                "custCardNo='" + custCardNo + '\'' +
                ", cardOwnerName='" + cardOwnerName + '\'' +
                ", cardExpMonthDate='" + cardExpMonthDate + '\'' +
                ", cVVNo=" + cVVNo +
                ", totalAmount=" + totalAmount +
                '}';
    }

    /**
     * @return
     */
    @Override
    public String getCustCardNo() {
        return this.custCardNo;
    }

    /**
     * @return
     */
    @Override
    public String getCardOwnerName() {
        return this.cardOwnerName;
    }

    /**
     * @return
     */
    @Override
    public String getCardExpMonthDate() {
        return this.cardExpMonthDate;
    }

    /**
     * @return
     */
    @Override
    public Integer getCVVNo() {
        return this.cVVNo;
    }

    /**
     * @return
     */
    @Override
    public Double getTotalAmount() {
        return this.totalAmount;
    }

    /**
     * @param custCardNo
     */
    @Override
    public void setCustCardNo(String custCardNo) {
        this.custCardNo = custCardNo;
    }

    /**
     * @param cardOwnerName
     */
    @Override
    public void setCardOwnerName(String cardOwnerName) {
        this.cardOwnerName = cardOwnerName;
    }

    /**
     * @param cardExpMonthDate
     */
    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        this.cardExpMonthDate = cardExpMonthDate;
    }

    /**
     * @param cVVNo
     */
    @Override
    public void setCVVNo(Integer cVVNo) {
        this.cVVNo = cVVNo;
    }

    /**
     * @param totalAmount
     */
    @Override
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
