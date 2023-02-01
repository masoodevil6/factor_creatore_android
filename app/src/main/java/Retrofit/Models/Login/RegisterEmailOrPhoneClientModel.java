package Retrofit.Models.Login;

import com.google.gson.annotations.SerializedName;

public class RegisterEmailOrPhoneClientModel {

    @SerializedName("isValid")
    private boolean isValid;

    @SerializedName("token")
    private String token;
    @SerializedName("inputLogin")
    private String inputLogin;

    @SerializedName("timerDown")
    private long timerDown;
    @SerializedName("otpType")
    private int otpType;

    @SerializedName("title")
    private String title;
    @SerializedName("msg")
    private String msg;

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getInputLogin() {
        return inputLogin;
    }

    public void setInputLogin(String inputLogin) {
        this.inputLogin = inputLogin;
    }

    public long getTimerDown() {
        return timerDown;
    }

    public void setTimerDown(long timerDown) {
        this.timerDown = timerDown;
    }

    public int getOtpType() {
        return otpType;
    }

    public void setOtpType(int otpType) {
        this.otpType = otpType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
