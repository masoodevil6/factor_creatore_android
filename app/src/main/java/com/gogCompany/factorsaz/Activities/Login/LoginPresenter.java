package com.gogCompany.factorsaz.Activities.Login;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.gogCompany.factorsaz.Activities.Login.Fragments.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Login.Fragments.Register.RegisterLoginFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class LoginPresenter implements ILoginContract.LoginPresenter {

    ILoginContract.LoginView _view;
    PublicCodeFragmentManager _publicCodeFragmentManager;

    Context _context;
    Activity _activity;
    String _textErrorMsg;
    public LoginPresenter(Context context , Activity activity, FragmentManager fragmentManager , String textErrorMsg){
        _context = context;
        _activity = activity;
        _textErrorMsg = textErrorMsg;

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_loginActivity_formFragment);
    }

    @Override
    public void onAttach(ILoginContract.LoginView view) {
        _view = view;
        preparationRegisterFragment();
    }

    private void preparationRegisterFragment() {
        RegisterLoginFragment registerLoginFragment = new RegisterLoginFragment(_textErrorMsg ,
                new RegisterLoginFragment.OnSendRegisterDataClient() {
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
                intentBetweenActivity.goBackHomeFromLoginActivityForResult(_activity);
                _publicCodeFragmentManager.deleteAllBackStackFragments();
            }
        });
        _publicCodeFragmentManager.commitFragment(confirmLoginFragment , Variables.BACK_STACK_CONFIRM_FRAGMENT);
    }


    @Override
    public void onDetach() {
        _view= null;
    }
}
