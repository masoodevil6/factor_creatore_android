package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiSubscribeRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SubscribePanelModel extends BaseModel {

    ISubscribePanelContract.SubscribePanelView _view;

    IApiSubscribeRequest _apiSubscribeRequest;
    OnGetSubscribesActiveClient _onGetSubscribesActiveClient;

    Context _context;
    public SubscribePanelModel(Context context) {
        super(context);
        _context = context;

        _apiSubscribeRequest = NetworkContext.ApiSubscribeRequest(context);
    }


    protected void setOnGetSubscribesActiveClient(OnGetSubscribesActiveClient onGetSubscribesActiveClient) {
        _onGetSubscribesActiveClient = onGetSubscribesActiveClient;

        if (Helpers.isInternetConnection(_context)){
            _apiSubscribeRequest.ListSubscribesActive().enqueue(new Callback<List<SubscribesModel>>() {
                @Override
                public void onResponse(Call<List<SubscribesModel>> call, Response<List<SubscribesModel>> response) {
                    if (response.code() == 200 && _view != null){
                        _onGetSubscribesActiveClient.onGetListSubscribes(response.body() );
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onGetSubscribesActiveClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<SubscribesModel>> call, Throwable t) {
                    if (_view != null){
                        _onGetSubscribesActiveClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetSubscribesActiveClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    public interface OnGetSubscribesActiveClient {
        void onGetListSubscribes(List<SubscribesModel> listSubscribes);
        void onError(String errorMsg , boolean Unauthenticated);
    }
}
