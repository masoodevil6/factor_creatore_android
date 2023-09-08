package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormCategory;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormInCategory;

public interface IFormFactorContract {

    interface FormFactorView extends BaseView {
        void loadingGetData();


        void setBackFinishLoadingData();
        void successFinishLoadingData();
        void unauthenticatedFinishLoadingData();
        void onGetErrorFactor(String msgError);


        void onGetListFormCategories(RecyclerViewItemFormCategory recyclerViewItemFormCategory , GridLayoutManager gridLayoutManager);

        void startLoadingListForms();
        void finishLoadingListForms();
        void onGetListFormsInCategory(RecyclerViewItemFormInCategory recyclerViewItemFormInCategory , LinearLayoutManager linearLayoutManager);

        void onSuccessFinishSelectedForm(long formId);

    }

    interface FormFactorPresenter extends BasePresenter<IFormFactorContract.FormFactorView> {

    }
}
