package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Retrofit.Models.TemplateFactor.TemplateDataFactor;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;

public interface IApiFactorRequest {

    @POST("user/factors/search")
    Call<List<UserFactorModel>> SearchUserFactors(@Query("search") String search);
    //Call<List<UserFactorModel>> SearchUserFactors();


    @FormUrlEncoded
    @POST("user/factors/delete")
    Call<List<UserFactorModel>> DeleteUserFactor(@Field("resNum") String resNum , @Query("search") String search );
    //Call<List<UserFactorModel>> DeleteUserFactor(@Field("resNum") String resNum );


    @FormUrlEncoded
    @Streaming
    @POST("user/factors/download")
    Call<ResponseBody> DownloadUserFactor(@Field("resNum") String resNum );
    /*viewModelScope.launch {
        val responseBody=yourServiceInstance.downloadFile(url).body()
        saveFile(responseBody,pathWhereYouWantToSaveFile)
    }*/



    @POST("user/factors/request-create-factor")
    Call<String> RequestCreateFactor(@Body TemplateDataFactor templateDataFactor );



}
