package com.gogCompany.factorsaz.Activities.Unit.Info;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;

import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitActivity;
import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitPresenter;
import com.gogCompany.factorsaz.R;

public class InfoUnitActivity extends AppCompatActivity implements IInfoUnitContract.InfoUnitView{

    IInfoUnitContract.InfoUnitPresenter _infoUnitPresenter;
    long _unitId = 0;

    Toolbar _toolbar;
    View _btnSubmitInfoUnit;
    EditText _titleUnit;
    RelativeLayout _btnCancelAddUnit;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_unit);

        getIntents();
        castViews();
        preparationMVP();
        pageAction();
    }

    private void getIntents() {
        _unitId = getIntent().getExtras().getLong("unitId" , 0);
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoUnitActivity);
        _toolbar.setTitle(InfoUnitActivity.this.getString(R.string.textView_unitActivity_titlePage));
        setSupportActionBar(_toolbar);

        _btnSubmitInfoUnit = (View) findViewById(R.id.button_infoUnitActivity_btnSubmitInfoUnit);
        _titleUnit = (EditText) findViewById(R.id.editText_infoUnitActivity_titleUnit);

        _btnCancelAddUnit = (RelativeLayout) findViewById(R.id.relativeLayout_infoUnitActivity_btnCancelAddUnit);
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
                _infoUnitPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoUnitPresenter = new InfoUnitPresenter(InfoUnitActivity.this , this , _unitId , _btnSubmitInfoUnit);
        _infoUnitPresenter.onAttach(this);
    }

    private void pageAction() {
        _btnCancelAddUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }



    @Override
    public void onGetInfoUnitSelected(String unitTitle) {
        _titleUnit.setText(unitTitle);
    }

    @Override
    public void onClickSubmitDataUnit() {
        _infoUnitPresenter.submitInfoUnit(_titleUnit.getText().toString());
    }




    @Override
    protected void onDestroy() {
        _infoUnitPresenter.onDetach();
        super.onDestroy();
    }

}