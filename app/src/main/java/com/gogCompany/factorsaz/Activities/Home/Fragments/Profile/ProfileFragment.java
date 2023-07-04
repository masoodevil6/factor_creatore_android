package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.ImageFactorFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client.ClientContract;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginPresenter;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginPresenter;
import com.gogCompany.factorsaz.Activities.Home.IHomeContract;
import com.gogCompany.factorsaz.R;

import java.util.Objects;

import Public.Helpers;
import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;


public class ProfileFragment extends Fragment implements IProfileContract.ProfileView , View.OnClickListener{

    private static final String ARG_ERROR_MSG = "error_msg";



    IProfileContract.ProfilePresenter _profilePresenter;
    View _view;




    LinearLayout _registerForm , _confirmForm;
    FrameLayout _clientForm;



    /// ----------------------------------
    /// register_fragment
    /// ----------------------------------
    View _layoutBtnSubmitRegister;
    EditText _inputLogin;
    CardView _formErrorMsg;
    TextView _ErrorMsg , _textStateLogin;




    /// ----------------------------------
    /// confirm_fragment
    /// ----------------------------------
    private View  _layoutBtnSubmit , _layoutBtnResendOtp;
    private ImageView _btnBack;
    private TextView _inputLoginText , _textStateTimerOtpCode;
    private EditText _inputOtpCode;
    LinearLayout _layoutConfirm , _layoutResend;




    /// ----------------------------------
    /// client_fragment
    /// ----------------------------------
    TextView _titlePerson;
    LinearLayout _btnPersonPanel , _btnSubscribePanel  , _btnOrdersPanel ,
            _btnCommandsPanel , _btnTicketsPanel ,  _btnMessagePanel,
            _btnFactorsPanel , _btnImagesPanel ,
            _btnStoresPanel , _btnUnitPanel ,
            _btLogoutPanel ,
            _btnBuySubscribe , _btnAboutUs , _btnRules , _btnSite;










    String _textErrorMsg="";
    OnGetFunc _onGetFunc;
    public static ProfileFragment newInstance(String textErrorMsg) {
        ProfileFragment profileFragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ERROR_MSG, textErrorMsg);
        profileFragment.setArguments(args);

        return profileFragment;
    }

    public void setOnGetFunc(OnGetFunc onGetFunc){
        _onGetFunc = onGetFunc;
    }



    public ProfileFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            _textErrorMsg = getArguments().getString(ARG_ERROR_MSG);
        }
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

        _registerForm = (LinearLayout) _view.findViewById(R.id.linearlayout_profileFragment_registerForm);
        _confirmForm = (LinearLayout) _view.findViewById(R.id.linearlayout_profileFragment_confirmForm);
        _clientForm = (FrameLayout) _view.findViewById(R.id.frameLayout_profileFragment_clientForm);


        /// ----------------------------------
        /// register_fragment
        /// ----------------------------------
        _layoutBtnSubmitRegister = (View) _view.findViewById(R.id.layout_registerLoginFragment_layoutBtnSubmit);
        _inputLogin = (EditText) _view.findViewById(R.id.editText_registerLoginFragment_inputLogin);
        _textStateLogin = (TextView) _view.findViewById(R.id.TextView_registerLoginFragment_textStateLogin);
        _formErrorMsg = (CardView) _view.findViewById(R.id.cardView_registerLoginFragment_formErrorMsg);
        _ErrorMsg = (TextView) _view.findViewById(R.id.textView_registerLoginFragment_ErrorMsg);
        showOrHideMsgError();

        /// ----------------------------------
        /// confirm_fragment
        /// ----------------------------------
        _btnBack = (ImageView)_view.findViewById(R.id.imageView_confirmLoginFragment_btnBack);
        _inputLoginText = (TextView) _view.findViewById(R.id.textView_confirmLoginFragment_inputLogin);
        _inputOtpCode = (EditText) _view.findViewById(R.id.editText_confirmLoginFragment_inputOtpCode);
        _textStateTimerOtpCode = (TextView) _view.findViewById(R.id.TextView_confirmLoginFragment_textStateTimerOtpCode);
        _layoutBtnSubmit = (View) _view.findViewById(R.id.layout_confirmLoginFragment_layoutBtnSubmit);
        _layoutBtnResendOtp = (View) _view.findViewById(R.id.layout_confirmLoginFragment_layoutBtnResendOtp);
        _layoutConfirm = (LinearLayout) _view.findViewById(R.id.linearLayout_confirmLoginFragment_layoutConfirm);
        _layoutResend = (LinearLayout) _view.findViewById(R.id.linearLayout_confirmLoginFragment_layoutResend);



        /// ----------------------------------
        /// client_fragment
        /// ----------------------------------
        _titlePerson = (TextView) _view.findViewById(R.id.textView_clientProfile_titlePerson);

        _btnPersonPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnPersonPanel);
        _btnSubscribePanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnSubscribePanel);
        _btnOrdersPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnOrdersPanel);
        _btnCommandsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnCommandsPanel);
        _btnTicketsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnTicketsPanel);
        _btnMessagePanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnMessagePanel);

        _btnFactorsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnFactorsPanel);
        _btnImagesPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnImagesPanel);

        _btnStoresPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnStoresPanel);
        _btnUnitPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnUnitPanel);

        _btLogoutPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btLogoutPanel);

        _btnBuySubscribe = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnBuySubscribe);
        _btnAboutUs = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnAboutUs);
        _btnRules = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnRules);
        _btnSite = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnSite);

    }

    private void preparationMVP() {
        _profilePresenter = new ProfilePresenter(
                getContext() , getActivity() , _textErrorMsg ,
                _layoutBtnSubmitRegister ,  _layoutBtnSubmit , _layoutBtnResendOtp
        );
        _profilePresenter.onAttach(this);

    }

    private void actionPage() {

        /// ----------------------------------
        /// confirm_fragment
        /// ----------------------------------
        _btnBack.setOnClickListener(this);


        /// ----------------------------------
        /// client_fragment
        /// ----------------------------------
        _btnPersonPanel.setOnClickListener(this);
        _btnSubscribePanel.setOnClickListener(this);
        _btnOrdersPanel.setOnClickListener(this);
        _btnCommandsPanel.setOnClickListener(this);
        _btnTicketsPanel.setOnClickListener(this);
        _btnMessagePanel.setOnClickListener(this);
        _btnFactorsPanel.setOnClickListener(this);
        _btnImagesPanel.setOnClickListener(this);
        _btnStoresPanel.setOnClickListener(this);
        _btnUnitPanel.setOnClickListener(this);
        _btLogoutPanel.setOnClickListener(this);
        _btnBuySubscribe.setOnClickListener(this);
        _btnAboutUs.setOnClickListener(this);
        _btnRules.setOnClickListener(this);
        _btnSite.setOnClickListener(this);
    }

    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){

            /// ----------------------------------
            /// confirm_fragment
            /// ----------------------------------

            case R.id.imageView_confirmLoginFragment_btnBack:
                _profilePresenter.goBackToRegisterLogin();
                break;



            /// ----------------------------------
            /// client_fragment
            /// ----------------------------------
            case R.id.cardView_clientProfile_btnPersonPanel:
                _onGetFunc.goToPersonPanel();
                break;
            case R.id.cardView_clientProfile_btnSubscribePanel:
                _onGetFunc.goToSubscribePanel();
                break;
            case R.id.cardView_clientProfile_btnOrdersPanel:
                _onGetFunc.goToPurchasePanel();
                break;
            case R.id.cardView_clientProfile_btnCommandsPanel:
                _onGetFunc.goToCommentPanel();
                break;
            case R.id.cardView_clientProfile_btnTicketsPanel:
                _onGetFunc.goToTicketPanel();
                break;
            case R.id.cardView_clientProfile_btnMessagePanel:
                _onGetFunc.goToMessagePanel();;
                break;

            case R.id.cardView_clientProfile_btnFactorsPanel:
                _onGetFunc.goToFactorsFragment();
                break;
            case R.id.cardView_clientProfile_btnImagesPanel:
                _onGetFunc.goToImageFragment();
                break;

            case R.id.cardView_clientProfile_btnStoresPanel:
                _onGetFunc.goToStoresFragment();
                break;
            case R.id.cardView_clientProfile_btnUnitPanel:
                _onGetFunc.goToUnitFragment();
                break;

            case R.id.cardView_clientProfile_btLogoutPanel:
                _onGetFunc.logoutFromPanel();
                break;

            case R.id.cardView_clientProfile_btnBuySubscribe:
                _onGetFunc.goToListSubscribe();
                break;
            case R.id.cardView_clientProfile_btnAboutUs:
                _onGetFunc.goToAboutUs();
                break;
            case R.id.cardView_clientProfile_btnRules:
                _onGetFunc.goToRules();
                break;
            case R.id.cardView_clientProfile_btnSite:
                _onGetFunc.goToSite();
                break;

        }
    }














    /// ----------------------------------
    /// preparation_fragments
    /// ----------------------------------
    @Override
    public void showRegisterFragment() {
        _registerForm.setVisibility(View.VISIBLE);
        _confirmForm.setVisibility(View.GONE);
        _clientForm.setVisibility(View.GONE);
    }

    @Override
    public void showConfirmFragment() {
        _registerForm.setVisibility(View.GONE);
        _confirmForm.setVisibility(View.VISIBLE);
        _clientForm.setVisibility(View.GONE);
        _inputOtpCode.setText("");
    }

    @Override
    public void showClientFragment() {
        _registerForm.setVisibility(View.GONE);
        _confirmForm.setVisibility(View.GONE);
        _clientForm.setVisibility(View.VISIBLE);
    }


    public void resetClientPanelsToMainPanel(){
        if (_profilePresenter != null){
            _profilePresenter.checkAttachFragment();
        }
    }














    /// ----------------------------------
    /// register_fragment
    /// ----------------------------------

    public void checkAttachFragment(){
        _textErrorMsg = "";
        if (_view != null){
            showOrHideMsgError();
            _profilePresenter.checkAttachFragment();
        }
    }

    public void setTextErrorMessage(String textErrorMsg){
        if (_view != null){
            _textErrorMsg = textErrorMsg;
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

    @Override
    public void onClickSubmitData() {
        _profilePresenter.submitEmailOrPhoneClient(_inputLogin.getText().toString());
    }














    /// ----------------------------------
    /// confirm_fragment
    /// ----------------------------------


    @Override
    public void onReadyRegisterClient(String inputLoginClient) {
        _inputLoginText.setText(inputLoginClient);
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
        _profilePresenter.submitOtpCodeClient(_inputOtpCode.getText().toString());
    }

    @Override
    public void setOtpSmsToEditText(String otp) {
        _inputOtpCode.setText(otp);
        onClickSubmitDataOtpCode();
    }

    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data){
        _profilePresenter.getOnActivityResultSmsReceiver(requestCode, resultCode, data);
    }
















    /// ----------------------------------
    /// confirm_fragment
    /// ----------------------------------
    @Override
    public void getUserEmail(String userEmail) {
        _titlePerson.setText(userEmail);
    }















    @Override
    public void onDestroyView() {
        _profilePresenter.onDetach();
        super.onDestroyView();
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