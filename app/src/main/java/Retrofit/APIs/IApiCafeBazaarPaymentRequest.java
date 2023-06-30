package Retrofit.APIs;

import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import Retrofit.Models.PhoneStore.PurchaseInfoModel;
import Retrofit.Models.PhoneStore.ResultSaveBasketCafeBazaarModel;
import Retrofit.Models.Subscribes.SubscribeAndSelectedFormsModel;
import ir.cafebazaar.poolakey.entity.PurchaseInfo;
import retrofit2.Call;
import retrofit2.http.Body;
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

    @FormUrlEncoded
    @POST("cafe-bazaar/payment/save-basket")
    Call<ResultSaveBasketCafeBazaarModel> saveBasketCafeBazaar(@Field("subscribeSlug") String subscribeSlug , @Field("codeOff") String codeOff);

    @POST("cafe-bazaar/payment/check-consumption-payment")
    Call<PhoneStorePurchaseModel> checkConsumptionPayment(@Body PurchaseInfoModel purchaseInfoModel);

}
