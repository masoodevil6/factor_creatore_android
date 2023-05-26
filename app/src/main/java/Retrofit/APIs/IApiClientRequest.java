package Retrofit.APIs;

import Retrofit.Models.Person.PersonInfo;
import Retrofit.Models.Person.ResultVerifyEmailOrPhoneModal;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface IApiClientRequest {

    @POST("user/person/full-name")
    Call<String> getFullNameClient();


    @POST("user/person/info")
    Call<PersonInfo> getUserInfo();

    @POST("user/person/set")
    Call<String> setUserInfo(@Body PersonInfo personInfo );

    @FormUrlEncoded
    @POST("user/person/send-code-verify-phone")
    Call<ResultVerifyEmailOrPhoneModal> sendCodeVerifyPhone(@Field("input") String input);

    @FormUrlEncoded
    @POST("user/person/send-code-verify-email")
    Call<ResultVerifyEmailOrPhoneModal> sendCodeVerifyEmail(@Field("input") String input);

    @FormUrlEncoded
    @POST("user/person/verify-code")
    Call<String> verifyCode(@Field("token") String token , @Field("code") String code);

}
