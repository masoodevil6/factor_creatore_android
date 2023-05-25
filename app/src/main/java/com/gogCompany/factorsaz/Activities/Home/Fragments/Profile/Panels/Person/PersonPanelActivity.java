package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

public class PersonPanelActivity extends AppCompatActivity implements IPersonPanelContract.PersonPanelView , View.OnClickListener{

    IPersonPanelContract.PersonPanelPresenter _personPanelPresenter;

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


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_person_panel);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView)findViewById(R.id.imageView_personPanelActivity_iconBack);

        _layoutProgressInfo = (FrameLayout) findViewById(R.id.frameLayout_personPanelActivity_layoutProgressInfo);
        _layoutInfoClient = (ScrollView) findViewById(R.id.scrollView_personPanelActivity_layoutInfoClient);

        _clientName = (EditText)findViewById(R.id.editText_personPanelActivity_clientName);
        _clientFamily = (EditText)findViewById(R.id.editText_personPanelActivity_clientFamily);
        _layoutBtnSubmitClient = (View)findViewById(R.id.layout_personPanelActivity_layoutBtnSubmitClient);


        _layoutFormVerifyPhone = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormVerifyPhone);

        _layoutFormInputPhone = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormInputPhone);
        _clientPhone = (EditText) findViewById(R.id.editText_personPanelActivity_clientPhone);
        _layoutBtnSubmitPhone = (View) findViewById(R.id.layout_personPanelActivity_layoutBtnSubmitPhone);

        _layoutFormInputPhoneCode = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormInputPhoneCode);
        _iconBackFromInputPhoneCode = (ImageView) findViewById(R.id.imageView_personPanelActivity_iconBackFromInputPhoneCode);
        _clientCodePhone = (EditText) findViewById(R.id.editText_personPanelActivity_clientCodePhone);
        _layoutBtnSubmitCodePhone = (View) findViewById(R.id.layout_personPanelActivity_layoutBtnSubmitCodePhone);

        _layoutSuccessVerifyPhone = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutSuccessVerifyPhone);
        _txtPhone = (TextView) findViewById(R.id.textView_personPanelActivity_txtPhone);


        _layoutFormVerifyEmail = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormVerifyEmail);

        _layoutFormInputEmail = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormInputEmail);
        _clientEmail = (EditText) findViewById(R.id.editText_personPanelActivity_clientEmail);
        _layoutBtnSubmitEmail = (View) findViewById(R.id.layout_personPanelActivity_layoutBtnSubmitEmail);

        _layoutFormInputEmailCode = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutFormInputEmailCode);
        _iconBackFromInputEmailCode = (ImageView) findViewById(R.id.imageView_personPanelActivity_iconBackFromInputEmailCode);
        _clientCodeEmail = (EditText) findViewById(R.id.editText_personPanelActivity_clientCodeEmail);
        _layoutBtnSubmitCodeEmail = (View) findViewById(R.id.layout_personPanelActivity_layoutBtnSubmitCodeEmail);

        _layoutSuccessVerifyEmail = (LinearLayout) findViewById(R.id.linearLayout_personPanelActivity_layoutSuccessVerifyEmail);
        _txtEmail = (TextView) findViewById(R.id.textView_personPanelActivity_txtEmail);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _personPanelPresenter = new PersonPanelPresenter(PersonPanelActivity.this , this ,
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



    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_personPanelActivity_iconBack:
                onBackPressed();
                break;
            case R.id.imageView_personPanelActivity_iconBackFromInputPhoneCode:
                _personPanelPresenter.backFromLayoutFormCodeSubmitPhoneClient();
                showLayoutFormSubmitPhoneClient();
                break;
            case R.id.imageView_personPanelActivity_iconBackFromInputEmailCode:
                _personPanelPresenter.backFromLayoutFormCodeSubmitEmailClient();
                showLayoutFormSubmitEmailClient();
                break;
        }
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
    public void onDestroy() {
        _personPanelPresenter.onDetach();
        super.onDestroy();
    }

}