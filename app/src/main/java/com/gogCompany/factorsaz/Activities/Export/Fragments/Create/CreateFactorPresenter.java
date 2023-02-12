package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.app.Activity;
import android.content.Context;

import com.gogCompany.factorsaz.R;

public class CreateFactorPresenter extends CreateFactorModel implements ICreateFactorContract.CreateFactorPresenter {

    ICreateFactorContract.CreateFactorView _view;

    Context _context;
    Activity _activity;

    long _factorId;
    long _formId;
    String _pageSize;
    public CreateFactorPresenter(Context context, Activity activity , long factorId , long formId ,  String pageSize) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;
        _formId = formId;
        _pageSize = pageSize;
    }

    @Override
    public void onAttach(ICreateFactorContract.CreateFactorView view) {
        _view = view;

    }



    private void setProgressValue(int percent , String msg){
        _view.onGetValueProgress(percent ,
                percent+_context.getString(R.string.text_exportActivity_passPercentProgress) ,
                msg
        );
    }




    @Override
    public void onDetach() {
        _view = null;
    }
}
