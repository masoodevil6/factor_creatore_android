package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.Subscribes.SubscribeAndSelectedFormsModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface IApiCafeBazaarPaymentRequest {

    @FormUrlEncoded
    @POST("cafe-bazaar/payment/check-code-off")
    Call<ResultCheckCodeOffModel> checkCodeOff(@Field("subscribeSlug") String subscribeSlug , @Field("codeOff") String codeOff);


    @FormUrlEncoded
    @POST("cafe-bazaar/payment/info-subscribe")
    Call<SubscribeAndSelectedFormsModel> subscribeAndSelectedForms(@Field("subscribeSlug") String subscribeSlug);

}
