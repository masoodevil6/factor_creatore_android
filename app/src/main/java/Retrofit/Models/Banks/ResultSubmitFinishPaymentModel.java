package Retrofit.Models.Banks;

import com.google.gson.annotations.SerializedName;

public class ResultSubmitFinishPaymentModel {

    @SerializedName("is_status")
    private Boolean isStatus;
    @SerializedName("order_res_num")
    private long orderRes;
    @SerializedName("order_id")
    private long orderId;
    @SerializedName("bank_name")
    private String bankName;
    private String description;
    private String mobile;
    private String email;
    @SerializedName("res_num")
    private String resNum;
    @SerializedName("ref_num")
    private String refNum;
    private String message;
    private String amount;
    @SerializedName("payment_price")
    private String paymentPrice;

    public Boolean getStatus() {
        return isStatus;
    }

    public void setStatus(Boolean status) {
        isStatus = status;
    }

    public long getOrderId() {
        return orderId;
    }

    public long getOrderRes() {
        return orderRes;
    }

    public void setOrderRes(long orderRes) {
        this.orderRes = orderRes;
    }

    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public String getRefNum() {
        return refNum;
    }

    public void setRefNum(String refNum) {
        this.refNum = refNum;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getPaymentPrice() {
        return paymentPrice;
    }

    public void setPaymentPrice(String paymentPrice) {
        this.paymentPrice = paymentPrice;
    }
}
