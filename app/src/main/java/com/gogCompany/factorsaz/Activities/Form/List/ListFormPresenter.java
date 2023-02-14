package com.gogCompany.factorsaz.Activities.Form.List;

import android.app.Activity;
import android.content.Context;

public class ListFormPresenter extends ListFormModel implements ListFormContract.ListFormPresenter {

    Context _context;
    Activity _activity;
    public ListFormPresenter(Context context, Activity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }

    @Override
    public void onAttach(ListFormContract.ListFormView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
