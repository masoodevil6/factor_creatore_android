package com.gogCompany.factorsaz.Activities.PaymentPurchase;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Payment.PaymentActivity;
import com.gogCompany.factorsaz.Activities.Payment.PaymentPresenter;
import com.gogCompany.factorsaz.R;
import com.google.android.gms.common.internal.constants.ListAppsActivityContract;

public class PaymentPurchaseActivity extends AppCompatActivity implements IPaymentPurchaseContract.PaymentPurchaseContractView {

    IPaymentPurchaseContract.PaymentPurchaseContractPresenter _paymentPurchaseContractPresenter;

    String _subscribeSlug = "";

    Toolbar _toolbar;

    CardView _cycleStepOne , _formIconStepOne ,
            _cycleStepTwo , _formIconStepTwo ,
            _cycleStepThree , _formIconStepThree;
    View     _lineVerticalStepOne,
            _lineVerticalStepTwo, _lineHorizontalAStepTwo , _lineHorizontalBStepTwo ,
            _lineVerticalStepThree, _lineHorizontalAStepThree , _lineHorizontalBStepThree;
    TextView _titleStepOne ,
            _titleStepTwo ,
            _titleStepThree ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_purchase);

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
                _paymentPurchaseContractPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_purchasePaymentActivity);
        _toolbar.setTitle(PaymentPurchaseActivity.this.getString(R.string.textView_purchasePaymentActivity_titlePage));
        setSupportActionBar(_toolbar);

        _cycleStepOne = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_cycleStepOne);
        _formIconStepOne = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_formIconStepOne);
        _lineVerticalStepOne = (View) findViewById(R.id.view_purchasePaymentActivity_lineVerticalStepOne);
        _titleStepOne = (TextView) findViewById(R.id.textView_purchasePaymentActivity_titleStepOne);

        _cycleStepTwo = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_cycleStepTwo);
        _formIconStepTwo = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_formIconStepTwo);
        _lineHorizontalAStepTwo = (View) findViewById(R.id.view_purchasePaymentActivity_lineHorizontalAStepTwo);
        _lineHorizontalBStepTwo = (View) findViewById(R.id.view_purchasePaymentActivity_lineHorizontalBStepTwo);
        _lineVerticalStepTwo = (View) findViewById(R.id.view_purchasePaymentActivity_lineVerticalStepTwo);
        _titleStepTwo = (TextView) findViewById(R.id.textView_purchasePaymentActivity_titleStepTwo);

        _cycleStepThree = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_cycleStepThree);
        _formIconStepThree = (CardView) findViewById(R.id.cardView_purchasePaymentActivity_formIconStepThree);
        _lineHorizontalAStepThree = (View) findViewById(R.id.view_purchasePaymentActivity_lineHorizontalAStepThree);
        _lineHorizontalBStepThree = (View) findViewById(R.id.view_purchasePaymentActivity_lineHorizontalBStepThree);
        _lineVerticalStepThree = (View) findViewById(R.id.view_purchasePaymentActivity_lineVerticalStepThree);
        _titleStepThree = (TextView) findViewById(R.id.textView_purchasePaymentActivity_titleStepThree);


    }

    private void preparationMVP() {
        _paymentPurchaseContractPresenter = new PaymentPurchasePresenter(_subscribeSlug , PaymentPurchaseActivity.this , this , getSupportFragmentManager());
        _paymentPurchaseContractPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void getDataStepFragment(int step, int ColorWhite, int ColorItemNotSelected, int ColorItemSelected) {
        //unSelect step 1
        _cycleStepOne.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepOne.setCardBackgroundColor(ColorWhite);
        _lineVerticalStepOne.setBackgroundColor(ColorItemNotSelected);
        _titleStepOne.setTextColor(ColorItemNotSelected);

        //unSelect step 2
        _cycleStepTwo.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepTwo.setCardBackgroundColor(ColorWhite);
        _lineVerticalStepTwo.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalAStepTwo.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepTwo.setBackgroundColor(ColorItemNotSelected);
        _titleStepTwo.setTextColor(ColorItemNotSelected);

        //unSelect step 3
        _cycleStepThree.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepThree.setCardBackgroundColor(ColorWhite);
        _lineVerticalStepThree.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalAStepThree.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepThree.setBackgroundColor(ColorItemNotSelected);
        _titleStepThree.setTextColor(ColorItemNotSelected);


        //Select step 1
        if (step >= 1){
            _cycleStepOne.setCardBackgroundColor(ColorItemSelected);
            _formIconStepOne.setCardBackgroundColor(ColorItemSelected);
            _lineVerticalStepOne.setBackgroundColor(ColorItemSelected);
            _titleStepOne.setTextColor(ColorItemSelected);
        }
        //Select step 2
        if (step >= 2){
            _cycleStepTwo.setCardBackgroundColor(ColorItemSelected);
            _formIconStepTwo.setCardBackgroundColor(ColorItemSelected);
            _lineVerticalStepTwo.setBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepTwo.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepTwo.setBackgroundColor(ColorItemSelected);
            _titleStepTwo.setTextColor(ColorItemSelected);
        }
        //Select step 3
        if (step >= 3){
            _cycleStepThree.setCardBackgroundColor(ColorItemSelected);
            _formIconStepThree.setCardBackgroundColor(ColorItemSelected);
            _lineVerticalStepThree.setBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepThree.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepThree.setBackgroundColor(ColorItemSelected);
            _titleStepThree.setTextColor(ColorItemSelected);
        }
    }

    @Override
    public void goToBack() {
        onBackPressed();
    }

    @Override
    public ActivityResultRegistry getActivityResultRegistryForPaymentPurchase() {

        //ActivityResultRegistry activityResultRegistry = registerForActivityResult(ActivityResultRegistry);

        //registerForActivityResult(new )
        //ActivityResultRegistry activityResultRegistry = registerForActivityResult(ActivityRes)
        //ActivityResultRegistry activityResultRegistry = getActivityResultRegistry(ActivityRes)

        return this.getActivityResultRegistry();
    }


    ActivityResultLauncher<Intent> activityResultRegistry = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    Log.d("log", "onActivityResult: for purchase payment");
                }
            }
    );



    @Override
    protected void onDestroy() {
        _paymentPurchaseContractPresenter.onDetach();
        super.onDestroy();
    }
}