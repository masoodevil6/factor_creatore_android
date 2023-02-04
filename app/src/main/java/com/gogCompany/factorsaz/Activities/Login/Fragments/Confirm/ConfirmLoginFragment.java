package com.gogCompany.factorsaz.Activities.Login.Fragments.Confirm;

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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class ConfirmLoginFragment extends Fragment implements IConfirmLoginContract.ConfirmLoginView{

    public static final String ARG_DATA="DATA_REGISTER";

    private ConfirmLoginPresenter _confirmLoginPresenter;
    RegisterEmailOrPhoneClientModel _dataRegister;

    private View _view , _layoutBtnSubmit , _layoutBtnResendOtp;
    private ImageView _btnBack;
    private TextView _inputLogin , _textStateTimerOtpCode;
    private EditText _inputOtpCode;
    LinearLayout _layoutConfirm , _layoutResend;

    OnFinishConfirmLoginClient _onFinishConfirmLoginClient;

    public ConfirmLoginFragment(  RegisterEmailOrPhoneClientModel dataRegister ,OnFinishConfirmLoginClient onFinishConfirmLoginClient) {
        _onFinishConfirmLoginClient = onFinishConfirmLoginClient;
        _dataRegister = dataRegister;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_confirm_login, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _btnBack = (ImageView)_view.findViewById(R.id.imageView_confirmLoginFragment_btnBack);
        _inputLogin = (TextView) _view.findViewById(R.id.textView_confirmLoginFragment_inputLogin);
        _inputOtpCode = (EditText) _view.findViewById(R.id.editText_confirmLoginFragment_inputOtpCode);
        _textStateTimerOtpCode = (TextView) _view.findViewById(R.id.TextView_confirmLoginFragment_textStateTimerOtpCode);
        _layoutBtnSubmit = (View) _view.findViewById(R.id.layout_confirmLoginFragment_layoutBtnSubmit);
        _layoutBtnResendOtp = (View) _view.findViewById(R.id.layout_confirmLoginFragment_layoutBtnResendOtp);
        _layoutConfirm = (LinearLayout) _view.findViewById(R.id.linearLayout_confirmLoginFragment_layoutConfirm);
        _layoutResend = (LinearLayout) _view.findViewById(R.id.linearLayout_confirmLoginFragment_layoutResend);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _confirmLoginPresenter = new ConfirmLoginPresenter(getContext() , _layoutBtnSubmit , _layoutBtnResendOtp , _dataRegister);
        _confirmLoginPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
    }

    @Override
    public void onReadyRegisterClient(String inputLoginClient) {
        _inputLogin.setText(inputLoginClient);
    }

    @Override
    public void onGetTimerConfirm(String timer) {
        _textStateTimerOtpCode.setText(timer);
    }

    @Override
    public void onFinishTimerConfirm() {
        _layoutConfirm.setVisibility(View.GONE);
        _layoutResend.setVisibility(View.VISIBLE);
    }

    @Override
    public void onFinishResendOtpConfirm() {
        _layoutConfirm.setVisibility(View.VISIBLE);
        _layoutResend.setVisibility(View.GONE);
    }

    @Override
    public void onClickSubmitDataOtpCode() {
        _confirmLoginPresenter.submitOtpCodeClient(_inputOtpCode.getText().toString());
    }

    @Override
    public void onFinishConfirmClient() {
        _onFinishConfirmLoginClient.onConfirmFinish();
    }


    @Override
    public void onDestroyView() {
        _confirmLoginPresenter.onDetach();
        super.onDestroyView();
    }


    public interface OnFinishConfirmLoginClient{
        void onConfirmFinish();
    }

}