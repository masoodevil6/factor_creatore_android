package Retrofit.Models.CategoryAndForm;

import com.google.gson.annotations.SerializedName;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;

public class InfoFormRequestModel {

    @SerializedName("infoForm")
    private InfoFormModel infoFormSelected;

    @SerializedName("form")
    private FormModel formSelected;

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
}
