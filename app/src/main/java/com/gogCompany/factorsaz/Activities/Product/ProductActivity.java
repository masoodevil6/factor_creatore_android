package com.gogCompany.factorsaz.Activities.Product;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.InfoFactor.InfoFactorActivity;
import com.gogCompany.factorsaz.Activities.Splash.SplashActivity;
import com.gogCompany.factorsaz.Activities.Splash.SplashPresenter;
import com.gogCompany.factorsaz.R;

import Room.Models.FactorProductModel;

public class ProductActivity extends AppCompatActivity
        implements IProductContract.ProductView , TextWatcher{

    IProductContract.ProductPresenter _productPresenter;

    Toolbar _toolbar;
    View _btnAddProduct;
    RelativeLayout _btnCancelAddProduct;
    CardView _btnAddUnit;
    Spinner _spinnerSelectUnit;
    EditText _nameProduct , _numProduct , _onePriceProduct , _offPriceProduct;
    TextView _txtNumAndUnitProduct , _txtOnePriceProduct , _txtOffPriceProduct , _txtTotalPriceProduct;

    FactorProductModel _productModel = new FactorProductModel();
    long _productKey = -1;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        getIntents();
        castViews();
        actionPage();
        preparationMVP();

    }

    private void getIntents() {
        _productModel = (FactorProductModel) getIntent().getSerializableExtra("productModel");
        _productKey = getIntent().getExtras().getLong("productKey" , 0);
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_productActivity);
        _toolbar.setTitle(ProductActivity.this.getString(R.string.textView_productActivity_titlePage));
        setSupportActionBar(_toolbar);

        _nameProduct = (EditText) findViewById(R.id.editText_infoFactorActivity_nameProduct);
        _numProduct = (EditText) findViewById(R.id.editText_infoFactorActivity_numProduct);
        _onePriceProduct = (EditText) findViewById(R.id.editText_infoFactorActivity_onePriceProduct);
        _offPriceProduct = (EditText) findViewById(R.id.editText_infoFactorActivity_offPriceProduct);

        _txtNumAndUnitProduct = (TextView) findViewById(R.id.textView_productActivity_txtNumAndUnitProduct);
        _txtOnePriceProduct = (TextView) findViewById(R.id.textView_productActivity_txtOnePriceProduct);
        _txtOffPriceProduct = (TextView) findViewById(R.id.textView_productActivity_txtOffPriceProduct);
        _txtTotalPriceProduct = (TextView) findViewById(R.id.textView_productActivity_txtTotalPriceProduct);

        _spinnerSelectUnit = (Spinner) findViewById(R.id.spinner_productActivity_spinnerSelectUnit);
        _btnAddUnit = (CardView) findViewById(R.id.cardView_productActivity_btnAddUnit);

        _btnAddProduct = (View) findViewById(R.id.button_productActivity_btnAddFactor);
        _btnCancelAddProduct = (RelativeLayout) findViewById(R.id.relativeLayout_productActivity_btnCancelAddFactor);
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
                _productPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _productPresenter = new ProductPresenter(ProductActivity.this , this , _btnAddProduct , _productModel , _productKey);
        _productPresenter.onAttach(this);
    }

    private void actionPage() {
        _spinnerSelectUnit.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                _productPresenter.OnChangeTextUnitProduct(
                        getDoubleValueNumProduct(),
                        parent.getItemAtPosition(position).toString()
                );
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        _numProduct.addTextChangedListener(this);
        _onePriceProduct.addTextChangedListener(this);
        _offPriceProduct.addTextChangedListener(this);

        _btnAddUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _productPresenter.onGoToAddUnitFroResult();
            }
        });

        _btnCancelAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _productPresenter.getResultInfoUnitActivity(requestCode , resultCode);
    }


    @Override
    public void onGetListUnitClient(ArrayAdapter<String> arrayAdapter) {
        _spinnerSelectUnit.setAdapter(arrayAdapter);
    }

    @Override
    public void OnGetDefaultValueProduct(String productName, double Num, String onePrice, String offPrice) {
        _nameProduct.setText(productName);
        _numProduct.setText(String.valueOf(Num));
        _onePriceProduct.setText(onePrice);
        _offPriceProduct.setText(offPrice);
    }

    @Override
    public void OnGetTextNumAndUnit(String result) {
        _txtNumAndUnitProduct.setText(result);
   }

    @Override
    public void OnGetTextOnePriceProduct(String result) {
        _txtOnePriceProduct.setText(result);
    }

    @Override
    public void OnGetTextOffPriceProduct(String result) {
        _txtOffPriceProduct.setText(result);
    }

    @Override
    public void OnGetTextTotalPriceProduct(String result) {
        _txtTotalPriceProduct.setText(result);
    }


    @Override
    public void OnRequestFinishDataProduct() {
        _productPresenter.OnFinishAllDataProduct(
                _nameProduct.getText().toString() ,
                getDoubleValueNumProduct(),
                _spinnerSelectUnit.getSelectedItem() != null ?  _spinnerSelectUnit.getSelectedItem().toString() : "",
                !_onePriceProduct.getText().toString().equals("")  ?  Long.parseLong(_onePriceProduct.getText().toString()) : 0,
                !_offPriceProduct.getText().toString().equals("") ?  Long.parseLong(_offPriceProduct.getText().toString()) : 0
        );
    }



    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }
    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        _productPresenter.OnChangeTextNumOrOneOrOffOrTotalProduct(
                getDoubleValueNumProduct(),
                _spinnerSelectUnit.getSelectedItem() != null ?  _spinnerSelectUnit.getSelectedItem().toString() : "",
                !_onePriceProduct.getText().toString().equals("")  ?  Long.parseLong(_onePriceProduct.getText().toString()) : 0,
                !_offPriceProduct.getText().toString().equals("")  ?  Long.parseLong(_offPriceProduct.getText().toString()) : 0
        );

    }
    @Override
    public void afterTextChanged(Editable s) {

    }


    @Override
    protected void onDestroy() {
        _productPresenter.onDetach();
        super.onDestroy();
    }


    //// ========================
    private double getDoubleValueNumProduct(){
        String num = _numProduct.getText().toString();
        Double numDouble = 0d;
        if (num.equals(".")){
            numDouble = 0.0d;
        }
        else{
            numDouble = !num.equals("") ?  Double.parseDouble(num) : 0;
        }
        return numDouble;
    }
}