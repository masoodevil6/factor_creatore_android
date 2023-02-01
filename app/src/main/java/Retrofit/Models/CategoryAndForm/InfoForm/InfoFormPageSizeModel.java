package Retrofit.Models.CategoryAndForm.InfoForm;

import com.google.gson.annotations.SerializedName;

public class InfoFormPageSizeModel {

    @SerializedName("name")
    private String name;

    @SerializedName("width")
    private String width;

    @SerializedName("height")
    private String height;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }


    public String getSize() { return  getWidth() + " * " + getHeight(); }
}
