package Retrofit.APIs;

import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Comments.ResultLikeOrDislikeComment;
import Retrofit.Models.ListResultRequestModel;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IApiCommentRequest {

    @POST("user/comments/list")
    Call<ListResultRequestModel<CommentModel>> listComments(@Query("page") int page);

    @FormUrlEncoded
    @POST("user/comments/delete")
    Call<String> deleteComment(@Field("commentId") long commentId);

    @FormUrlEncoded
    @POST("user/comments/like-or-dislike-comment")
    Call<ResultLikeOrDislikeComment> likeOrDislikeComment(@Field("commentId") long commentId , @Field("likeOrDislike") int likeOrDislike);

    @FormUrlEncoded
    @POST("user/comments/send")
    Call<String> sendComment(@Field("body") String body);

}
