package com.gogCompany.factorsaz.Activities.Login;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.gogCompany.factorsaz.Activities.Login.Fragments.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Login.Fragments.Register.RegisterLoginFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class LoginPresenter implements ILoginContract.LoginPresenter {

    private final String BACK_STACK_CONFIRM_FRAGMENT="BACK_STACK_CONFIRM_FRAGMENT";

    ILoginContract.LoginView _view;
    FragmentTransaction _transaction;
    PublicCodeFragmentManager _publicCodeFragmentManager;

    Context _context;
    FragmentManager _fragmentManager;
    int _frameLayoutFragmentId;
    public LoginPresenter(Context context , FragmentManager fragmentManager , int frameLayoutFragmentId){
        _context = context;
        _fragmentManager = fragmentManager;
        _frameLayoutFragmentId = frameLayoutFragmentId;
        _transaction = _fragmentManager.beginTransaction();

        _publicCodeFragmentManager = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_loginActivity_formFragment);
    }

    @Override
    public void onAttach(ILoginContract.LoginView view) {
        _view = view;
        preparationRegisterFragment();
    }

    private void preparationRegisterFragment() {
        RegisterLoginFragment registerLoginFragment = new RegisterLoginFragment(new RegisterLoginFragment.OnSendRegisterDataClient() {
            @Override
            public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                preparationConfirmFragment(dataRegister);
            }
        });
        _publicCodeFragmentManager.commitFragment(registerLoginFragment);
    }


    private void preparationConfirmFragment(RegisterEmailOrPhoneClientModel dataRegister) {
        ConfirmLoginFragment confirmLoginFragment = new ConfirmLoginFragment(dataRegister , new ConfirmLoginFragment.OnFinishConfirmLoginClient() {
            @Override
            public void onConfirmFinish() {
                IntentBetweenActivity intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
                intentBetweenActivity.goToHomeActivityWithFinishActivity();
                _publicCodeFragmentManager.deleteAllBackStackFragments();
            }
        });
        _publicCodeFragmentManager.commitFragment(confirmLoginFragment , BACK_STACK_CONFIRM_FRAGMENT);
    }


    @Override
    public void onDetach() {
        _view= null;
    }
}
