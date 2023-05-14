package Retrofit.Models.PhoneStore;

import com.google.gson.annotations.SerializedName;

public class PhoneStorePurchaseModel {

    private long id;

    @SerializedName("purchase_status")
    private boolean purchaseStatus;
    @SerializedName("consumption_status")
    private boolean consumptionStatus;

    @SerializedName("purchase_state_title")
    private boolean purchaseStateTitle;
    @SerializedName("consumption_state_title")
    private boolean consumptionStateTitle;

    @SerializedName("order_id")
    private String orderId;
    @SerializedName("res_num")
    private String resNum;
    @SerializedName("purchase_time_persian")
    private String purchaseTimePersian;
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
    @SerializedName("off_price")
    private String offPrice;
    @SerializedName("total_price")
    private String totalPrice;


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

    public boolean isPurchaseStateTitle() {
        return purchaseStateTitle;
    }

    public void setPurchaseStateTitle(boolean purchaseStateTitle) {
        this.purchaseStateTitle = purchaseStateTitle;
    }

    public boolean isConsumptionStateTitle() {
        return consumptionStateTitle;
    }

    public void setConsumptionStateTitle(boolean consumptionStateTitle) {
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

    public String getPurchaseTimePersian() {
        return purchaseTimePersian;
    }

    public void setPurchaseTimePersian(String purchaseTimePersian) {
        this.purchaseTimePersian = purchaseTimePersian;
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
}
