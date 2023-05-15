package Retrofit.Models.PhoneStore;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import Retrofit.Models.Orders.OrderBasketModel;

public class PhoneStorePurchaseModel {

    private long id;

    @SerializedName("purchase_status")
    private boolean purchaseStatus;
    @SerializedName("consumption_status")
    private boolean consumptionStatus;

    @SerializedName("purchase_state_title")
    private String purchaseStateTitle;
    @SerializedName("consumption_state_title")
    private String consumptionStateTitle;

    @SerializedName("order_id")
    private String orderId;
    @SerializedName("res_num")
    private String resNum;
    @SerializedName("purchase_time")
    private String purchaseTime;
    @SerializedName("phone_store_title")
    private String phoneStoreTitle;

    @SerializedName("phone")
    private String phone;
    @SerializedName("email")
    private String email;

    @SerializedName("code_off")
    private String codeOff;
    @SerializedName("code_price")
    private String codePrice;


    @SerializedName("real_price")
    private String realPrice;
    @SerializedName("real_price_int")
    private long realPriceInt;

    @SerializedName("off_price")
    private String offPrice;
    @SerializedName("off_price_int")
    private long offPriceInt;

    @SerializedName("total_price")
    private String totalPrice;
    @SerializedName("total_price_int")
    private long totalPriceInt;

    @SerializedName("payment_price")
    private String paymentPrice;
    @SerializedName("payment_price_int")
    private long paymentPriceInt;

    @SerializedName("basket_info")
    private OrderBasketModel basketInfo;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isPurchaseStatus() {
        return purchaseStatus;
    }

    public void setPurchaseStatus(boolean purchaseStatus) {
        this.purchaseStatus = purchaseStatus;
    }

    public boolean isConsumptionStatus() {
        return consumptionStatus;
    }

    public void setConsumptionStatus(boolean consumptionStatus) {
        this.consumptionStatus = consumptionStatus;
    }


    public String getPurchaseStateTitle() {
        return purchaseStateTitle;
    }

    public void setPurchaseStateTitle(String purchaseStateTitle) {
        this.purchaseStateTitle = purchaseStateTitle;
    }

    public String getConsumptionStateTitle() {
        return consumptionStateTitle;
    }

    public void setConsumptionStateTitle(String consumptionStateTitle) {
        this.consumptionStateTitle = consumptionStateTitle;
    }


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public String getPurchaseTime() {
        return purchaseTime;
    }

    public void setPurchaseTime(String purchaseTime) {
        this.purchaseTime = purchaseTime;
    }

    public String getPhoneStoreTitle() {
        return phoneStoreTitle;
    }

    public void setPhoneStoreTitle(String phoneStoreTitle) {
        this.phoneStoreTitle = phoneStoreTitle;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodeOff() {
        return codeOff;
    }

    public void setCodeOff(String codeOff) {
        this.codeOff = codeOff;
    }

    public String getCodePrice() {
        return codePrice;
    }

    public void setCodePrice(String codePrice) {
        this.codePrice = codePrice;
    }

    public String getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(String realPrice) {
        this.realPrice = realPrice;
    }

    public String getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(String offPrice) {
        this.offPrice = offPrice;
    }

    public String getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(String totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getPaymentPrice() {
        return paymentPrice;
    }

    public void setPaymentPrice(String paymentPrice) {
        this.paymentPrice = paymentPrice;
    }

    public long getRealPriceInt() {
        return realPriceInt;
    }

    public void setRealPriceInt(long realPriceInt) {
        this.realPriceInt = realPriceInt;
    }

    public long getOffPriceInt() {
        return offPriceInt;
    }

    public void setOffPriceInt(long offPriceInt) {
        this.offPriceInt = offPriceInt;
    }

    public long getTotalPriceInt() {
        return totalPriceInt;
    }

    public void setTotalPriceInt(long totalPriceInt) {
        this.totalPriceInt = totalPriceInt;
    }

    public long getPaymentPriceInt() {
        return paymentPriceInt;
    }

    public void setPaymentPriceInt(long paymentPriceInt) {
        this.paymentPriceInt = paymentPriceInt;
    }

    public OrderBasketModel getBasketInfo() {
        return basketInfo;
    }

    public void setBasketInfo(OrderBasketModel basketInfo) {
        this.basketInfo = basketInfo;
    }
}
