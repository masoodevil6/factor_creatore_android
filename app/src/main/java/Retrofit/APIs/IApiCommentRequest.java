package Retrofit.APIs;

import Retrofit.Models.Comments.ResultLikeOrDislikeComment;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface IApiCommentRequest {

    @FormUrlEncoded
    @POST("user/comments/like-or-dislike-comment")
    Call<ResultLikeOrDislikeComment> likeOrDislikeComment(@Field("commentId") long commentId , @Field("likeOrDislike") int likeOrDislike);

    @FormUrlEncoded
    @POST("user/comments/send")
    Call<String> sendComment(@Field("body") String body);

}
