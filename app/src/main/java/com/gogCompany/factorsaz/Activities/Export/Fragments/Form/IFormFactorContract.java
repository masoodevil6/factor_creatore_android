package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.text.Spanned;
import android.widget.ArrayAdapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormCategory;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormInCategory;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;

public interface IFormFactorContract {

    interface FormFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData(boolean success , boolean unauthenticated);
        void onGetListFormCategories(RecyclerViewItemFormCategory recyclerViewItemFormCategory , GridLayoutManager gridLayoutManager);

        void startLoadingListForms();
        void finishLoadingListForms();
        void onGetListFormsInCategory(RecyclerViewItemFormInCategory recyclerViewItemFormInCategory , LinearLayoutManager linearLayoutManager);

        void onSuccessFinishSelectedForm(long formId);

    }

    interface FormFactorPresenter extends BasePresenter<IFormFactorContract.FormFactorView> {

    }
}
