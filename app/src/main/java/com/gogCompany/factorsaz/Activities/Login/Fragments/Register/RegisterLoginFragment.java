package com.gogCompany.factorsaz.Activities.Login.Fragments.Register;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import com.gogCompany.factorsaz.R;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class RegisterLoginFragment extends Fragment implements IRegisterLoginContract.RegisterLoginView{

    private RegisterLoginPresenter _registerLoginPresenter;

    View _view;
    View _layoutBtnSubmit;
    EditText _inputLogin;
    OnSendRegisterDataClient _onSendRegisterDataClient;
    public RegisterLoginFragment(OnSendRegisterDataClient onSendRegisterDataClient) {
        _onSendRegisterDataClient = onSendRegisterDataClient;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_register_login, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }


    private void castViews() {
        _layoutBtnSubmit = (View) _view.findViewById(R.id.layout_registerLoginFragment_layoutBtnSubmit);
        _inputLogin = (EditText) _view.findViewById(R.id.editText_registerLoginFragment_inputLogin);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _registerLoginPresenter = new RegisterLoginPresenter(getContext() , _layoutBtnSubmit);
        _registerLoginPresenter.onAttach(this);
    }

    @Override
    public void onClickSubmitData() {
        _registerLoginPresenter.submitEmailOrPhoneClient(_inputLogin.getText().toString());
    }

    @Override
    public void onFinishRequestRegisterClient(RegisterEmailOrPhoneClientModel data) {
        _onSendRegisterDataClient.onRegisterFinish(data);
    }


    @Override
    public void onDestroyView() {
        _registerLoginPresenter.onDetach();
        super.onDestroyView();
    }



    public interface OnSendRegisterDataClient{
        void onRegisterFinish(RegisterEmailOrPhoneClientModel data);
    }


}