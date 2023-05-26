package com.gogCompany.factorsaz.Activities.Store.List;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemStores;

import java.util.List;

import Public.Variables;
import Room.Models.UserStoreModel;

public class ListStorePresenter extends ListStoreModel implements IListStoreContract.ListStorePresenter{

    DialogConfirmDelete _dialogConfirmDelete;
    IntentBetweenActivity _intentBetweenActivity;
    PopUpWindowMassage _popUpWindowMassage;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ListStorePresenter(Context context , Activity activity) {
        super(context);
        _context = context;
        _activity = activity;

        _dialogConfirmDelete = new DialogConfirmDelete(context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IListStoreContract.ListStoreView view) {
        _view = view;
        getListStores();
    }

    private void getListStores() {
        if (_view != null){
            setOnGetListStoresClient(new OnGetListStoresClient() {
                @Override
                public void onGetStores(List<UserStoreModel> listStores) {
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
                    RecyclerViewItemStores recyclerViewItemStores = new RecyclerViewItemStores(_context, listStores,
                            new RecyclerViewItemStores.OnClickItemStore() {
                                @Override
                                public void onClickEditIcon(long storeId) {
                                    goToInfoStoreActivity(storeId);
                                }

                                @Override
                                public void onClickDeleteIcon(long storeId) {
                                    _dialogConfirmDelete.show(
                                            new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                                @Override
                                                public void doDelete() {
                                                    _dialogConfirmDelete.ShowLoadingDialog();
                                                    set_onDeleteStoreClient(storeId);
                                                }
                                            });
                                }
                            });
                    _view.onGetListStores(recyclerViewItemStores , linearLayoutManager);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }

    private void set_onDeleteStoreClient(long requestId) {
        if (_view != null){
            setOnDeleteStoreClient(requestId,
                    new OnDeleteStoreClient() {
                        @Override
                        public void onSuccess() {
                            _dialogConfirmDelete.ShowButtonDialog();
                            _dialogConfirmDelete.DismisDialog();
                            getListStores();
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
    public void goToInfoStore() {
        if (_view != null){
            goToInfoStoreActivity(0);
        }
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }

    private void goToInfoStoreActivity(long storeId) {
        if (_view != null){
            _intentBetweenActivity.goToInfoStoreActivityForResult(storeId , _activity);
        }
    }

    @Override
    public void getResultInfoStoreActivity(int requestCode, int resultCode) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_STORE_ACTIVITY && resultCode == Activity.RESULT_OK){
                getListStores();
            }
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
