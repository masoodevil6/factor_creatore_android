package Retrofit.Models.CategoryAndForm;

import com.google.gson.annotations.SerializedName;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormPageModel;

public class InfoCheckFormFoCreateFactorRequestModel {

    @SerializedName("form")
    private FormModel form;

    @SerializedName("route")
    private String route;

    @SerializedName("slug")
    private String slug;

    public FormModel getForm() {
        return form;
    }

    public void setForm(FormModel form) {
        this.form = form;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }
}
