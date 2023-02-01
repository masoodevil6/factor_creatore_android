package Retrofit.Models.CategoryAndForm;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;

public class ListInfoFormsRequestModel {

    @SerializedName("formCategories")
    private List<FormCategoryModel> formCategories;

    @SerializedName("forms")
    private List<FormModel> forms;

    @SerializedName("infoForm")
    private InfoFormModel infoFormSelected;

    @SerializedName("form")
    private FormModel formSelected;

    @SerializedName("formCategoryId")
    private long formCategoryIdSelected;


    public List<FormCategoryModel> getFormCategories() {
        return formCategories;
    }

    public void setFormCategories(List<FormCategoryModel> formCategories) {
        this.formCategories = formCategories;
    }

    public List<FormModel> getForms() {
        return forms;
    }

    public void setForms(List<FormModel> forms) {
        this.forms = forms;
    }

    public InfoFormModel getInfoFormSelected() {
        return infoFormSelected;
    }

    public void setInfoFormSelected(InfoFormModel infoFormSelected) {
        this.infoFormSelected = infoFormSelected;
    }

    public FormModel getFormSelected() {
        return formSelected;
    }

    public void setFormSelected(FormModel formSelected) {
        this.formSelected = formSelected;
    }

    public long getFormCategoryIdSelected() {
        return formCategoryIdSelected;
    }

    public void setFormCategoryIdSelected(long formCategoryIdSelected) {
        this.formCategoryIdSelected = formCategoryIdSelected;
    }
}
