package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.Person.PersonInfo;

public class PersonPanelPresenter extends PersonPanelModel implements IPersonPanelContract.PersonPanelPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    ButtonSubmitData _buttonSubmitDataClient;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PersonPanelPresenter(Context context , Activity activity , View layoutBtnSubmitClient) {
        super(context);
        _context = context;
        _activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _buttonSubmitDataClient = new ButtonSubmitData(
                layoutBtnSubmitClient,
                context.getString(R.string.button_personPanelFragment_btnSubmitClient),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetInfoClient();
                    }
                });
    }

    @Override
    public void onAttach(IPersonPanelContract.PersonPanelView view) {
        _view = view;

        getInfoClient();
    }

    private void getInfoClient(){
        _view.startLoadingInfoClient();
        setOnGetInfoClient(new OnGetInfoClient() {
            @Override
            public void onGetInfo(PersonInfo personInfo) {
                _view.getInfoClient(personInfo.getClientName() , personInfo.getClientFamily());
                _view.endLoadingInfoClient();
            }

            @Override
            public void onError(String errorMsg, boolean Unauthenticated) {
                _popUpWindowMassage.showMassage(errorMsg);
                if (Unauthenticated){
                    _view.clientIsUnauthenticatedApp();
                }
                _view.endLoadingInfoClient();
            }
        });
    }

    @Override
    public void setInfoClient(String clientName, String clientFamily){
        _buttonSubmitDataClient.showProgress();

        setOnSetInfoClient(clientName, clientFamily, new OnSetInfoClient() {
            @Override
            public void onResult(String result) {
                _buttonSubmitDataClient.showButton();
                _popUpWindowMassage.showMassage(result);
            }

            @Override
            public void onError(String errorMsg, boolean Unauthenticated) {
                _popUpWindowMassage.showMassage(errorMsg);
                _buttonSubmitDataClient.showButton();
                if (Unauthenticated){
                    _view.clientIsUnauthenticatedApp();
                }
            }
        });

    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
