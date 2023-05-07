package Retrofit.Models.Rules;

import com.google.gson.annotations.SerializedName;

import Public.Variables;

public class RuleModel {


    private long id;
    private String title;
    private String description;
    private String image;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public String getUlrImage() {
        return Variables.Web + getImage();
    }

    public void setImage(String image) {
        this.image = image;
    }
}
