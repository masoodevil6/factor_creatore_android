package com.gogCompany.factorsaz.Activities.Form.List;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class ListFormModel extends BaseModel {

    ListFormContract.ListFormView _view;

    Context _context;
    public ListFormModel(Context context) {
        super(context);
        _context = context;
    }
}
