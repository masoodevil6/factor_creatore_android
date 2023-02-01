package Retrofit.Models.CategoryAndForm.InfoForm;

import com.google.gson.annotations.SerializedName;

public class InfoFormModel {

    @SerializedName("page")
    private InfoFormPageModel page;

    @SerializedName("description")
    private String description;

    public InfoFormPageModel getPage() {
        return page;
    }

    public void setPage(InfoFormPageModel page) {
        this.page = page;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
