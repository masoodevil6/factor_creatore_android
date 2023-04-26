package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribe;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiCommentRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CommentPanelModel extends BaseModel {

    ICommentPanelContract.CommentPanelView _view;
    IApiCommentRequest _apiCommentRequest;



    Context _context;
    public CommentPanelModel(Context context) {
        super(context);
        _context = context;

        _apiCommentRequest = NetworkContext.ApiCommentRequest(context);
    }


    protected void setOnGetCommentsClient(int page , IPublicCallBackResponse publicCallBackResponse) {
        if (Helpers.isInternetConnection(_context)){
            _apiCommentRequest.listComments(page).enqueue(new Callback<ListResultRequestModel<CommentModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<CommentModel>> call, Response<ListResultRequestModel<CommentModel>> response) {

                    if (response.code() == 200 && _view != null){
                        if (response.body() != null){
                            ListResultRequestModel<CommentModel> data = response.body();
                            publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                        }
                        else {
                            publicCallBackResponse.onGetData(new ArrayList<>(), false);
                        }
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            publicCallBackResponse.onErrorUnauthenticated(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<CommentModel>> call, Throwable t) {
                    if (_view != null){
                        publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    protected  void setOnDeleteCommentSelected(long commentId , OnDeleteCommentSelected onDeleteCommentSelected){
        if (Helpers.isInternetConnection(_context)){
            _apiCommentRequest.deleteComment(commentId).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        onDeleteCommentSelected.onSuccess(response.body());
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            onDeleteCommentSelected.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        onDeleteCommentSelected.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onDeleteCommentSelected.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    public interface OnDeleteCommentSelected {
        void onSuccess(String msg);
        void onError(String errorMsg , boolean Unauthenticated);
    }

}
