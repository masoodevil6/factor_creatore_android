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
import retrofit2.http.Streaming;

public interface IApiFactorRequest {

    @FormUrlEncoded
    @POST("/user/factors/search?search={search}")
    Call<List<UserFactorModel>> SearchUserFactors(@Path("search") String search);
    //Call<List<UserFactorModel>> SearchUserFactors();



    @FormUrlEncoded
    @POST("/user/factors/delete?search={search}")
    Call<List<UserFactorModel>> DeleteUserFactor(@Field("resNum") String resNum , @Path("search") String search );
    //Call<List<UserFactorModel>> DeleteUserFactor(@Field("resNum") String resNum );



    @Streaming
    @POST("/user/factors/download")
    Response<ResponseBody> DownloadUserFactor(@Field("resNum") String resNum );
    /*viewModelScope.launch {
        val responseBody=yourServiceInstance.downloadFile(url).body()
        saveFile(responseBody,pathWhereYouWantToSaveFile)
    }*/


    @FormUrlEncoded
    @POST("/user/factors/request-create-factor")
    Call<String> Factor(@Body TemplateDataFactor resNum );



}
