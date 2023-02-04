package com.gogCompany.factorsaz.Activities.Unit.Info;

import android.content.Context;

public class InfoUnitPresenter extends InfoUnitModel implements IInfoUnitContract.InfoUnitPresenter{

    IInfoUnitContract.InfoUnitView _view;

    Context _context;
    int _unitId;
    public InfoUnitPresenter(Context context, int unitId) {
        super(context);
        _context = context;
        _unitId = unitId;
    }

    @Override
    public void onAttach(IInfoUnitContract.InfoUnitView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
