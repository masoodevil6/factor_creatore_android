package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.widget.ArrayAdapter;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Form.FormFactorModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;

import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormPageModel;

public class PageFormPresenter extends PageFormModel implements IPageFormContract.IPageFormPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;



    InfoFormModel _infoFormSelected = new InfoFormModel();
    FormModel _formSelected = new FormModel();
    String imageFormSrc=null;




    Context _context;
    Activity _activity;
    long _factorId;
    long _formId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PageFormPresenter(Context context , Activity activity , long factorId , long formId) {
        super(context);
        this._context = context;
        this._activity = activity;
        this._factorId = factorId;
        this._formId = formId;

        _intentBetweenActivity = new IntentBetweenActivity(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IPageFormContract.IPageFormView view) {
        this._view = view;

        getDataItemFormSelected();
    }




    private void getDataItemFormSelected() {
        if (_view != null){
            _view.startLoadingInfoForm();
            setOnGetFormCategoryData(_formId, new OnGetFormCategoryData() {
                @Override
                public void onGetData(InfoFormModel infoFormSelected, FormModel formSelected) {
                    _infoFormSelected = infoFormSelected;
                    _formSelected = formSelected;

                    readyInfoFormFactorSelected();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.existErrorForForm(false);
                }
            });
        }
    }



    private void readyInfoFormFactorSelected() {
        if (_view != null){
            if (_formSelected != null && _formSelected.getId() > 0){
                if (_formSelected.getImages() != null){
                    imageFormSrc =  _formSelected.getImages().getCurrentImageSource();
                }

                /*Spanned formDescription = null;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    formDescription = Html.fromHtml(_infoFormSelected.getDescription(), Html.FROM_HTML_MODE_LEGACY);
                } else {
                    formDescription = Html.fromHtml(_infoFormSelected.getDescription());
                }*/

                _view.onGetDataFormSelected(_formSelected.getName() , _formSelected.getActiveText() , imageFormSrc , _infoFormSelected.getDescription());
                readyRecyclerItemPageForm();
                readyArrayAdapterPagesInForm();

                _view.finishLoadingInfoForm();
            }
            else {
                _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedForm));
                _view.existErrorForForm(true);
            }
        }
    }

    private void readyRecyclerItemPageForm() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemPageForm recyclerViewItemPageForm = new RecyclerViewItemPageForm(_context , _infoFormSelected.getPage());
            _view.onGetListPagesInForm(recyclerViewItemPageForm , linearLayoutManager);
        }
    }

    private void readyArrayAdapterPagesInForm() {
        if (_view != null){
            List<String> listTitlePage = new ArrayList<>();
            for (InfoFormPageModel itemPage: _infoFormSelected.getPage()) {
                listTitlePage.add(itemPage.getTitleItemPage());
            }

            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(_context , android.R.layout.simple_spinner_item , listTitlePage);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            _view.onGetArrayAdapterPagesInForm(arrayAdapter);
        }
    }




    @Override
    public void onCheckFinishSelectForm(String pageTitle) {
        if (_view != null){
            _view.startLoadingInfoForm();
            long formId = _formSelected.getId();
            if (_formSelected != null && _formSelected.getId() > 0){
                setOnFinishSelectFormCategoryData(_factorId, formId , new OnFinishSelectFormCategoryData() {
                    @Override
                    public void onGetData(String route , String slug, FormModel formSelected) {
                        if (route.equals("")){
                            String pageSelectedTitle = "";
                            for (InfoFormPageModel itemPage: _infoFormSelected.getPage()) {
                                if (itemPage.getTitleItemPage().equals(pageTitle)){
                                    pageSelectedTitle = itemPage.getSize().getName();
                                    break;
                                }
                            }

                            _view.finishLoadingInfoForm();
                            _view.onSuccessFinish(formSelected.getId()  , pageSelectedTitle);
                        }
                        else {
                            //// goto form info category
                            _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedActiveForm));
                            _view.existErrorForForm(true);
                            _view.onFailedFinishSelectedForm( slug );
                        }
                    }

                    @Override
                    public void onError(String errorMsg, boolean  Unauthenticated) {
                        _popUpWindowMassage.showMassage(errorMsg);
                        _view.existErrorForForm(Unauthenticated);
                    }
                });
            }
            else {
                _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedForm));
                _view.existErrorForForm(true);
            }
        }
    }

    @Override
    public void onClickBtnZoomImageForm() {
        if (_view != null){
            if (imageFormSrc!=null){
                _intentBetweenActivity.goToUrl(imageFormSrc);
            }
        }
    }



    @Override
    public void onDetach() {
        this._view = null;
    }
}
