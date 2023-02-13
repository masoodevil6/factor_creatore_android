package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ICompleteFactorContract {

    interface CompleteFactorView extends BaseView {

    }

    interface CompleteFactorPresenter extends BasePresenter<ICompleteFactorContract.CompleteFactorView> {
        void onRequestDownloadFactorCreated();
        void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults);
    }
}
