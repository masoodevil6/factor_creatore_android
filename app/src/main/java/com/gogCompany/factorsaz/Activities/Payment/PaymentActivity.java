package com.gogCompany.factorsaz.Activities.Payment;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.Activities.Home.HomeActivity;
import com.gogCompany.factorsaz.R;

public class PaymentActivity extends AppCompatActivity implements IPaymentContract.PaymentContractView , View.OnClickListener{

    IPaymentContract.PaymentContractPresenter _paymentContractPresenter;

    Toolbar _toolbar;

    CardView _cycleStepOne , _formIconStepOne ,
            _cycleStepTwo , _formIconStepTwo ;
    View _lineVerticalStepOne,
            _lineVerticalStepTwo, _lineHorizontalAStepTwo , _lineHorizontalBStepTwo;
    TextView _titleStepOne ,
            _titleStepTwo ;

    String resNum = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        final Uri data = getIntent().getData();
        if (data != null){
            resNum = data.getQueryParameter("resNum");
        }
    }


    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_paymentActivity);
        _toolbar.setTitle(PaymentActivity.this.getString(R.string.textView_paymentActivity_titlePage));
        setSupportActionBar(_toolbar);

        _cycleStepOne = (CardView) findViewById(R.id.cardView_paymentActivity_cycleStepOne);
        _formIconStepOne = (CardView) findViewById(R.id.cardView_paymentActivity_formIconStepOne);
        _lineVerticalStepOne = (View) findViewById(R.id.view_paymentActivity_lineVerticalStepOne);
        _titleStepOne = (TextView) findViewById(R.id.textView_paymentActivity_titleStepOne);

        _cycleStepTwo = (CardView) findViewById(R.id.cardView_paymentActivity_cycleStepTwo);
        _formIconStepTwo = (CardView) findViewById(R.id.cardView_paymentActivity_formIconStepTwo);
        _lineHorizontalAStepTwo = (View) findViewById(R.id.view_paymentActivity_lineHorizontalAStepTwo);
        _lineHorizontalBStepTwo = (View) findViewById(R.id.view_paymentActivity_lineHorizontalBStepTwo);
        _lineVerticalStepTwo = (View) findViewById(R.id.view_paymentActivity_lineVerticalStepTwo);
        _titleStepTwo = (TextView) findViewById(R.id.textView_paymentActivity_titleStepTwo);
    }

    private void preparationMVP() {
        _paymentContractPresenter = new PaymentPresenter(resNum , PaymentActivity.this , this , getSupportFragmentManager());
        _paymentContractPresenter.onAttach(this);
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
                _paymentContractPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }



    private void actionPage() {

    }


    @Override
    public void onClick(View v) {
        /*int itemId = v.getId();
        switch (itemId){

        }*/
    }


    @Override
    public void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected) {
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
    }






    @Override
    protected void onDestroy() {
        _paymentContractPresenter.onDetach();
        super.onDestroy();
    }


}