package Retrofit.Models.Banks;

import com.google.gson.annotations.SerializedName;

public class BankModel {

    @SerializedName("class_name")
    private String className;
    private String image;
    @SerializedName("image_title")
    private String imageTitle;
    @SerializedName("image_alt")
    private String imageAlt;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImageTitle() {
        return imageTitle;
    }

    public void setImageTitle(String imageTitle) {
        this.imageTitle = imageTitle;
    }

    public String getImageAlt() {
        return imageAlt;
    }

    public void setImageAlt(String imageAlt) {
        this.imageAlt = imageAlt;
    }
}
