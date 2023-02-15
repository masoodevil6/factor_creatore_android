package com.gogCompany.factorsaz.Activities.Unit.Info;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

import java.util.List;

import Room.Models.ProductUnitModel;

public interface IInfoUnitContract {

    interface InfoUnitView extends BaseView {
        void onGetInfoUnitSelected(String unitTitle);
        void onClickSubmitDataUnit();
    }

    interface InfoUnitPresenter extends BasePresenter<IInfoUnitContract.InfoUnitView> {
        void submitInfoUnit(String unitTitle);
        void goToHome();
    }

}
