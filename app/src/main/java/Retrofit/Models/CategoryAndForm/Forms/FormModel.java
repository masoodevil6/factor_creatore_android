package Retrofit.Models.CategoryAndForm.Forms;

import com.google.gson.annotations.SerializedName;

public class FormModel {

    @SerializedName("id")
    private long id;

    @SerializedName("name")
    private String name;

    @SerializedName("Images")
    private FormImageModel images;

    @SerializedName("form_category_id")
    private long formCategoryId;

    @SerializedName("subscribe_id")
    private long subscribeId;

    @SerializedName("active")
    private boolean active;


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

    public FormImageModel getImages() {
        return images;
    }

    public void setImages(FormImageModel images) {
        this.images = images;
    }

    public long getFormCategoryId() {
        return formCategoryId;
    }

    public void setFormCategoryId(long formCategoryId) {
        this.formCategoryId = formCategoryId;
    }

    public long getSubscribeId() {
        return subscribeId;
    }

    public void setSubscribeId(long subscribeId) {
        this.subscribeId = subscribeId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


    public String getActiveText() {
        if (isActive())
        {
            return "فعال";
        }
        return "غیرفعال";
    }

}
