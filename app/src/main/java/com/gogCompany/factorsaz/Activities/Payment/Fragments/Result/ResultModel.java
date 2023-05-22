package com.gogCompany.factorsaz.Activities.Payment.Fragments.Result;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ResultModel extends BaseModel {

    IApiOrderRequest _apiOrderRequest;

    IResultContract.ResultContractView _view;

    Context _context;
    public ResultModel(Context context) {
        super(context);

        this._context = context;
        _apiOrderRequest = NetworkContext.ApiOrderRequest(context);
    }


    protected void setOnGetResultPayment(String resNum , OnGetResultPayment onGetResultPayment){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.resultPayment(resNum).enqueue(new Callback<ResultSubmitFinishPaymentModel>() {
                @Override
                public void onResponse(Call<ResultSubmitFinishPaymentModel> call, Response<ResultSubmitFinishPaymentModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetResultPayment.onGetResult(response.body());
                        }
                        else{
                            onGetResultPayment.onGetError(_context.getString(R.string.text_paymentActivity_errorNotExistPayment));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultSubmitFinishPaymentModel> call, Throwable t) {
                    if (_view != null){
                        onGetResultPayment.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetResultPayment.onGetError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }




    public interface OnGetResultPayment{
        void onGetResult(ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel);
        void onNotFindPayment(String msg);
        void onGetError(String msg);
    }

}
