package Retrofit.Models.CategoryAndForm.Forms;

import com.google.gson.annotations.SerializedName;

import Public.Variables;

public class FormImageModel {

    @SerializedName("indexArray")
    private FormImageIndexArrayModel indexArray;

    @SerializedName("currentImage")
    private String currentImage;

    public FormImageIndexArrayModel getIndexArray() {
        return indexArray;
    }

    public void setIndexArray(FormImageIndexArrayModel indexArray) {
        this.indexArray = indexArray;
    }

    public String getCurrentImage() {
        return currentImage;
    }

    public void setCurrentImage(String currentImage) {
        this.currentImage = currentImage;
    }

    public String getCurrentImageSource()
    {
        switch (getCurrentImage()) {
            case "large":
                return Variables.Web + getIndexArray().getLarge();
            case "medium":
                return Variables.Web + getIndexArray().getMedium();
            case "small":
                return Variables.Web + getIndexArray().getSmall();
        }
        return "";
    }


}
