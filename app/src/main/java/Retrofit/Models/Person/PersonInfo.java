package Retrofit.Models.Person;

import com.google.gson.annotations.SerializedName;

public class PersonInfo {

    @SerializedName("name")
    private String clientName;

    @SerializedName("family")
    private String clientFamily;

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
}
