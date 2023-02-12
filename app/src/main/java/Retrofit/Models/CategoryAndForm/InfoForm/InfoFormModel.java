package Retrofit.Models.CategoryAndForm.InfoForm;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class InfoFormModel {

    @SerializedName("page")
    private List<InfoFormPageModel> page;

    @SerializedName("description")
    private String description;

    public List<InfoFormPageModel> getPage() {
        return page;
    }

    public void setPage(List<InfoFormPageModel> page) {
        this.page = page;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
