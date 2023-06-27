package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.AboutUs.AboutUsModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CodeOff.CodeOffPublic;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.ReportCrashModel;
import Retrofit.Models.Rules.RuleModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface IApiPublicRequest {

    @GET("about-us")
    Call<AboutUsModel> AboutUsInfo();

    @GET("get-rules/android")
    Call<List<RuleModel>> ListRules();

    @FormUrlEncoded
    @POST("subscribe/{subscribeSlug}")
    Call<SubscribesModel> Subscribe(@Path("subscribeSlug") String subscribeSlug , @Field("cookie") String cookie);

    @POST("subscribes")
    Call<ListResultRequestModel<SubscribesModel>> Subscribes(@Query("page") int page);

    @GET("forms/{subscribeSlug}")
    Call<ListResultRequestModel<FormModel>> Forms(@Path("subscribeSlug") String subscribeSlug ,@Query("page") int page);

    @GET("forms-selected")
    Call<List<FormModel>> FormsSelected();

    @POST("comments")
    Call<ListResultRequestModel<CommentModel>> Comments(@Query("page") int page);

    @GET("get-code-off-public")
    Call<String> CodeOffPublicImage();

}
