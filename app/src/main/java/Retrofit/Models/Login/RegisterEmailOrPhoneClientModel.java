package Retrofit.Models.Login;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;

public class RegisterEmailOrPhoneClientModel implements Parcelable {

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
    @SerializedName("otpSend")
    private String otpSend;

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

    public String getOtpSend() {
        return otpSend;
    }

    public void setOtpSend(String otpSend) {
        this.otpSend = otpSend;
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



    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByte(this.isValid ? (byte) 1 : (byte) 0);
        dest.writeString(this.token);
        dest.writeString(this.inputLogin);
        dest.writeLong(this.timerDown);
        dest.writeInt(this.otpType);
        dest.writeString(this.title);
        dest.writeString(this.msg);
    }

    public RegisterEmailOrPhoneClientModel() {
    }

    protected RegisterEmailOrPhoneClientModel(Parcel in) {
        this.isValid = in.readByte() != 0;
        this.token = in.readString();
        this.inputLogin = in.readString();
        this.timerDown = in.readLong();
        this.otpType = in.readInt();
        this.title = in.readString();
        this.msg = in.readString();
    }

    public static final Parcelable.Creator<RegisterEmailOrPhoneClientModel> CREATOR = new Parcelable.Creator<RegisterEmailOrPhoneClientModel>() {
        @Override
        public RegisterEmailOrPhoneClientModel createFromParcel(Parcel source) {
            return new RegisterEmailOrPhoneClientModel(source);
        }

        @Override
        public RegisterEmailOrPhoneClientModel[] newArray(int size) {
            return new RegisterEmailOrPhoneClientModel[size];
        }
    };
}
