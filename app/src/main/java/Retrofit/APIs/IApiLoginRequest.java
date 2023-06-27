package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.Login.ConfirmLoginClientModel;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;
import Retrofit.Models.ReportCrashModel;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface IApiLoginRequest {

    @POST("login/check-last-login")
    Call<CheckTokenAndEmailModel> checkTokenAndEmail();
    @POST("login/check-last-login")
    Call<CheckTokenAndEmailModel> checkTokenAndEmail(@Body ReportCrashModel reportCrashModel);


    @FormUrlEncoded
    @POST("login/register")
    Call<RegisterEmailOrPhoneClientModel> RegisterEmailOrPhoneClient(@Field("inputLogin") String inputLogin);


    @POST("login/resend-otp-token")
    Call<RegisterEmailOrPhoneClientModel> ResendMessageTokenClientModel(@Header("Authorization") String authorization);


    @FormUrlEncoded
    @POST("login/confirm-login")
    Call<ConfirmLoginClientModel> ConfirmLoginClient(@Header("Authorization") String authorization, @Field("otp_code") String otpCode);

}
