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

public class ExportActivity extends AppCompatActivity implements IExportContract.ExportView , View.OnClickListener {

    IExportContract.ExportPresenter _exportPresenter;

    Toolbar _toolbar;

    CardView _cycleStepOne , _formIconStepOne ,
            _cycleStepTwo , _formIconStepTwo ,
            _cycleStepThree , _formIconStepThree ,
            _cycleStepFour , _formIconStepFour;
    View _lineHorizontalStepOne ,
            _lineHorizontalStepTwo ,_lineVerticalStepTow ,
            _lineHorizontalStepThree , _lineVerticalStepThree ,
            _lineHorizontalStepFour ,_lineVerticalStepFour;
    TextView _titleStepOne ,
            _titleStepTwo ,
            _titleStepThree ,
            _titleStepFour;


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

        _cycleStepOne = (CardView) findViewById(R.id.cardView__exportActivity_cycleStepOne);
        _formIconStepOne = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepOne);
        _lineHorizontalStepOne = (View) findViewById(R.id.view_exportActivity_lineHorizontalStepOne);
        _titleStepOne = (TextView) findViewById(R.id.textView_exportActivity_titleStepOne);

        _cycleStepTwo = (CardView) findViewById(R.id.cardView__exportActivity_cycleStepTwo);
        _formIconStepTwo = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepTwo);
        _lineHorizontalStepTwo = (View) findViewById(R.id.view_exportActivity_lineHorizontalStepTwo);
        _lineVerticalStepTow = (View) findViewById(R.id.view_exportActivity_lineVerticalStepTow);
        _titleStepTwo = (TextView) findViewById(R.id.textView_exportActivity_titleStepTwo);

        _cycleStepThree = (CardView) findViewById(R.id.cardView__exportActivity_cycleStepThree);
        _formIconStepThree = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepThree);
        _lineHorizontalStepThree = (View) findViewById(R.id.view_exportActivity_lineHorizontalStepThree);
        _lineVerticalStepThree = (View) findViewById(R.id.view_exportActivity_lineVerticalStepThree);
        _titleStepThree = (TextView) findViewById(R.id.textView_exportActivity_titleStepThree);

        _cycleStepFour = (CardView) findViewById(R.id.cardView__exportActivity_cycleStepFour);
        _formIconStepFour = (CardView) findViewById(R.id.cardView_exportActivity_formIconStepFour);
        _lineHorizontalStepFour = (View) findViewById(R.id.view_exportActivity_lineHorizontalStepFour);
        _lineVerticalStepFour = (View) findViewById(R.id.view_exportActivity_lineVerticalStepFour);
        _titleStepFour = (TextView) findViewById(R.id.textView_exportActivity_titleStepFour);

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
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            /*case R.id.linearLayout_HomeActivity_itemTabOfflineFactor:

                break;*/
        }
    }

    @Override
    public void cancelExportFactor() {
        onBackPressed();
    }

    @Override
    public void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected) {
        //unSelect step 1
        _cycleStepOne.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepOne.setCardBackgroundColor(ColorWhite);
        _lineHorizontalStepOne.setBackgroundColor(ColorItemNotSelected);
        _titleStepOne.setTextColor(ColorItemNotSelected);

        //unSelect step 2
        _cycleStepTwo.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepTwo.setCardBackgroundColor(ColorWhite);
        _lineHorizontalStepTwo.setBackgroundColor(ColorItemNotSelected);
        _lineVerticalStepTow.setBackgroundColor(ColorItemNotSelected);
        _titleStepTwo.setTextColor(ColorItemNotSelected);

        //unSelect step 3
        _cycleStepThree.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepThree.setCardBackgroundColor(ColorWhite);
        _lineHorizontalStepThree.setBackgroundColor(ColorItemNotSelected);
        _lineVerticalStepThree.setBackgroundColor(ColorItemNotSelected);
        _titleStepThree.setTextColor(ColorItemNotSelected);

        //unSelect step 4
        _cycleStepFour.setCardBackgroundColor(ColorItemNotSelected);
        _formIconStepFour.setCardBackgroundColor(ColorWhite);
        _lineHorizontalStepFour.setBackgroundColor(ColorItemNotSelected);
        _lineVerticalStepFour.setBackgroundColor(ColorItemNotSelected);
        _titleStepFour.setTextColor(ColorItemNotSelected);

        //Select step 1
        if (step >= 1){
            _cycleStepOne.setCardBackgroundColor(ColorItemSelected);
            _formIconStepOne.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalStepOne.setBackgroundColor(ColorItemSelected);
            _titleStepOne.setTextColor(ColorItemSelected);
        }
        //Select step 2
        if (step >= 2){
            _cycleStepTwo.setCardBackgroundColor(ColorItemSelected);
            _formIconStepTwo.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalStepTwo.setBackgroundColor(ColorItemSelected);
            _lineVerticalStepTow.setBackgroundColor(ColorItemSelected);
            _titleStepTwo.setTextColor(ColorItemSelected);
        }
        //Select step 3
        if (step >= 3){
            _cycleStepThree.setCardBackgroundColor(ColorItemSelected);
            _formIconStepThree.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalStepThree.setBackgroundColor(ColorItemSelected);
            _lineVerticalStepThree.setBackgroundColor(ColorItemSelected);
            _titleStepThree.setTextColor(ColorItemSelected);
        }
        //Select step 4
        if (step >= 4){
            _cycleStepFour.setCardBackgroundColor(ColorItemSelected);
            _formIconStepFour.setCardBackgroundColor(ColorItemSelected);
            _lineHorizontalStepFour.setBackgroundColor(ColorItemSelected);
            _lineVerticalStepFour.setBackgroundColor(ColorItemSelected);
            _titleStepFour.setTextColor(ColorItemSelected);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        _exportPresenter.onRequestPermissionsResultInFragmentCompleteFactor(requestCode , permissions , grantResults);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        _exportPresenter.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        _exportPresenter.onDetach();
        super.onDestroy();
    }


}