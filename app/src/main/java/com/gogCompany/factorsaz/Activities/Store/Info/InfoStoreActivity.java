package com.gogCompany.factorsaz.Activities.Store.Info;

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
import android.widget.EditText;
import android.widget.RelativeLayout;

import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitActivity;
import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitPresenter;
import com.gogCompany.factorsaz.R;

public class InfoStoreActivity extends AppCompatActivity implements IInfoStoreContract.InfoStoreView {

    IInfoStoreContract.InfoStorePresenter _infoStorePresenter;
    long _storeId = 0;

    Toolbar _toolbar;
    View _btnSubmitInfoStore;
    EditText _nameStore , _phoneStore , _addressStore;
    RelativeLayout _btnCancelAddStore;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_store);

        getIntents();
        castViews();
        preparationMVP();
        pageAction();
    }


    private void getIntents() {
        _storeId = getIntent().getExtras().getLong("storeId" , 0);
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoStoreActivity);
        _toolbar.setTitle(InfoStoreActivity.this.getString(R.string.textView_StoreActivity_titlePage));
        setSupportActionBar(_toolbar);

        _btnSubmitInfoStore = (View) findViewById(R.id.button_infoStoreActivity_btnSubmitInfoStore);
        _nameStore = (EditText) findViewById(R.id.editText_infoStoreActivity_nameStore);
        _phoneStore = (EditText) findViewById(R.id.editText_infoStoreActivity_phoneStore);
        _addressStore = (EditText) findViewById(R.id.editText_infoStoreActivity_addressStore);

        _btnCancelAddStore = (RelativeLayout) findViewById(R.id.relativeLayout_infoStoreActivity_btnCancelAddStore);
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
                _infoStorePresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoStorePresenter = new InfoStorePresenter(InfoStoreActivity.this , this , _storeId , _btnSubmitInfoStore);
        _infoStorePresenter.onAttach(this);
    }

    private void pageAction() {
        _btnCancelAddStore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    @Override
    public void onGetInfoStoreSelected(String storeName, String storePhone, String storeAddress) {
        _nameStore.setText(storeName);
        _phoneStore.setText(storePhone);
        _addressStore.setText(storeAddress);
    }

    @Override
    public void onClickSubmitDataStore() {
        _infoStorePresenter.submitInfoStore(_nameStore.getText().toString() , _phoneStore.getText().toString() , _addressStore.getText().toString());
    }


    @Override
    protected void onDestroy() {
        _infoStorePresenter.onDetach();
        super.onDestroy();
    }
}