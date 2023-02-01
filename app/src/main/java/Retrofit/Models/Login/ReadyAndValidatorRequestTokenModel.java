package Retrofit.Models.Login;

import com.google.gson.annotations.SerializedName;

public class ReadyAndValidatorRequestTokenModel {

    @SerializedName("isValid")
    private boolean isValid;
    @SerializedName("timerDown")
    private long timerDown;
    @SerializedName("otpType")
    private int otpType;
    @SerializedName("otpInputLogin")
    private int otpInputLogin;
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

    public int getOtpInputLogin() {
        return otpInputLogin;
    }

    public void setOtpInputLogin(int otpInputLogin) {
        this.otpInputLogin = otpInputLogin;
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
