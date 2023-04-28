package Retrofit.APIs;

import java.util.List;

import Retrofit.Models.Banks.BankModel;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Person.PersonInfo;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IApiClientMessageRequest {

    @POST("user/messages/get-list-message")
    Call<ListResultRequestModel<MessageModel>> getListMessage(@Query("page") int page);

}
