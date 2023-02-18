package Retrofit.APIs;

import Retrofit.Models.Person.PersonInfo;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface IApiClientRequest {

    @POST("user/person/info")
    Call<PersonInfo> getUserInfo();

    @POST("user/person/set")
    Call<String> setUserInfo(@Body PersonInfo personInfo );



}
