package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

public class SiteNameModel {

    @SerializedName("site_name_fa")
    private String AppNameFa = "";
    @SerializedName("site_name_en")
    private String AppNameEn = "";



    public String getAppNameFa() {
        if (this.AppNameFa != null){
            return AppNameFa;
        }
        return "-";
    }

    public void setAppNameFa(String appNameFa) {
        AppNameFa = appNameFa;
    }





    public String getAppNameEn() {
        if (this.AppNameEn != null){
            return AppNameEn;
        }
        return "-";
    }

    public void setAppNameEn(String appNameEn) {
        AppNameEn = appNameEn;
    }
}
