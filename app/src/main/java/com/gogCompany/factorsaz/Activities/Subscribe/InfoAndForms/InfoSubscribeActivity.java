package com.gogCompany.factorsaz.Activities.Subscribe.InfoAndForms;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

public class InfoSubscribeActivity extends AppCompatActivity implements IInfoSubscribeContract.InfoSubscribeView , View.OnClickListener {

    IInfoSubscribeContract.InfoSubscribePresenter _infoSubscribePresenter;

    String _subscribeSlug = "";

    Toolbar _toolbar;

    FrameLayout _layoutProgressSubscribe , _layoutInfoSubscribe;
    CardView  _layoutActiveSubscribe;
    TextView _titleSubscribe , _durationSubscribe , _realPriceSubscribe , _totalPriceSubscribe;
    WebView _describeSubscribe;
    LinearLayout _formRealPriceSubscribe  , _layoutDescriptionSubscribe , _formBtn , _layoutData , _layoutForms;
    RelativeLayout _layoutButtonPayment;
    Button /*_btnAddToBasket , _btnGotoBasket ,*/ _btnPaySubscribe;
    RecyclerView _listForms;
    View _checkNet;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_subscribe);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("subscribeSlug")){
            _subscribeSlug = extras.getString("subscribeSlug" , "");
        }
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoSubscribeActivity);
        if (!_subscribeSlug.equals("")){
            _toolbar.setTitle(this.getString(R.string.textView_infoSubscribeActivity_titlePageWithForms));
        }
        else {
            _toolbar.setTitle(this.getString(R.string.textView_infoSubscribeActivity_titlePage));
        }
        setSupportActionBar(_toolbar);

        _layoutInfoSubscribe = (FrameLayout) findViewById(R.id.cardView_infoSubscribeActivity_layoutInfoSubscribe);
        _layoutProgressSubscribe = (FrameLayout) findViewById(R.id.linearLayout_infoSubscribeActivity_layoutProgressSubscribe);
        _titleSubscribe = (TextView) findViewById(R.id.textView_infoSubscribeActivity_titleSubscribe);
        _layoutData = (LinearLayout) findViewById(R.id.linearLayout_infoSubscribeActivity_layoutData);
        _layoutDescriptionSubscribe = (LinearLayout) findViewById(R.id.relativeLayout_infoSubscribeActivity_layoutDescriptionSubscribe);
        _describeSubscribe = (WebView) findViewById(R.id.webView_infoSubscribeActivity_describeSubscribe);
        _durationSubscribe = (TextView) findViewById(R.id.textView_customFormPriceSubscribe_durationSubscribe);
        _layoutForms = (LinearLayout) findViewById(R.id.linearLayout_infoSubscribeActivity_layoutForms);
        _formRealPriceSubscribe = (LinearLayout) findViewById(R.id.linearLayout_customFormPriceSubscribe_formRealPriceSubscribe);
        _realPriceSubscribe = (TextView) findViewById(R.id.textView_customFormPriceSubscribe_realPriceSubscribe);
        _totalPriceSubscribe = (TextView) findViewById(R.id.textView_customFormPriceSubscribe_totalPriceSubscribe);

        _formBtn = (LinearLayout) findViewById(R.id.linearlayout_infoSubscribeActivity_formBtn);
        _layoutButtonPayment = (RelativeLayout) findViewById(R.id.relativeLayout_infoSubscribeActivity_layoutButtonPayment);
        _layoutActiveSubscribe = (CardView) findViewById(R.id.cardView_infoSubscribeActivity_layoutActiveSubscribe);

        _btnPaySubscribe = (Button) findViewById(R.id.linearLayout_infoSubscribeActivity_btnPaySubscribe);
        //_btnAddToBasket = (Button) findViewById(R.id.linearLayout_infoSubscribeActivity_btnAddToBasket);
        //_btnGotoBasket = (Button) findViewById(R.id.button_infoSubscribeActivity_btnGotoBasket);

        _listForms = (RecyclerView) findViewById(R.id.recyclerView_infoSubscribeActivity_listForms);
        _checkNet = (View) findViewById(R.id.layout_infoSubscribeActivity_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoSubscribePresenter = new InfoSubscribePresenter(InfoSubscribeActivity.this , this , _subscribeSlug , _listForms , _checkNet );
        _infoSubscribePresenter.onAttach(this);
    }

    private void actionPage() {
        _btnPaySubscribe.setOnClickListener(this);
        //_btnAddToBasket.setOnClickListener(this);
        //_btnGotoBasket.setOnClickListener(this);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_public_layout_with_back_and_title , menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.menu_public_btnHome:
                _infoSubscribePresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }




    @Override
    public void startLoadingFormInfoSubscribe() {
        _layoutData.setVisibility(View.GONE);
        _formBtn.setVisibility(View.GONE);
        _layoutProgressSubscribe.setVisibility(View.VISIBLE);
    }
    @Override
    public void finishLoadingFormInfoSubscribe() {

        _formBtn.setVisibility(View.VISIBLE);
        _layoutProgressSubscribe.setVisibility(View.GONE);

    }
    @Override
    public void hideFormInfoSubscribe() {
        _layoutData.setVisibility(View.GONE);
        _layoutProgressSubscribe.setVisibility(View.GONE);
    }

    @Override
    public void hideSectionOutFromFreeForms() {
        _layoutDescriptionSubscribe.setVisibility(View.GONE);
        _formBtn.setVisibility(View.GONE);
        _layoutData.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingFirstForms() {
        _layoutData.setVisibility(View.VISIBLE);
    }

    /*@Override
    public void showBtnAddToBasket() {
        _btnAddToBasket.setVisibility(View.VISIBLE);
        _btnGotoBasket.setVisibility(View.GONE);
    }*/

    /*@Override
    public void showBtnGoToBasket() {
        _btnAddToBasket.setVisibility(View.GONE);
        _btnGotoBasket.setVisibility(View.VISIBLE);
    }*/

    @Override
    public void onGetDataSubscribe(String subscribeTitle, String subscribeDescription, String subscribeDuration, long offPrice, String realPriceText, String totalPriceText, boolean isActive /*, boolean existInBasket*/) {
        _titleSubscribe.setText(subscribeTitle);

        if (subscribeDescription == null && subscribeDescription == ""){
            _layoutDescriptionSubscribe.setVisibility(View.GONE);
        }
        else {
            _layoutDescriptionSubscribe.setVisibility(View.VISIBLE);
        }
        _describeSubscribe.loadDataWithBaseURL(null, subscribeDescription , "text/html", "utf-8", null);

        _durationSubscribe.setText(subscribeDuration);
        if (offPrice > 0){
            _formRealPriceSubscribe.setVisibility(View.VISIBLE);
        }
        else {
            _formRealPriceSubscribe.setVisibility(View.GONE);
        }
        _realPriceSubscribe.setText(realPriceText);
        _totalPriceSubscribe.setText(totalPriceText);


        if (isActive){
            _layoutButtonPayment.setVisibility(View.GONE);
            _layoutActiveSubscribe.setVisibility(View.VISIBLE);
        }
        else {
            _layoutButtonPayment.setVisibility(View.VISIBLE);
            _layoutActiveSubscribe.setVisibility(View.GONE);

            /*if (!existInBasket){
                showBtnAddToBasket();
            }
            else {
                showBtnGoToBasket();
            }*/
        }
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.linearLayout_infoSubscribeActivity_btnPaySubscribe:
                _infoSubscribePresenter.goToPaymentPurchase();
                break;
            /*case R.id.linearLayout_infoSubscribeActivity_btnAddToBasket:
                _infoSubscribePresenter.addToBasket();
                break;*/
            /*case R.id.button_infoSubscribeActivity_btnGotoBasket:
                _infoSubscribePresenter.goToBaskets();
                break;*/
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _infoSubscribePresenter.getResultNewFactorActivity(requestCode , resultCode , data);
    }


    @Override
    protected void onDestroy() {
        _infoSubscribePresenter.onDetach();
        super.onDestroy();
    }


}