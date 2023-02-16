package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginFragment;


import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;


public class ProfilePresenter extends ProfileModel implements IProfileContract.ProfilePresenter {

    PublicCodeFragmentManager _publicCodeFragmentManager;
    /*boolean _changeStatusLogin = false;
    boolean _changeStatusProfile = false;*/

    RegisterLoginFragment _registerLoginFragment;

    /// [ 0 => login  , 1 => profile]
    int _statusFragmentGroup = 0;

    Context _context;
    Activity _activity;
    String _textErrorMsg;
    public ProfilePresenter(Context context, Activity activity, FragmentManager fragmentManager , String textErrorMsg) {
        super(context);
        _context = context;
        _activity = activity;
        setTextError(textErrorMsg);

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_profileFragment_formFragment);
    }


    @Override
    public void onAttach(IProfileContract.ProfileView view) {
        _view = view;

        startAttachFragment();
    }


    public void startAttachFragment() {
        if (checkLoginClient()){
            startFragmentProfile();
        }
        else {
            startFragmentLogin();
        }
    }


    @Override
    public void checkAttachFragment(String  textErrorMsg) {
        setTextError(textErrorMsg);
        if (checkLoginClient() && _statusFragmentGroup != 1){
            startFragmentProfile();
        }
        else if (!checkLoginClient() && _statusFragmentGroup != 0){
            startFragmentLogin();
        }
    }

    @Override
    public void resetLoginFragment(String textErrorMsg){
        setTextError(textErrorMsg);
        if (_registerLoginFragment != null){
            _registerLoginFragment.setTextErrorMsg(textErrorMsg);
        }
    }




    /////==================================================
    //// Login Fragments
    /////==================================================
    private void setTextError(String textErrorMsg){
        _textErrorMsg = textErrorMsg;
    }

    private void startFragmentLogin(){
        _publicCodeFragmentManager.deleteAllBackStackFragments();
        preparationRegisterFragment();
        _statusFragmentGroup = 0;
    }

    private void preparationRegisterFragment() {
        _registerLoginFragment = new RegisterLoginFragment(_textErrorMsg ,
                new RegisterLoginFragment.OnSendRegisterDataClient() {
                    @Override
                    public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                        preparationConfirmFragment(dataRegister);
                    }
                });
        _publicCodeFragmentManager.commitFragment(_registerLoginFragment , Variables.BACK_STACK_REGISTER_FRAGMENT);

    }

    private void preparationConfirmFragment(RegisterEmailOrPhoneClientModel dataRegister) {
        ConfirmLoginFragment confirmLoginFragment = new ConfirmLoginFragment(dataRegister , new ConfirmLoginFragment.OnFinishConfirmLoginClient() {
            @Override
            public void onConfirmFinish() {
                _publicCodeFragmentManager.deleteAllBackStackFragments();
                startFragmentProfile();
                _view.loginSuccessClient();
                //_publicCodeFragmentManager.deleteAllFragments();
            }
        });
        _publicCodeFragmentManager.commitFragment(confirmLoginFragment , Variables.BACK_STACK_CONFIRM_FRAGMENT);
    }






    /////==================================================
    //// profile Fragments
    /////==================================================
    private void startFragmentProfile(){
        _publicCodeFragmentManager.deleteAllBackStackFragments();
        preparationProfileFragment();
        _statusFragmentGroup = 1;
    }

    private void preparationProfileFragment() {


    }


    @Override
    public void onDetach() {
        _view = null;
    }


}
