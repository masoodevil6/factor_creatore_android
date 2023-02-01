package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.CategoryAndForm.ListInfoFormsRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface IApiSubscribeRequest {

    @FormUrlEncoded
    @POST("/user/subscribes/actives")
    Call<List<SubscribesModel>> ListSubscribesActive();


}
