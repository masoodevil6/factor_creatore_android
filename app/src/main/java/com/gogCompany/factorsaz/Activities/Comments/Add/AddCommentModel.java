package com.gogCompany.factorsaz.Activities.Comments.Add;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientRequest;
import Retrofit.APIs.IApiCommentRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddCommentModel extends BaseModel {

    IAddCommentContract.AddCommentView _view;
    IApiClientRequest _apiClientRequest;
    IApiCommentRequest _apiCommentRequest;

    OnGetFullNameClient _onGetFullNameClient;
    OnSendBodyComment _onSendBodyComment;


    Context _context;
    public AddCommentModel(Context context) {
        super(context);
        _context = context;

        _apiClientRequest = NetworkContext.ApiClientRequest(context);
        _apiCommentRequest = NetworkContext.ApiCommentRequest(context);
    }


    protected void setOnGetFullNameClient(OnGetFullNameClient onGetFullNameClient) {
        _onGetFullNameClient = onGetFullNameClient;

        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.getFullNameClient().enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        _onGetFullNameClient.onGet(response.body());
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onGetFullNameClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onGetFullNameClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });

        }
        else {
            if (_view != null){
                _onGetFullNameClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    public void setOnSendBodyComment(String body , OnSendBodyComment onSendBodyComment) {
        _onSendBodyComment = onSendBodyComment;
        if (Helpers.isInternetConnection(_context)){
            _apiCommentRequest.sendComment(body).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        _onSendBodyComment.OnSuccess(response.body());
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSendBodyComment.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSendBodyComment.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSendBodyComment.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    public interface OnGetFullNameClient {
        void onGet(String fullName);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSendBodyComment {
        void OnSuccess(String msg);
        void onError(String errorMsg , boolean Unauthenticated);
    }
}
