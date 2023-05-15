package Retrofit.APIs;

import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Orders.OrderModel;
import Retrofit.Models.Orders.ResultInfoOrderModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IApiClientCafeBazaarPurchaseRequest {

    @FormUrlEncoded
    @POST("user/cafe-bazaar/get-list-purchases")
    Call<ListResultRequestModel<PhoneStorePurchaseModel>> getListPurchase(@Query("page") int page , @Field("resNum") String resNum , @Field("isFinish") int isFinish);

    @FormUrlEncoded
    @POST("user/cafe-bazaar/get-list-purchases")
    Call<ListResultRequestModel<PhoneStorePurchaseModel>> getListPurchase(@Query("page") int page , @Field("resNum") String resNum );

    @FormUrlEncoded
    @POST("user/cafe-bazaar/get-info-purchase")
    Call<PhoneStorePurchaseModel> getInfoPurchase(@Field("resNum") String purchaseResNum);

}
