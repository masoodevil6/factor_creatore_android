package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;


public class PersonPanelFragment extends Fragment implements IPersonPanelContract.PersonPanelView , View.OnClickListener{

    IPersonPanelContract.PersonPanelPresenter _personPanelPresenter;

    View _view;

    LinearLayout _layoutFormVerifyPhone , _layoutFormInputPhone, _layoutFormInputPhoneCode ,  _layoutSuccessVerifyPhone ,
            _layoutFormVerifyEmail, _layoutFormInputEmail , _layoutSuccessVerifyEmail , _layoutFormInputEmailCode;
    TextView _txtPhone ,
            _txtEmail;
    ImageView _iconBack ,
            _iconBackFromInputPhoneCode ,
            _iconBackFromInputEmailCode;
    FrameLayout _layoutProgressInfo;
    ScrollView _layoutInfoClient;
    EditText _clientName , _clientFamily ,
            _clientPhone , _clientCodePhone , _clientEmail , _clientCodeEmail;
    View _layoutBtnSubmitClient ,
            _layoutBtnSubmitPhone , _layoutBtnSubmitCodePhone ,
            _layoutBtnSubmitEmail , _layoutBtnSubmitCodeEmail;


    OnGetFunc _onGetFunc;
    public PersonPanelFragment(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_person_panel, container, false);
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
        _iconBack = (ImageView)_view.findViewById(R.id.imageView_personPanelFragment_iconBack);

        _layoutProgressInfo = (FrameLayout) _view.findViewById(R.id.frameLayout_personPanelFragment_layoutProgressInfo);
        _layoutInfoClient = (ScrollView) _view.findViewById(R.id.scrollView_personPanelFragment_layoutInfoClient);

        _clientName = (EditText)_view.findViewById(R.id.editText_personPanelFragment_clientName);
        _clientFamily = (EditText)_view.findViewById(R.id.editText_personPanelFragment_clientFamily);
        _layoutBtnSubmitClient = (View)_view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitClient);



        _layoutFormVerifyPhone = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormVerifyPhone);

        _layoutFormInputPhone = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormInputPhone);
        _clientPhone = (EditText) _view.findViewById(R.id.editText_personPanelFragment_clientPhone);
        _layoutBtnSubmitPhone = (View) _view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitPhone);

        _layoutFormInputPhoneCode = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormInputPhoneCode);
        _iconBackFromInputPhoneCode = (ImageView) _view.findViewById(R.id.imageView_personPanelFragment_iconBackFromInputPhoneCode);
        _clientCodePhone = (EditText) _view.findViewById(R.id.editText_personPanelFragment_clientCodePhone);
        _layoutBtnSubmitCodePhone = (View) _view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitCodePhone);

        _layoutSuccessVerifyPhone = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutSuccessVerifyPhone);
        _txtPhone = (TextView) _view.findViewById(R.id.textView_personPanelFragment_txtPhone);



        _layoutFormVerifyEmail = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormVerifyEmail);

        _layoutFormInputEmail = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormInputEmail);
        _clientEmail = (EditText) _view.findViewById(R.id.editText_personPanelFragment_clientEmail);
        _layoutBtnSubmitEmail = (View) _view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitEmail);

        _layoutFormInputEmailCode = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutFormInputEmailCode);
        _iconBackFromInputEmailCode = (ImageView) _view.findViewById(R.id.imageView_personPanelFragment_iconBackFromInputEmailCode);
        _clientCodeEmail = (EditText) _view.findViewById(R.id.editText_personPanelFragment_clientCodeEmail);
        _layoutBtnSubmitCodeEmail = (View) _view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitCodeEmail);

        _layoutSuccessVerifyEmail = (LinearLayout) _view.findViewById(R.id.linearLayout_personPanelFragment_layoutSuccessVerifyEmail);
        _txtEmail = (TextView) _view.findViewById(R.id.textView_personPanelFragment_txtEmail);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _personPanelPresenter = new PersonPanelPresenter(getContext() , getActivity() ,
                _layoutBtnSubmitClient ,
                _layoutBtnSubmitPhone , _layoutBtnSubmitCodePhone ,
                _layoutBtnSubmitEmail , _layoutBtnSubmitCodeEmail);
        _personPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _iconBackFromInputPhoneCode.setOnClickListener(this);
        _iconBackFromInputEmailCode.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_personPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
            case R.id.imageView_personPanelFragment_iconBackFromInputPhoneCode:
                _personPanelPresenter.backFromLayoutFormCodeSubmitPhoneClient();
                showLayoutFormSubmitPhoneClient();
                break;
            case R.id.imageView_personPanelFragment_iconBackFromInputEmailCode:
                _personPanelPresenter.backFromLayoutFormCodeSubmitEmailClient();
                showLayoutFormSubmitEmailClient();
                break;
        }
    }



    @Override
    public void getInfoClient(String clientName, String clientFamily) {
        _clientName.setText(clientName);
        _clientFamily.setText(clientFamily);
    }

    @Override
    public void readyForGetInfoClient() {
        _personPanelPresenter.setInfoClient(_clientName.getText().toString() , _clientFamily.getText().toString());
    }






    @Override
    public void showLayoutFormVerifyPhone() {
        _layoutFormVerifyPhone.setVisibility(View.VISIBLE);
        _layoutSuccessVerifyPhone.setVisibility(View.GONE);
        showLayoutFormSubmitPhoneClient();
    }


    @Override
    public void showLayoutFormSubmitPhoneClient() {
        _layoutFormInputPhone.setVisibility(View.VISIBLE);
        _layoutFormInputPhoneCode.setVisibility(View.GONE);
    }


    @Override
    public void readyForGetInputClientPhone() {
        _personPanelPresenter.setInputClientPhone(_clientPhone.getText().toString());
    }



    @Override
    public void showLayoutFormCodeSubmitPhoneClient() {
        _layoutFormInputPhone.setVisibility(View.GONE);
        _layoutFormInputPhoneCode.setVisibility(View.VISIBLE);
    }

    @Override
    public void readyForGetCodeClientPhone() {
        _personPanelPresenter.setCodeClientPhone(_clientCodePhone.getText().toString());
    }

    @Override
    public void showLayoutSuccessVerifyPhone(String Phone) {
        _layoutFormVerifyPhone.setVisibility(View.GONE);
        _layoutSuccessVerifyPhone.setVisibility(View.VISIBLE);
        _txtPhone.setText(Phone);
    }






    @Override
    public void showLayoutFormVerifyEmail() {
        _layoutFormVerifyEmail.setVisibility(View.VISIBLE);
        _layoutSuccessVerifyEmail.setVisibility(View.GONE);
        showLayoutFormSubmitEmailClient();
    }


    @Override
    public void showLayoutFormSubmitEmailClient() {
        _layoutFormInputEmail.setVisibility(View.VISIBLE);
        _layoutFormInputEmailCode.setVisibility(View.GONE);
    }

    @Override
    public void readyForGetInputClientEmail() {
        _personPanelPresenter.setInputClientEmail(_clientEmail.getText().toString());
    }


    @Override
    public void showLayoutFormCodeSubmitEmailClient() {
        _layoutFormInputEmail.setVisibility(View.GONE);
        _layoutFormInputEmailCode.setVisibility(View.VISIBLE);
    }

    @Override
    public void readyForGetCodeClientEmail() {
        _personPanelPresenter.setCodeClientEmail(_clientCodeEmail.getText().toString());
    }


    @Override
    public void showLayoutSuccessVerifyEmail(String email) {
        _layoutFormVerifyEmail.setVisibility(View.GONE);
        _layoutSuccessVerifyEmail.setVisibility(View.VISIBLE);
        _txtEmail.setText(email);
    }







    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }

    @Override
    public void startLoadingInfoClient() {
        _layoutProgressInfo.setVisibility(View.VISIBLE);
        _layoutInfoClient.setVisibility(View.GONE);

    }

    @Override
    public void endLoadingInfoClient() {
        _layoutProgressInfo.setVisibility(View.GONE);
        _layoutInfoClient.setVisibility(View.VISIBLE);
    }


    @Override
    public void onDestroyView() {
        _personPanelPresenter.onDetach();
        super.onDestroyView();
    }



    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }


}