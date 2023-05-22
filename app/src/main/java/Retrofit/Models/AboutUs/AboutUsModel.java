package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class AboutUsModel {

    @SerializedName("siteName")
    private SiteNameModel siteName = new SiteNameModel();

    @SerializedName("aboutUs")
    private String aboutUs = "";

    @SerializedName("infoSite")
    private InfoSiteModel infoSite = new InfoSiteModel();

    @SerializedName("socials")
    private List<SocialModel> socials = new ArrayList<>();






    public SiteNameModel getSiteName() {
        if (this.siteName != null){
            return siteName;
        }
        return new SiteNameModel();
    }

    public void setSiteName(SiteNameModel siteName) {
        this.siteName = siteName;
    }





    public String getAboutUs() {
        if (this.aboutUs!= null){
            return aboutUs;
        }
        return "-";
    }

    public void setAboutUs(String aboutUs) {
        this.aboutUs = aboutUs;
    }





    public InfoSiteModel getInfoSite() {
        if (this.infoSite!= null){
            return infoSite;
        }
        return new InfoSiteModel();
    }

    public void setInfoSite(InfoSiteModel infoSite) {
        this.infoSite = infoSite;
    }




    public List<SocialModel> getSocials() {
        if (this.socials != null){
            return socials;
        }
        return new ArrayList<>();
    }

    public void setSocials(List<SocialModel> socials) {
        this.socials = socials;
    }
}
