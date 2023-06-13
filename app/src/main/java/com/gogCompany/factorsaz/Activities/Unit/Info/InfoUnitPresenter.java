package com.gogCompany.factorsaz.Activities.Unit.Info;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;


import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Room.Models.ProductUnitModel;

public class InfoUnitPresenter extends InfoUnitModel implements IInfoUnitContract.InfoUnitPresenter{


    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    long _unitId;

    public InfoUnitPresenter(Context context, Activity activity, long unitId, View _layoutBtnSubmit) {
        super(context);
        _context = context;
        _activity = activity;
        _unitId = unitId;

        _buttonSubmitData = new ButtonSubmitData(
                _layoutBtnSubmit,
                context.getString(R.string.button_unitActivity_submitInfoUnit),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onClickSubmitDataUnit();
                    }
                });
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IInfoUnitContract.InfoUnitView view) {
        _view = view;

        if (_unitId > 0){
            getDataInfoUnitSelected();
        }
    }

    private void getDataInfoUnitSelected(){
        if (_view != null){
            setOnGetInfoProductUnit(_unitId,
                    new OnGetInfoProductUnit() {
                        @Override
                        public void onGetInfoProductUnit(ProductUnitModel productUnitModel) {
                            _view.onGetInfoUnitSelected(productUnitModel.getProductUnitTitle());
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _intentBetweenActivity.goBackListUnitsFromInfoActivityForResultWithError(_activity);
                        }
                    });
        }
    }


    @Override
    public void submitInfoUnit(String unitTitle) {
        if (_view != null){
            setOnAddOrEditInfoProductUnit(_unitId, unitTitle,
                    new OnAddOrEditInfoProductUnit() {
                        @Override
                        public void onSuccess(long unitId) {
                            _intentBetweenActivity.goBackListUnitsFromInfoActivityForResultWithSuccess(_activity , unitId);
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
