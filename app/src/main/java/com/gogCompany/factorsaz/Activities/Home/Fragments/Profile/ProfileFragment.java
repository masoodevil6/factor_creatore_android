package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Home.IHomeContract;
import com.gogCompany.factorsaz.R;

import Public.Helpers;


public class ProfileFragment extends Fragment implements IProfileContract.ProfileView{

    IProfileContract.ProfilePresenter _profilePresenter;
    View _view;


    String _textErrorMsg="";
    OnGetFunc _onGetFunc;
    public ProfileFragment(String textErrorMsg , OnGetFunc onGetFunc) {
        _textErrorMsg = textErrorMsg;
        _onGetFunc = onGetFunc;
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_profile, container, false);
        return  _view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }




    private void castViews() {

    }

    private void preparationMVP() {
        _profilePresenter = new ProfilePresenter(getContext() , getActivity() , getParentFragmentManager() , _textErrorMsg);
        _profilePresenter.onAttach(this);

    }

    private void actionPage() {

    }






    public void checkAttachFragment(){
        _textErrorMsg = "";
        if (_view != null){
            _profilePresenter.checkAttachFragment(_textErrorMsg);
        }
    }

    public void resetLoginFragment(String textErrorMsg){
        _textErrorMsg = textErrorMsg;
        if (_view != null){
            _profilePresenter.resetLoginFragment(textErrorMsg);
        }
    }




    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }




    @Override
    public void goToCommentPanelActivity() {
        _onGetFunc.goToCommentPanel();
    }

    @Override
    public void goToMessagePanelActivity() {
        _onGetFunc.goToMessagePanel();
    }

    @Override
    public void goToPersonPanelActivity() {
        _onGetFunc.goToPersonPanel();
    }

    @Override
    public void goToPurchasePanelActivity() {
        _onGetFunc.goToPurchasePanel();
    }

    @Override
    public void goToSubscribePanelActivity() {
        _onGetFunc.goToSubscribePanel();
    }

    @Override
    public void goToTicketPanelActivity() {
        _onGetFunc.goToTicketPanel();
    }

    @Override
    public void goToImageFragment() {
        _onGetFunc.goToImageFragment();
    }

    @Override
    public void goToFactorsFragment() {
        _onGetFunc.goToFactorsFragment();
    }

    @Override
    public void goToUnitFragment() {
        _onGetFunc.goToUnitFragment();
    }

    @Override
    public void goToStoresFragment() {
        _onGetFunc.goToStoresFragment();
    }

    @Override
    public void logoutFromPanel() {
        _onGetFunc.logoutFromPanel();
    }

    @Override
    public void goToListSubscribe() {
        _onGetFunc.goToListSubscribe();
    }

    @Override
    public void goToAboutUs() {
        _onGetFunc.goToAboutUs();
    }

    @Override
    public void goToRules() {
        _onGetFunc.goToRules();
    }

    @Override
    public void goToSite() {
        _onGetFunc.goToSite();
    }

    @Override
    public void loginSuccessClient() {
        _onGetFunc.loginSuccessClient();
    }




    @Override
    public void onDestroyView() {
        _profilePresenter.onDetach();
        super.onDestroyView();
    }

    public void resetClientPanelsToMainPanel(){
        if (_profilePresenter != null){
            _profilePresenter.resetClientPanelsToMainPanel();
        }
    }


    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data){
        _profilePresenter.getOnActivityResultSmsReceiver(requestCode, resultCode ,data);
    }

    ///// ================================

    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();

        void loginSuccessClient();


        void goToCommentPanel();
        void goToMessagePanel();
        void goToPersonPanel();
        void goToPurchasePanel();
        void goToSubscribePanel();
        void goToTicketPanel();



        void goToImageFragment();
        void goToFactorsFragment();
        void goToStoresFragment();
        void goToUnitFragment();
        void logoutFromPanel();

        void goToListSubscribe();
        void goToAboutUs();
        void goToRules();
        void goToSite();
    }

}