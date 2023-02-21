package Retrofit.Models.Person;

import com.google.gson.annotations.SerializedName;

public class PersonInfo {

    @SerializedName("name")
    private String clientName;

    @SerializedName("family")
    private String clientFamily;

    @SerializedName("mobile")
    private String clientPhone;

    @SerializedName("email")
    private String clientEmail;

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientFamily() {
        return clientFamily;
    }

    public void setClientFamily(String clientFamily) {
        this.clientFamily = clientFamily;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }
}
