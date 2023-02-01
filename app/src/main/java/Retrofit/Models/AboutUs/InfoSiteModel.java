package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

public class InfoSiteModel {

    @SerializedName("address")
    private String address;
    @SerializedName("site_email")
    private String email;
    @SerializedName("site_phone")
    private String phone;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
