package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.CategoryAndForm.InfoCheckFormFoCreateFactorRequestModel;
import Retrofit.Models.CategoryAndForm.InfoFormRequestModel;
import Retrofit.Models.CategoryAndForm.ListFormsInCategoryRequestModel;
import Retrofit.Models.CategoryAndForm.ListInfoFormsRequestModel;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface IApiFormRequest {

    @FormUrlEncoded
    @POST("/user/forms/list-category-and-forms")
    Call<ListInfoFormsRequestModel> ListInfoForms(@Field("formId") long formId);

    @FormUrlEncoded
    @POST("/user/forms/list-forms-in-category")
    Call<ListFormsInCategoryRequestModel> ListFormsInCategory(@Field("FormCategoryId") long FormCategoryId);

    @FormUrlEncoded
    @POST("/user/forms/info-form-selected")
    Call<InfoFormRequestModel> InfoForm(@Field("formId") long formId);

    @FormUrlEncoded
    @POST("/user/forms/check-form-for-create-factor")
    Call<InfoCheckFormFoCreateFactorRequestModel> CheckFormFoCreateFactorRequestModel(@Field("formId") long formId);

}
