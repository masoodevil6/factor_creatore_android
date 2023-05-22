package com.gogCompany.factorsaz.Activities.Comments.List;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiCommentRequest;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Comments.ResultLikeOrDislikeComment;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListCommentModel extends BaseModel {

    IListCommentContract.ListCommentView _view;
    IApiPublicRequest _apiPublicRequest;
    IPublicCallBackResponse _publicCallBackResponse;
    IApiCommentRequest _apiCommentRequest;

    OnSetLikeOrDislikeComment _onSetLikeOrDislikeComment;

    Context _context;
    public ListCommentModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
        _apiCommentRequest = NetworkContext.ApiCommentRequest(context);
    }

    protected void setOnGetComments(int page , IPublicCallBackResponse publicCallBackResponse) {
        _publicCallBackResponse = publicCallBackResponse;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.Comments(page).enqueue(new Callback<ListResultRequestModel<CommentModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<CommentModel>> call, Response<ListResultRequestModel<CommentModel>> response) {
                    if (_view != null){
                        if (response.body() != null){
                            ListResultRequestModel<CommentModel> data = response.body();
                            _publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                        }
                        else {
                            _publicCallBackResponse.onGetData(new ArrayList<>(), false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<CommentModel>> call, Throwable t) {
                    if (_view != null){
                        _publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    public void setOnSetLikeOrDislikeComment(long CommentId , int likeOrDislike , OnSetLikeOrDislikeComment onSetLikeOrDislikeComment) {
        _onSetLikeOrDislikeComment = onSetLikeOrDislikeComment;

        if (Helpers.isInternetConnection(_context)){
            _apiCommentRequest.likeOrDislikeComment(CommentId , likeOrDislike).enqueue(new Callback<ResultLikeOrDislikeComment>() {
                @Override
                public void onResponse(Call<ResultLikeOrDislikeComment> call, Response<ResultLikeOrDislikeComment> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            _onSetLikeOrDislikeComment.onResult(response.body());
                        }
                        else if (response.code() == 401){
                            _onSetLikeOrDislikeComment.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultLikeOrDislikeComment> call, Throwable t) {
                    if (_view != null){
                        _onSetLikeOrDislikeComment.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetLikeOrDislikeComment.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    public interface OnSetLikeOrDislikeComment {
        void onResult(ResultLikeOrDislikeComment result);
        void onError(String errorMsg , boolean Unauthenticated);
    }

}
