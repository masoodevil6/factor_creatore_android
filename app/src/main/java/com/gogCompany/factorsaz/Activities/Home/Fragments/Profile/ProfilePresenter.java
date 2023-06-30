package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client.ClientFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginFragment;


import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;


public class ProfilePresenter extends ProfileModel implements IProfileContract.ProfilePresenter {

    PublicCodeFragmentManager _publicCodeFragmentManager;

    RegisterLoginFragment _registerLoginFragment;
    ConfirmLoginFragment _confirmLoginFragment;
    ClientFragment _clientFragment;

    /// [ 0 => login  , 1 => profile]
    int _statusFragmentGroup = 0;

    Context _context;
    Activity _activity;
    String _textErrorMsg;

    public ProfilePresenter(Context context, Activity activity, FragmentManager fragmentManager , String textErrorMsg) {
        super(context);
        _context = context;
        _activity = activity;
        _textErrorMsg = textErrorMsg;

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_profileFragment_formFragment);
    }


    @Override
    public void onAttach(IProfileContract.ProfileView view) {
        _view = view;

        startAttachFragment();
    }


    public void startAttachFragment() {
        if (_view != null){
            if (checkLoginClient()){
                startFragmentProfile();
            }
            else {
                startFragmentLogin();
            }
        }
    }


    @Override
    public void checkAttachFragment(String  textErrorMsg) {
        if (_view != null){
            setTextError(textErrorMsg);
            if (checkLoginClient() && _statusFragmentGroup != 1){
                startFragmentProfile();
            }
            else if (!checkLoginClient() && _statusFragmentGroup != 0){
                startFragmentLogin();
            }
        }
    }

    @Override
    public void resetLoginFragment(String textErrorMsg){
        if (_view != null){
            setTextError(textErrorMsg);
        }
    }




    /////==================================================
    //// Login Fragments
    /////==================================================
    private void setTextError(String textErrorMsg){
        if (_view != null && _registerLoginFragment!=null){
            _registerLoginFragment.setTextErrorMessage(textErrorMsg);
        }
    }

    private void startFragmentLogin(){
        if (_view != null){
            _publicCodeFragmentManager.deleteAllBackStackFragments();
            preparationRegisterFragment();
            _statusFragmentGroup = 0;
        }
    }

    private void preparationRegisterFragment() {
        if (_view != null){
            _registerLoginFragment = RegisterLoginFragment.newInstance(_textErrorMsg ,
                    new RegisterLoginFragment.OnSendRegisterDataClient() {
                        @Override
                        public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                            preparationConfirmFragment(dataRegister);
                        }
                    });
            //_publicCodeFragmentManager.commitFragment(_registerLoginFragment , Variables.BACK_STACK_REGISTER_FRAGMENT);
            _publicCodeFragmentManager.commitFragment(_registerLoginFragment );
        }
    }

    private void preparationConfirmFragment(RegisterEmailOrPhoneClientModel dataRegister) {
        if (_view != null){

            _confirmLoginFragment = ConfirmLoginFragment.newInstance(dataRegister);
            _confirmLoginFragment.setOnFinishConfirmLoginClient(new ConfirmLoginFragment.OnFinishConfirmLoginClient() {
                @Override
                public void onConfirmFinish() {
                    _publicCodeFragmentManager.deleteAllBackStackFragments();
                    startFragmentProfile();
                    _view.loginSuccessClient();
                    _confirmLoginFragment = null;
                    //_publicCodeFragmentManager.deleteAllFragments();
                }
            });
            _publicCodeFragmentManager.commitFragment(_confirmLoginFragment , Variables.BACK_STACK_CONFIRM_FRAGMENT);
        }
    }

    @Override
    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if (_confirmLoginFragment != null){
                _confirmLoginFragment.getOnActivityResultSmsReceiver(requestCode, resultCode, data);
            }
        }
    }




    /////==================================================
    //// profile Fragments
    /////==================================================

    private void startFragmentProfile(){
        if (_view != null){
            _publicCodeFragmentManager.deleteAllBackStackFragments();
            preparationProfileFragment();
            _statusFragmentGroup = 1;
        }
    }

    private void preparationProfileFragment() {
        if (_view != null){
            _clientFragment = ClientFragment.newInstance();
            _clientFragment.setOnGetFunc(new ClientFragment.OnGetFunc() {
                @Override
                public void goToPanelFragment(String panelName) {
                    gotoFragmentPanelSelected(panelName);
                }

                @Override
                public void goToImageFragment() {
                    _view.goToImageFragment();
                }
                @Override
                public void goToFactorsFragment() {
                    _view.goToFactorsFragment();
                }

                @Override
                public void goToUnitFragment() {_view.goToUnitFragment();}
                @Override
                public void goToStoresFragment() {
                    _view.goToStoresFragment();
                }

                @Override
                public void logoutFromPanel() {
                    _view.logoutFromPanel();
                }

                @Override
                public void goToListSubscribe() {
                    _view.goToListSubscribe();
                }

                @Override
                public void goToAboutUs() {
                    _view.goToAboutUs();
                }

                @Override
                public void goToRules() {
                    _view.goToRules();
                }

                @Override
                public void goToSite() {
                    _view.goToSite();
                }
            });


            _publicCodeFragmentManager.commitFragment(_clientFragment);
        }
    }

    @Override
    public void resetClientPanelsToMainPanel(){
        if (_view != null){
            if (_statusFragmentGroup == 1){
                _publicCodeFragmentManager.deleteAllBackStackFragments();
            }
        }
    }




    /////==================================================
    //// panels Fragments
    /////==================================================


    @Override
    public void gotoFragmentPanelSelected(String panelName ){
        if (_view != null){
            switch (panelName){
                case Variables.profilePersonPanel:
                    _view.goToPersonPanelActivity();
                    break;
                case Variables.profileSubscribePanel:
                    _view.goToSubscribePanelActivity();
                    break;
                case Variables.profileTicketPanel:
                    _view.goToTicketPanelActivity();
                    break;
                case Variables.profileCommandPanel:
                    _view.goToCommentPanelActivity();
                    break;
                case Variables.profileMessagePanel:
                    _view.goToMessagePanelActivity();
                    break;
                case Variables.profileOrderPanel:
                    _view.goToPurchasePanelActivity();
                    break;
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
