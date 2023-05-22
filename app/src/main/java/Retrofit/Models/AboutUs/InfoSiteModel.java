package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

public class InfoSiteModel {

    @SerializedName("address")
    private String address = "";
    @SerializedName("site_email")
    private String email = "";
    @SerializedName("site_phone")
    private String phone = "";



    public String getAddress() {
        if (this.address!= null){
            return address;
        }
        return "-";
    }

    public void setAddress(String address) {
        this.address = address;
    }




    public String getEmail() {
        if (this.email!= null){
            return email;
        }
        return "-";
    }

    public void setEmail(String email) {
        this.email = email;
    }





    public String getPhone() {
        if (this.phone!= null){
            return phone;
        }
        return "-";
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
