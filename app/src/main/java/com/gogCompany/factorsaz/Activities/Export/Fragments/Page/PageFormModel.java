package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class PageFormModel extends BaseModel {

    IPageFormContract.IPageFormView _view;

    Context _context;
    public PageFormModel(Context context) {
        super(context);
        this._context = context;
    }
}
