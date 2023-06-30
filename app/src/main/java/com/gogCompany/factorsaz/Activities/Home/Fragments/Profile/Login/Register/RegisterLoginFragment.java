package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.gogCompany.factorsaz.R;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class RegisterLoginFragment extends Fragment implements IRegisterLoginContract.RegisterLoginView{

    private static final String ARG_ERROR_MESSAGE = "error_msg";

    private RegisterLoginPresenter _registerLoginPresenter;
    String _textErrorMsg = "";

    View _view;
    View _layoutBtnSubmit;
    EditText _inputLogin;
    CardView _formErrorMsg;
    TextView _ErrorMsg , _textStateLogin;


    public static RegisterLoginFragment newInstance(String textErrorMsg ,  OnSendRegisterDataClient onSendRegisterDataClient) {
        RegisterLoginFragment fragment = new RegisterLoginFragment(onSendRegisterDataClient);
        Bundle args = new Bundle();
        args.putString(ARG_ERROR_MESSAGE, textErrorMsg);
        fragment.setArguments(args);
        return fragment;
    }


    OnSendRegisterDataClient _onSendRegisterDataClient;
    public RegisterLoginFragment(OnSendRegisterDataClient onSendRegisterDataClient) {
        _onSendRegisterDataClient = onSendRegisterDataClient;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._textErrorMsg = getArguments().getString(ARG_ERROR_MESSAGE);
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_register_login, container, false);
        return _view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }



    // ------------------------------------
    public void setTextErrorMessage(String textErrorMsg){
        if (_view != null){
            _textErrorMsg = textErrorMsg;
            showOrHideMsgError();
        }
    }

    public void setTextErrorMessage(){
        if (_view != null){
            showOrHideMsgError();
        }
    }

    private void showOrHideMsgError(){
        if (_textErrorMsg == null || _textErrorMsg.equals("")){
            _formErrorMsg.setVisibility(View.GONE);
        }
        else {
            _formErrorMsg.setVisibility(View.VISIBLE);
            _ErrorMsg.setText(_textErrorMsg);
        }
    }




    // ------------------------------------
    private void castViews() {
        _layoutBtnSubmit = (View) _view.findViewById(R.id.layout_registerLoginFragment_layoutBtnSubmit);
        _inputLogin = (EditText) _view.findViewById(R.id.editText_registerLoginFragment_inputLogin);

        _textStateLogin = (TextView) _view.findViewById(R.id.TextView_registerLoginFragment_textStateLogin);

        _formErrorMsg = (CardView) _view.findViewById(R.id.cardView_registerLoginFragment_formErrorMsg);
        _ErrorMsg = (TextView) _view.findViewById(R.id.textView_registerLoginFragment_ErrorMsg);

        setTextErrorMessage();
    }



    private void actionPage() {
        _textStateLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _registerLoginPresenter.gotoRulesActivity();
            }
        });
    }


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