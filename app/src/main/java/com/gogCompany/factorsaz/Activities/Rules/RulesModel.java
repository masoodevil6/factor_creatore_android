package com.gogCompany.factorsaz.Activities.Rules;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Rules.RuleModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RulesModel extends BaseModel {

    IRulesContract.RulesView _view;

    IApiPublicRequest _apiPublicRequest;

    Context _context;
    public RulesModel(Context context) {
        super(context);
        this._context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }



    public void setOnGetMoreSubscribeLoading(OnGetListRules publicCallBackResponse) {
        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.ListRules().enqueue(new Callback<List<RuleModel>>() {
                @Override
                public void onResponse(Call<List<RuleModel>> call, Response<List<RuleModel>> response) {
                    if (_view != null){
                        if (response.body() != null){
                            publicCallBackResponse.onGetListRules(response.body());
                        }
                        else {
                            publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<RuleModel>> call, Throwable t) {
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



    public interface OnGetListRules{
        void onGetListRules(List<RuleModel> listRules);
        void onGetError(String msgError);
    }
}
