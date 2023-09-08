package Retrofit.Models.CategoryAndForm.Forms;

import com.google.gson.annotations.SerializedName;

import Public.Variables;

public class FormSelectedModel {

    @SerializedName("id")
    private long id;

    @SerializedName("name")
    private String name;

    @SerializedName("image")
    private String image;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return /*Variables.Web +*/ image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
