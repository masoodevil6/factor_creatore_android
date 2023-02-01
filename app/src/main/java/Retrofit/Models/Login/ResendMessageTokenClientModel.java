package Retrofit.Models.Login;

import com.google.gson.annotations.SerializedName;

public class ResendMessageTokenClientModel {

    @SerializedName("title")
    private String title;
    @SerializedName("msg")
    private String msg;
    @SerializedName("newToken")
    private String newToken;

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

    public String getNewToken() {
        return newToken;
    }

    public void setNewToken(String newToken) {
        this.newToken = newToken;
    }
}
