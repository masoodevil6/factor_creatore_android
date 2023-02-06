package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOfflineFactor;

import java.util.List;

import Room.Models.FactorModel;

public class OfflineFactorPresenter extends OfflineFactorsModel implements IOfflineFactorsContract.OfflineFactorPresenter {

    IOfflineFactorsContract.OfflineFactorView _view;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public OfflineFactorPresenter(Context context , Activity activity) {
        super(context);
        _context = context;
        _activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IOfflineFactorsContract.OfflineFactorView view) {
        _view = view;

        getOfflineFactor("");
    }

    private void getOfflineFactor(String resNum) {
        setOnGetListFactorClient(resNum,
                new OnGetListFactorClient() {
                    @Override
                    public void onGetFactorAndProduct(List<FactorModel> factor) {
                        readyRecyclerViewItemOfflineFactors(factor);
                    }

                    @Override
                    public void onError(String errorMsg) {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                });
    }

    private void readyRecyclerViewItemOfflineFactors(List<FactorModel> factor) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
        RecyclerViewItemOfflineFactor recyclerViewItemOfflineFactor =
                new RecyclerViewItemOfflineFactor(_context, factor,
                        new RecyclerViewItemOfflineFactor.OnClickItemOfflineFactor() {
                            @Override
                            public void onClickEditIcon(long factorId) {

                            }

                            @Override
                            public void onClickDeleteIcon(long factorId) {

                            }
                        });
        _view.onGetListOfflineFactors(recyclerViewItemOfflineFactor , linearLayoutManager);
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
