package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

public class InfoFactorPresenter extends InfoFactorModel implements IInfoFactorContract.InfoFactorPresenter {

    IInfoFactorContract.InfoFactorView _view;
    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    long _factorId =0;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoFactorPresenter(Context context , Activity activity, long factorId, View btnAddFactor) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;

        _buttonSubmitData = new ButtonSubmitData(
                btnAddFactor,
                context.getString(R.string.button_infoFactorActivity_btnAddFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        //_view.onClickSubmitDataStore();
                    }
                });
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IInfoFactorContract.InfoFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
