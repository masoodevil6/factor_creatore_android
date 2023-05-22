package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Home.HomeModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OfflineFactorsModel extends BaseModel {

    IOfflineFactorsContract.OfflineFactorView _view;

    IApiPublicRequest _apiPublicRequest;
    IFactorRepository _iFactorRepository;

    OnGetFormsSelected _onGetFormsSelected;
    OnGetListFactorClient _onGetListFactorClient;
    OnDeleteFactorClient _onDeleteFactorClient;

    Context _context;
    public OfflineFactorsModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
        _iFactorRepository = LocalContext.factorRepository(context);
    }


    protected void setOnGetFormsSelected(OnGetFormsSelected onGetFormsSelected) {
        _onGetFormsSelected = onGetFormsSelected;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.FormsSelected().enqueue(new Callback<List<FormModel>>() {
                @Override
                public void onResponse(Call<List<FormModel>> call, Response<List<FormModel>> response) {
                    if (_view != null){
                        _onGetFormsSelected.onGetInfoAboutUs(response.body());
                    }
                }

                @Override
                public void onFailure(Call<List<FormModel>> call, Throwable t) {
                    if (_view != null){
                        _onGetFormsSelected.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetFormsSelected.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }



    protected void setOnGetListFactorClient(String resNum , OnGetListFactorClient onGetListFactorClient){
        if (_view != null){
            _onGetListFactorClient = onGetListFactorClient;

            if (resNum.equals("")){
                try {
                    _onGetListFactorClient.onGetFactorAndProduct(_iFactorRepository.GetAllResult());
                }
                catch (Exception e){
                    _onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
            else {
                try {
                    _onGetListFactorClient.onGetFactorAndProduct(_iFactorRepository.SearchFactorByResNum(resNum));
                }
                catch (Exception e){
                    _onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
        }
    }

    protected void setOnDeleteFactorClient(long factorId, OnDeleteFactorClient onDeleteFactorClient){
        if (_view != null){
            _onDeleteFactorClient = onDeleteFactorClient;
            try {
                _iFactorRepository.DeleteResult(factorId);
                _onDeleteFactorClient.OnSuccess();
            }
            catch (Exception e){
                _onDeleteFactorClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }


    public interface OnGetFormsSelected {
        void onGetInfoAboutUs(List<FormModel> listForms);
        void onError(String errorMsg);
    }

    public interface OnGetListFactorClient {
        void onGetFactorAndProduct(List<FactorModel> factor);
        void onError(String errorMsg);
    }

    public interface OnDeleteFactorClient {
        void OnSuccess();
        void onError(String errorMsg);
    }



}
