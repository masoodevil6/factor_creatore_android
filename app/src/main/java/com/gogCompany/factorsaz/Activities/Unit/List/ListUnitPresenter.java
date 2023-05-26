package com.gogCompany.factorsaz.Activities.Unit.List;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemUnits;

import java.util.List;

import Public.Variables;
import Room.Models.ProductUnitModel;

public class ListUnitPresenter extends ListUnitModel implements IListUnitContract.ListUnitPresenter {

    DialogConfirmDelete _dialogConfirmDelete;
    IntentBetweenActivity _intentBetweenActivity;
    PopUpWindowMassage _popUpWindowMassage;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ListUnitPresenter(Context context , Activity activity){
        super(context);
        _context = context;
        _activity = activity;

        _dialogConfirmDelete = new DialogConfirmDelete(context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IListUnitContract.ListUnitView view) {
        _view = view;
        getListUnits();
    }

    private void getListUnits() {
        if (_view != null){
            setOnGetProductUnitClient(new OnGetListProductUnitClient() {
                @Override
                public void onGetProductUnit(List<ProductUnitModel> listProductUnit) {

                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

                    RecyclerViewItemUnits recyclerViewItemUnits = new RecyclerViewItemUnits(_context, listProductUnit, new RecyclerViewItemUnits.OnClickItemUnit() {
                        @Override
                        public void onClickEditIcon(long unitId) {
                            goToInfoUnitActivity(unitId);
                        }

                        @Override
                        public void onClickDeleteIcon(long unitId) {
                            _dialogConfirmDelete.show(new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                @Override
                                public void doDelete() {
                                    _dialogConfirmDelete.ShowLoadingDialog();
                                    setOnDeleteUnitItem(unitId);
                                }
                            });
                        }
                    });
                    _view.onGetListUnits(recyclerViewItemUnits , linearLayoutManager);
                }
                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }

    private void setOnDeleteUnitItem(long unitId){
        if (_view != null){
            setOnDeleteProductUnitClient(unitId,
                    new OnDeleteProductUnitClient() {
                        @Override
                        public void onSuccess() {
                            _dialogConfirmDelete.ShowButtonDialog();
                            _dialogConfirmDelete.DismisDialog();
                            getListUnits();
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
    public void goToInfoUnit() {
        if (_view != null){
            goToInfoUnitActivity(0);
        }
    }

    private void goToInfoUnitActivity(long UnitId){
        if (_view != null){
            _intentBetweenActivity.goToInfoUnitActivityForResult(UnitId , _activity);
        }
    }

    @Override
    public void getResultInfoUnitActivity(int requestCode, int resultCode) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_UNIT_ACTIVITY && resultCode == Activity.RESULT_OK){
                getListUnits();
            }
        }
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
