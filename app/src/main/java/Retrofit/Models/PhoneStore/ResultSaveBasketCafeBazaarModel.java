package Retrofit.Models.PhoneStore;

import com.google.gson.annotations.SerializedName;

public class ResultSaveBasketCafeBazaarModel {

    @SerializedName("jwt_string")
    private String jwt;

    @SerializedName("res_num")
    private String res;

    @SerializedName("sku")
    private String sku;

    @SerializedName("status")
    private boolean status;

    @SerializedName("message")
    private boolean message;

    @SerializedName("rsa")
    private boolean rsa;


    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public String getRes() {
        return res;
    }

    public void setRes(String res) {
        this.res = res;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean isMessage() {
        return message;
    }

    public void setMessage(boolean message) {
        this.message = message;
    }

    public boolean isRsa() {
        return rsa;
    }

    public void setRsa(boolean rsa) {
        this.rsa = rsa;
    }
}
