package Retrofit.Models.AboutUs;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AboutUsModel {

    @SerializedName("siteName")
    private SiteNameModel siteName;

    @SerializedName("aboutUs")
    private String aboutUs;

    @SerializedName("infoSite")
    private InfoSiteModel infoSite;

    @SerializedName("socials")
    private List<SocialModel> socials;

    public SiteNameModel getSiteName() {
        return siteName;
    }

    public void setSiteName(SiteNameModel siteName) {
        this.siteName = siteName;
    }

    public String getAboutUs() {
        return aboutUs;
    }

    public void setAboutUs(String aboutUs) {
        this.aboutUs = aboutUs;
    }

    public InfoSiteModel getInfoSite() {
        return infoSite;
    }

    public void setInfoSite(InfoSiteModel infoSite) {
        this.infoSite = infoSite;
    }

    public List<SocialModel> getSocials() {
        return socials;
    }

    public void setSocials(List<SocialModel> socials) {
        this.socials = socials;
    }
}
