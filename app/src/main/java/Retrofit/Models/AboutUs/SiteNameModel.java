package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

public class SiteNameModel {

    @SerializedName("site_name_fa")
    private String AppNameFa;
    @SerializedName("site_name_en")
    private String AppNameEn;

    public String getAppNameFa() {
        return AppNameFa;
    }

    public void setAppNameFa(String appNameFa) {
        AppNameFa = appNameFa;
    }

    public String getAppNameEn() {
        return AppNameEn;
    }

    public void setAppNameEn(String appNameEn) {
        AppNameEn = appNameEn;
    }
}
