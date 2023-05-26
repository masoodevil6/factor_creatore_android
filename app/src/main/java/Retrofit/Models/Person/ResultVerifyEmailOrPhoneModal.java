package Retrofit.Models.Person;

import com.google.gson.annotations.SerializedName;

public class ResultVerifyEmailOrPhoneModal {

    private String token;
    private boolean status;
    private String msg;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
