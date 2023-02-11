package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentActivity;

public class CompleteFactorPresenter extends CompleteFactorModel implements ICompleteFactorContract.CompleteFactorPresenter {

    ICompleteFactorContract.CompleteFactorView _view;

    Context _context;
    Activity _activity;
    public CompleteFactorPresenter(Context context, Activity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }

    @Override
    public void onAttach(ICompleteFactorContract.CompleteFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
