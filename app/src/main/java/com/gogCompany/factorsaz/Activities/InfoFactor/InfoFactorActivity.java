package com.gogCompany.factorsaz.Activities.InfoFactor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInFactor;

import Public.Variables;
import Room.Models.UserStoreModel;

public class InfoFactorActivity extends AppCompatActivity implements IInfoFactorContract.InfoFactorView{

    IInfoFactorContract.InfoFactorPresenter _infoFactorPresenter;
    long _factorId =0;

    Toolbar _toolbar;
    View _btnAddFactor;
    RelativeLayout _btnAddProduct , _btnCancelAddFactor;
    CardView _btnAddStore;
    Button _btnExportFactor;
    LinearLayout _layoutExportFactor;
    TextView _txtResNum , _nameStore , _phoneStore , _addressStore , _totalPriceProduct;
    Spinner _spinnerSelectStore;
    EditText _nameCustomer , _phoneCustomer , _addressCustomer , _description;
    RecyclerView _listProducts;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_factor);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }


    private void getIntents() {
        _factorId = getIntent().getExtras().getLong("factorId" , 0);
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoFactorActivity);
        _toolbar.setTitle(InfoFactorActivity.this.getString(R.string.textView_infoFactorActivity_titlePage));
        setSupportActionBar(_toolbar);

        _layoutExportFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_layoutExportFactor);
        _txtResNum = (TextView) findViewById(R.id.textView_infoFactorActivity_txtResNum);
        _btnExportFactor = (Button) findViewById(R.id.button_infoFactorActivity_btnExportFactor);

        _spinnerSelectStore = (Spinner) findViewById(R.id.spinner_infoFactorActivity_spinnerSelectStore);
        _btnAddStore = (CardView) findViewById(R.id.cardView_infoFactorActivity_btnAddStore);
        _nameStore = (TextView) findViewById(R.id.textView_infoFactorActivity_nameStore);
        _phoneStore = (TextView) findViewById(R.id.textView_infoFactorActivity_phoneStore);
        _addressStore = (TextView) findViewById(R.id.textView_infoFactorActivity_addressStore);

        _nameCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_nameCustomer);
        _phoneCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_phoneCustomer);
        _addressCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_addressCustomer);

        _description = (EditText) findViewById(R.id.editText_infoFactorActivity_description);

        _btnAddProduct = (RelativeLayout) findViewById(R.id.relativeLayout_infoFactorActivity_btnAddProduct);
        _listProducts = (RecyclerView) findViewById(R.id.recyclerView_infoFactorActivity_listProducts);
        _totalPriceProduct = (TextView) findViewById(R.id.textView_footerCustomLayout_totalPriceProduct);

        _btnAddFactor = (View) findViewById(R.id.button_infoFactorActivity_btnAddFactor);
        _btnCancelAddFactor = (RelativeLayout) findViewById(R.id.relativeLayout_infoFactorActivity_btnCancelAddFactor);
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



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoFactorPresenter = new InfoFactorPresenter(InfoFactorActivity.this , this , _factorId , _btnAddFactor);
        _infoFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        if (_factorId == 0){
            _layoutExportFactor.setVisibility(View.GONE);
        }

        _spinnerSelectStore.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                _infoFactorPresenter.onGetTitleStoreSelected(parent.getItemAtPosition(position).toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        _btnAddStore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _infoFactorPresenter.onGoToAddStoreFroResult();
            }
        });

        _btnAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _infoFactorPresenter.onGoToAddProductActivity();
            }
        });

        _btnCancelAddFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    @Override
    public void onGetInfoFactorSelected(String customerName, String customerPhone, String customerAddress, String description) {
        _nameCustomer.setText(customerName);
        _phoneCustomer.setText(customerPhone);
        _addressCustomer.setText(customerAddress);
        _description.setText(description);
    }

    @Override
    public void onGetListStoreClient(ArrayAdapter<String> arrayAdapter) {
        _spinnerSelectStore.setAdapter(arrayAdapter);
    }

    @Override
    public void onGetInfoStoreSelected(String storeName, String StorePhone, String StoreAddress) {
        _nameStore.setText(storeName);
        _phoneStore.setText(StorePhone);
        _addressStore.setText(StoreAddress);
    }

    @Override
    public void onGetListStores(RecyclerViewItemProductsInFactor recyclerViewItemProductsInFactor, LinearLayoutManager linearLayoutManager) {
        _listProducts.setLayoutManager(linearLayoutManager);
        _listProducts.setAdapter(recyclerViewItemProductsInFactor);
    }

    @Override
    public void onGetTotalPriceProduct(String totalPrice) {
        _totalPriceProduct.setText(totalPrice);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _infoFactorPresenter.getResultInfoStoreActivity(requestCode , resultCode);
        _infoFactorPresenter.getResultInfoProductActivity(requestCode , resultCode , data);
    }

    @Override
    public void onRequestFactorAndProducts() {
        _infoFactorPresenter.onInsertFactorAndProducts(
                _spinnerSelectStore.getSelectedItem().toString() ,
                _nameCustomer.getText().toString() ,
                _phoneCustomer.getText().toString() ,
                _addressCustomer.getText().toString() ,
                _description.getText().toString()
        );
    }

    @Override
    protected void onDestroy() {
        _infoFactorPresenter.onDetach();
        super.onDestroy();
    }

}