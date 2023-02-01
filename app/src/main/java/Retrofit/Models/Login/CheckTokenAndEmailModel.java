package Retrofit.Models.Login;

import com.google.gson.annotations.SerializedName;

public class CheckTokenAndEmailModel {

    @SerializedName("inputLogin")
    private String inputLogin;
    @SerializedName("isValid")
    private boolean isValid;
    @SerializedName("status")
    private boolean status;
    @SerializedName("title")
    private String title;
    @SerializedName("msg")
    private String msg;

    public String getInputLogin() {
        return inputLogin;
    }

    public void setInputLogin(String inputLogin) {
        this.inputLogin = inputLogin;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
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
