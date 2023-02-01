package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

public class SiteNameModel {

    @SerializedName("site_name_fa")
    private int AppNameFa;
    @SerializedName("site_name_en")
    private int AppNameEn;

    public int getAppNameFa() {
        return AppNameFa;
    }

    public void setAppNameFa(int appNameFa) {
        AppNameFa = appNameFa;
    }

    public int getAppNameEn() {
        return AppNameEn;
    }

    public void setAppNameEn(int appNameEn) {
        AppNameEn = appNameEn;
    }
}
