package com.gogCompany.factorsaz.Activities.AboutUs;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSocial;

import java.util.List;

import Retrofit.Models.AboutUs.SocialModel;

public class AboutUsPresenter extends AboutUsModel implements IAboutUsContract.AboutUsPresenter {

    IntentBetweenActivity _intentBetweenActivity;
    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout loadingDataLayout;

    Context _context;
    Activity _activity;
    View _checkNet;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public AboutUsPresenter(Context context , Activity activity , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _checkNet = checkNet;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        loadingDataLayout=new LoadingDataLayout(context , _checkNet);

    }


    @Override
    public void onAttach(IAboutUsContract.AboutUsView view) {
        _view = view;

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataAboutUs();
            }
        });
    }

    private void getDataAboutUs() {
        if (_view != null){
            _view.startLoadingAboutUs();
            setOnGetAboutUs(new OnGetAboutUs() {
                @Override
                public void onGetInfoAboutUs(Retrofit.Models.AboutUs.AboutUsModel aboutUsModel) {
                    readyDataAboutUs(aboutUsModel);
                    readyRecyclerItemsSocials(aboutUsModel.getSocials());
                    loadingDataLayout.finishLoadingData();
                    _view.finishLoadingAboutUs();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    loadingDataLayout.showErrorLayout();
                    _view.finishLoadingAboutUs();
                }
            });
        }
    }

    private void readyRecyclerItemsSocials(List<SocialModel> socials) {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);
            RecyclerViewItemSocial recyclerViewItemSocial = new RecyclerViewItemSocial(_context, socials, new RecyclerViewItemSocial.OnClickItemSocial() {
                @Override
                public void onClickSocial(String url) {
                    _intentBetweenActivity.goToUrl(url);
                }
            });
            _view.onGetListSocials(recyclerViewItemSocial , linearLayoutManager);
        }
    }

    private void readyDataAboutUs(Retrofit.Models.AboutUs.AboutUsModel aboutUsModel) {
        if (_view != null){
            _view.getDataAboutUs(
                    aboutUsModel.getSiteName().getAppNameFa() ,
                    aboutUsModel.getAboutUs() ,
                    aboutUsModel.getInfoSite().getAddress() ,
                    aboutUsModel.getInfoSite().getPhone() ,
                    aboutUsModel.getInfoSite().getEmail() ,
                    BuildConfig.VERSION_NAME);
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
