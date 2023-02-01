package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.AboutUs.AboutUsModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface IApiPublicRequest {

    @GET("/about-us")
    Call<AboutUsModel> AboutUsInfo();

    @GET("/subscribes?page={page}")
    Call<ListResultRequestModel<SubscribesModel>> Subscribes(@Path("page") String page);

    @GET("/forms/{subscribeSlug}?page={page}")
    Call<ListResultRequestModel<FormModel>> Forms(@Field("subscribeSlug") String subscribeSlug ,@Path("page") String page);

}
