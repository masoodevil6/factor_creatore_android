package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFromSelected;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOfflineFactor;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Room.Models.FactorModel;

public class OfflineFactorPresenter extends OfflineFactorsModel implements IOfflineFactorsContract.OfflineFactorPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;

    String _resNum="";

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public OfflineFactorPresenter(Context context , Activity activity) {
        super(context);
        _context = context;
        _activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _dialogConfirmDelete = new DialogConfirmDelete(context);
    }

    @Override
    public void onAttach(IOfflineFactorsContract.OfflineFactorView view) {
        _view = view;

        _view.hideFormSelected();
        getDataFormsSelected();
        getOfflineFactor("");
    }

    private void getDataFormsSelected() {
        if (_view != null){
            setOnGetFormsSelected(new OnGetFormsSelected() {
                @Override
                public void onGetInfoAboutUs(List<FormModel> listForms) {
                    readyRecyclerViewItemFormSelected(listForms);
                }

                @Override
                public void onError(String errorMsg) {
                    _view.hideFormSelected();
                }
            });
        }
    }

    private void readyRecyclerViewItemFormSelected(List<FormModel> listForms) {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);
            RecyclerViewItemFromSelected recyclerViewItemFromSelected = new RecyclerViewItemFromSelected(_context, listForms, new RecyclerViewItemFromSelected.OnClickItemForm() {
                @Override
                public void onClickNewFactor(long formId) {
                    _intentBetweenActivity.goToAddFactorActivityForResult(0 , formId , _activity);
                }

                @Override
                public void onClickImageForm(String imageSrc) {
                    _intentBetweenActivity.goToUrl(imageSrc);
                }
            });
            _view.onGetListFormsSelected(recyclerViewItemFromSelected , linearLayoutManager);
            _view.showFormSelected();
        }
    }


    @Override
    public void getOfflineFactor(String resNum) {
        if (_view != null){
            _resNum = resNum;

            _view.loadingGetData();
            setOnGetListFactorClient(resNum,
                    new OnGetListFactorClient() {
                        @Override
                        public void onGetFactorAndProduct(List<FactorModel> factor) {
                            readyRecyclerViewItemOfflineFactors(factor);
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _view.finishLoadingData();
                        }
                    });
        }
    }

    private void readyRecyclerViewItemOfflineFactors(List<FactorModel> factor) {
        if (_view != null){
            boolean existFactor = false;
            if (factor.size() > 0){
                existFactor = true;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemOfflineFactor recyclerViewItemOfflineFactor =
                    new RecyclerViewItemOfflineFactor(_context, factor,
                            new RecyclerViewItemOfflineFactor.OnClickItemOfflineFactor() {
                                @Override
                                public void onClickEditIcon(long factorId) {
                                    _intentBetweenActivity.goToAddFactorActivityForResult(factorId  , 0 , _activity);
                                }

                                @Override
                                public void onClickDeleteIcon(long factorId) {
                                    _dialogConfirmDelete.show(
                                            new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                                @Override
                                                public void doDelete() {
                                                    _dialogConfirmDelete.ShowLoadingDialog();
                                                    deleteFactorSelected(factorId);
                                                }
                                            });
                                }

                                @Override
                                public void onClickPrintIcon(long factorId) {
                                    if (checkLoginClient()){
                                        _intentBetweenActivity.goToExportActivityForResult(factorId , _activity);
                                    }
                                    else {
                                    /*_intentBetweenActivity.goToLoginActivityForResult(
                                            _context.getString(R.string.Errors_notNotLoginForCreateFactor) ,
                                            _activity
                                    );*/
                                    /*_intentBetweenActivity.goToHomeActivityInLoginFragment(
                                            _context.getString(R.string.Errors_notNotLoginForCreateFactor)
                                    );*/
                                        _view.getErrorAndGoToLoginFragment(_context.getString(R.string.Errors_notNotLoginForCreateFactor));
                                    }
                                }
                            });
            _view.finishLoadingData();
            _view.onGetListOfflineFactors(recyclerViewItemOfflineFactor , linearLayoutManager , existFactor);
        }
    }

    private void deleteFactorSelected(long factorId) {
        if (_view != null){
            setOnDeleteFactorClient(factorId,
                    new OnDeleteFactorClient() {
                        @Override
                        public void OnSuccess() {
                            _dialogConfirmDelete.ShowButtonDialog();
                            _dialogConfirmDelete.DismisDialog();
                            getOfflineFactor(_resNum);
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _dialogConfirmDelete.ShowButtonDialog();
                        }
                    });
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
