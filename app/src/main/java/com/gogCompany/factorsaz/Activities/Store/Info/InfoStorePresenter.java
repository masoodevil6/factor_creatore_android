package com.gogCompany.factorsaz.Activities.Store.Info;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Room.Models.UserStoreModel;

public class InfoStorePresenter extends InfoStoreModel implements IInfoStoreContract.InfoStorePresenter {

    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    long _storeId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoStorePresenter(Context context, Activity activity, long storeId, View btnSubmitInfoStore) {
        super(context);
        _context = context;
        _activity = activity;
        _storeId = storeId;

        _buttonSubmitData = new ButtonSubmitData(
                btnSubmitInfoStore,
                context.getString(R.string.button_StoreActivity_submitInfoStore),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onClickSubmitDataStore();
                    }
                });
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IInfoStoreContract.InfoStoreView view) {
        _view = view;

        if (_storeId > 0){
            getDataInfoStoreSelected();
        }
    }

    private void getDataInfoStoreSelected() {
        if (_view != null){
            setOnGetInfoStore(_storeId,
                    new OnGetInfoStore() {
                        @Override
                        public void onGetInfoStore(UserStoreModel userStoreModel) {
                            _view.onGetInfoStoreSelected(userStoreModel.getStoreName() , userStoreModel.getStorePhone() , userStoreModel.getStoreAddress());
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _intentBetweenActivity.goBackListStoreFromInfoActivityForResult(_activity , true);
                        }
                    });
        }
    }

    @Override
    public void submitInfoStore(String storeName, String storePhone, String storeAddress) {
        if (_view != null){
            setOnAddOrEditInfoStore(_storeId, storeName, storePhone, storeAddress,
                    new OnAddOrEditInfoStore() {
                        @Override
                        public void onSuccess() {
                            _intentBetweenActivity.goBackListStoreFromInfoActivityForResult(_activity , false);
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                        }
                    });
        }
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
