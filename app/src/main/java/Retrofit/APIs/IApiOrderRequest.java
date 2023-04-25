package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.Banks.BankModel;
import Retrofit.Models.Banks.ResultReadyForRequestPaymentModel;
import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;
import Retrofit.Models.Banks.ResultSubmitRequestPaymentModel;
import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.Orders.ResultListBasketModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface IApiOrderRequest {

    //--------------------------------------
    // Order/Basket
    //--------------------------------------
    @GET("order/basket/get-list-basket/{cookie}")
    Call<ResultListBasketModel> getListBasket(@Path("cookie") String cookie );

    @FormUrlEncoded
    @POST("order/basket/add-to-basket")
    Call<Long> addToBasket(@Field("cookie") String cookie , @Field("slug") String slug  );

    @FormUrlEncoded
    @POST("order/basket/delete-from-basket")
    Call<ResultListBasketModel> deleteFromBasket(@Field("cookie") String cookie ,@Field("basketId") long basketId  );




    //--------------------------------------
    // Order/Payment
    //--------------------------------------

    @FormUrlEncoded
    @POST("order/payment/get-list-banks")
    Call<ResultReadyForRequestPaymentModel> getListBanks(@Field("cookie") String cookie);

    @FormUrlEncoded
    @POST("order/payment/check-code-off")
    Call<ResultCheckCodeOffModel> checkCodeOff(@Field("cookie") String cookie , @Field("codeOff") String codeOff);

    @FormUrlEncoded
    @POST("order/payment/submit-request-payment")
    Call<ResultSubmitRequestPaymentModel> submitRequestPayment(@Field("cookie") String cookie , @Field("codeOff") String codeOff, @Field("className") String className);



    //--------------------------------------
    // Order/Result
    //--------------------------------------

    @FormUrlEncoded
    @POST("order/result/result-payment")
    Call<ResultSubmitFinishPaymentModel> resultPayment(@Field("resNum") String resNum);

}
