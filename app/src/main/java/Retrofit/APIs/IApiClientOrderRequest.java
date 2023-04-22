package Retrofit.APIs;

import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Orders.OrderModel;
import Retrofit.Models.Orders.ResultInfoOrderModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IApiClientOrderRequest {

    @FormUrlEncoded
    @POST("user/orders/get-list-order")
    Call<ListResultRequestModel<OrderModel>> getListOrder(@Query("resNum") String resNum , @Query("isFinish") int isFinish);

    @FormUrlEncoded
    @POST("user/orders/get-info-order")
    Call<ResultInfoOrderModel> getInfoOrder(@Field("orderResNum") String orderResNum);

}
