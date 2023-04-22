package Retrofit.Models.Orders;

import java.util.List;

import Retrofit.Models.Banks.BankPaymentModel;

public class ResultInfoOrderModel {

    private List<OrderBasketModel> listBasket;
    private OrderInfoPriceModel infoPrice;
    private BankPaymentModel infoPayment;
    private List<BankPaymentModel> listPayment;
    private boolean isExistSuccessPayment;
    private boolean existRecord;
    private String codeOff;
    private long codeOffPrice;
    private String codeOffPriceText;
    private String codeOffPriceTextPass;
    private String userFullName;
    private String orderResNum;

    public List<OrderBasketModel> getListBasket() {
        return listBasket;
    }

    public void setListBasket(List<OrderBasketModel> listBasket) {
        this.listBasket = listBasket;
    }

    public OrderInfoPriceModel getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(OrderInfoPriceModel infoPrice) {
        this.infoPrice = infoPrice;
    }

    public BankPaymentModel getInfoPayment() {
        return infoPayment;
    }

    public void setInfoPayment(BankPaymentModel infoPayment) {
        this.infoPayment = infoPayment;
    }

    public List<BankPaymentModel> getListPayment() {
        return listPayment;
    }

    public void setListPayment(List<BankPaymentModel> listPayment) {
        this.listPayment = listPayment;
    }

    public boolean isExistSuccessPayment() {
        return isExistSuccessPayment;
    }

    public void setExistSuccessPayment(boolean existSuccessPayment) {
        isExistSuccessPayment = existSuccessPayment;
    }

    public boolean isExistRecord() {
        return existRecord;
    }

    public void setExistRecord(boolean existRecord) {
        this.existRecord = existRecord;
    }

    public String getCodeOff() {
        return codeOff;
    }

    public void setCodeOff(String codeOff) {
        this.codeOff = codeOff;
    }

    public long getCodeOffPrice() {
        return codeOffPrice;
    }

    public void setCodeOffPrice(long codeOffPrice) {
        this.codeOffPrice = codeOffPrice;
    }

    public String getCodeOffPriceText() {
        return codeOffPriceText;
    }

    public void setCodeOffPriceText(String codeOffPriceText) {
        this.codeOffPriceText = codeOffPriceText;
    }

    public String getCodeOffPriceTextPass() {
        return codeOffPriceTextPass;
    }

    public void setCodeOffPriceTextPass(String codeOffPriceTextPass) {
        this.codeOffPriceTextPass = codeOffPriceTextPass;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public String getOrderResNum() {
        return orderResNum;
    }

    public void setOrderResNum(String orderResNum) {
        this.orderResNum = orderResNum;
    }
}
