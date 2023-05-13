package Retrofit.Models.Subscribes;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class SubscribeAndSelectedFormsModel {

    @SerializedName("subscribe")
    private SubscribesModel subscribe;

    @SerializedName("forms")
    private List<FormModel> forms;

    public SubscribesModel getSubscribe() {
        return subscribe;
    }

    public void setSubscribe(SubscribesModel subscribe) {
        this.subscribe = subscribe;
    }

    public List<FormModel> getForms() {
        return forms;
    }

    public void setForms(List<FormModel> forms) {
        this.forms = forms;
    }
}
