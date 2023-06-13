package com.gogCompany.factorsaz.Activities.Export;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

public class ExportActivity extends AppCompatActivity implements IExportContract.ExportView {

    IExportContract.ExportPresenter _exportPresenter;

    Toolbar _toolbar;

    CardView  _formIconStepOne ,
             _formIconStepTwo ,
            _formIconStepThree ,
             _formIconStepFour ,
             _formIconStepFive;
    View _lineHorizontalAStepTow , _lineHorizontalBStepTow,
            _lineHorizontalAStepThree , _lineHorizontalBStepThree ,
            _lineHorizontalAStepFour , _lineHorizontalBStepFour,
            _lineHorizontalAStepFive , _lineHorizontalBStepFive;
    TextView _titleStepOne ,
            _titleStepTwo ,
            _titleStepThree ,
            _titleStepFour,
            _titleStepFive;


    long _factorId=0;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_export);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        _factorId = getIntent().getExtras().getLong("factorId" , 0);
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_exportActivity);
        _toolbar.setTitle(ExportActivity.this.getString(R.string.textView_exportActivity_titlePage));
        setSupportActionBar(_toolbar);

        _formIconStepOne = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepOne);
        _titleStepOne = (TextView) findViewById(R.id.textView_exportActivity_titleStepOne);

        _formIconStepTwo = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepTwo);
        _lineHorizontalAStepTow = (View) findViewById(R.id.view_exportActivity_lineHorizontalAStepTwo);
        _lineHorizontalBStepTow = (View) findViewById(R.id.view_exportActivity_lineHorizontalBStepTwo);
        _titleStepTwo = (TextView) findViewById(R.id.textView_exportActivity_titleStepTwo);

        _formIconStepThree = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepThree);
        _lineHorizontalAStepThree = (View) findViewById(R.id.view_exportActivity_lineHorizontalAStepThree);
        _lineHorizontalBStepThree = (View) findViewById(R.id.view_exportActivity_lineHorizontalBStepThree);
        _titleStepThree = (TextView) findViewById(R.id.textView_exportActivity_titleStepThree);

        _formIconStepFour = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepFour);
        _lineHorizontalAStepFour = (View) findViewById(R.id.view_exportActivity_lineHorizontalAStepFour);
        _lineHorizontalBStepFour = (View) findViewById(R.id.view_exportActivity_lineHorizontalBStepFour);
        _titleStepFour = (TextView) findViewById(R.id.textView_exportActivity_titleStepFour);

        _formIconStepFive = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepFive);
        _lineHorizontalAStepFive = (View) findViewById(R.id.view_exportActivity_lineHorizontalAStepFive);
        _lineHorizontalBStepFive = (View) findViewById(R.id.view_exportActivity_lineHorizontalBStepFive);
        _titleStepFive = (TextView) findViewById(R.id.textView_exportActivity_titleStepFive);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _exportPresenter = new ExportPresenter(ExportActivity.this , this , getSupportFragmentManager() , _factorId);
        _exportPresenter.onAttach(this);
    }

    private void actionPage() {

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
                _exportPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    @Override
    public void cancelExportFactor() {
        onBackPressed();
    }

    @Override
    public void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected) {
        //unSelect step 1
        _formIconStepOne.setCardBackgroundColor(ColorWhite);
        _titleStepOne.setTextColor(ColorItemNotSelected);

        //unSelect step 2
        _formIconStepTwo.setCardBackgroundColor(ColorWhite);
        _lineHorizontalAStepTow.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepTow.setBackgroundColor(ColorItemNotSelected);
        _titleStepTwo.setTextColor(ColorItemNotSelected);

        //unSelect step 3
        _formIconStepThree.setCardBackgroundColor(ColorWhite);
        _lineHorizontalAStepThree.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepThree.setBackgroundColor(ColorItemNotSelected);
        _titleStepThree.setTextColor(ColorItemNotSelected);

        //unSelect step 4
        _formIconStepFour.setCardBackgroundColor(ColorWhite);
        _lineHorizontalAStepFour.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepFour.setBackgroundColor(ColorItemNotSelected);
        _titleStepFour.setTextColor(ColorItemNotSelected);

        //unSelect step 5
        _formIconStepFive.setCardBackgroundColor(ColorWhite);
        _lineHorizontalAStepFive.setBackgroundColor(ColorItemNotSelected);
        _lineHorizontalBStepFive.setBackgroundColor(ColorItemNotSelected);
        _titleStepFive.setTextColor(ColorItemNotSelected);

        //Select step 1
        if (step >= 1){
            _formIconStepOne.setCardBackgroundColor(ColorItemSelected);
            _titleStepOne.setTextColor(ColorItemSelected);
        }
        //Select step 2
        if (step >= 2){
            _formIconStepTwo.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepTow.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepTow.setBackgroundColor(ColorItemSelected);
            _titleStepTwo.setTextColor(ColorItemSelected);
        }
        //Select step 3
        if (step >= 3){
            _formIconStepThree.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepThree.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepThree.setBackgroundColor(ColorItemSelected);
            _titleStepThree.setTextColor(ColorItemSelected);
        }
        //Select step 4
        if (step >= 4){
            _formIconStepFour.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepFour.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepFour.setBackgroundColor(ColorItemSelected);
            _titleStepFour.setTextColor(ColorItemSelected);
        }
        //Select step 5
        if (step >= 5){
            _formIconStepFive.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalAStepFive.setBackgroundColor(ColorItemSelected);
            _lineHorizontalBStepFive.setBackgroundColor(ColorItemSelected);
            _titleStepFive.setTextColor(ColorItemSelected);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        _exportPresenter.onRequestPermissionsResultInFragmentCompleteFactor(requestCode , permissions , grantResults);
    }

    @Override
    public void onBackPressed() {
        if (_exportPresenter.onBackPressed()){
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        _exportPresenter.onDetach();
        super.onDestroy();
    }


}