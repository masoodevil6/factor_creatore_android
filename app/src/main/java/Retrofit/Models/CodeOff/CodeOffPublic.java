package Retrofit.Models.CodeOff;

import com.google.gson.annotations.SerializedName;

public class CodeOffPublic {

    @SerializedName("image")
    private String image;

    @SerializedName("image_width")
    private int imageWidth;

    @SerializedName("image_height")
    private int imageHeight;

    @SerializedName("code")
    private String code;


    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getImageWidth() {
        return imageWidth;
    }

    public void setImageWidth(int imageWidth) {
        this.imageWidth = imageWidth;
    }

    public int getImageHeight() {
        return imageHeight;
    }

    public void setImageHeight(int imageHeight) {
        this.imageHeight = imageHeight;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
