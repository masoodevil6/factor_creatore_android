package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.app.Activity;
import android.content.Context;

public class PageFormPresenter extends PageFormModel implements IPageFormContract.IPageFormPresenter{

    Context _context;
    Activity _activity;
    public PageFormPresenter(Context context , Activity activity) {
        super(context);
        this._context = context;
        this._activity = activity;
    }

    @Override
    public void onAttach(IPageFormContract.IPageFormView view) {
        this._view = view;
    }

    @Override
    public void onDetach() {
        this._view = null;
    }
}
