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
import android.graphics.drawable.Drawable;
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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInFactor;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import Public.Variables;
import Room.Models.UserStoreModel;

public class InfoFactorActivity extends AppCompatActivity implements IInfoFactorContract.InfoFactorView  , View.OnClickListener
{

    IInfoFactorContract.InfoFactorPresenter _infoFactorPresenter;
    long _factorId =0;
    long _formId =0;


    Toolbar _toolbar;
    View _btnAddFactor , _btnCancelAddFactor;
    CardView _btnAddStore , _btnAddProduct;
    FloatingActionButton _btnExportFactor , _formBtnExportFactor;

    LinearLayout _layoutExportFactor ,
            _itemTabStoreFactor , _formStore ,
            _itemTabCustomerFactor , _formCustomer ,
            _itemTabDescriptionFactor , _formDescription ,
            _itemTabProductsFactor , _formProducts;
    ImageView _iconItemTabStoreFactor ,
            _iconItemTabCustomerFactor ,
            _iconItemTabDescriptionFactor ,
            _iconItemTabProductsFactor;
    TextView _titleItemTabStoreFactor ,
            _titleItemTabCustomerFactor ,
            _titleItemTabDescriptionFactor ,
            _titleItemTabProductsFactor;

    TextView _txtResNum , _nameStore , _phoneStore , _addressStore , _totalPriceProduct;
    Spinner _spinnerSelectStore;
    EditText _nameCustomer , _phoneCustomer , _addressCustomer , _description;
    RecyclerView _listProducts;


    FrameLayout _layoutNotExistProduct;
    Button _btnGoToAddProduct;
    LinearLayout _layoutListProducts;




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
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("formId")){
                _formId = extras.getLong("formId" , 0);
            }
            _factorId = extras.getLong("factorId" , 0);
        }
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoFactorActivity);
        _toolbar.setTitle(InfoFactorActivity.this.getString(R.string.textView_infoFactorActivity_titlePage));
        setSupportActionBar(_toolbar);


        _btnAddFactor = (View) findViewById(R.id.button_infoFactorActivity_btnAddFactor);
        _btnCancelAddFactor = (View) findViewById(R.id.button_infoFactorActivity_btnCancelAddFactor);


        _layoutExportFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_layoutExportFactor);
        _txtResNum = (TextView) findViewById(R.id.textView_infoFactorActivity_txtResNum);
        _btnExportFactor = (FloatingActionButton) findViewById(R.id.button_infoFactorActivity_btnExportFactor);
        _formBtnExportFactor = (FloatingActionButton) findViewById(R.id.button_infoFactorActivity_formBtnExportFactor);


        // ---------------------
        // tab One
        //----------------------
        _itemTabStoreFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_itemTabStoreFactor);
        _iconItemTabStoreFactor =(ImageView) findViewById(R.id.imageView_infoFactorActivity_iconItemTabStoreFactor);
        _titleItemTabStoreFactor =(TextView) findViewById(R.id.textView_infoFactorActivity_titleItemTabStoreFactor);
        _formStore = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_formStore);

        _spinnerSelectStore = (Spinner) findViewById(R.id.spinner_infoFactorActivity_spinnerSelectStore);
        _btnAddStore = (CardView) findViewById(R.id.cardView_infoFactorActivity_btnAddStore);
        _nameStore = (TextView) findViewById(R.id.textView_infoFactorActivity_nameStore);
        _phoneStore = (TextView) findViewById(R.id.textView_infoFactorActivity_phoneStore);
        _addressStore = (TextView) findViewById(R.id.textView_infoFactorActivity_addressStore);


        // ---------------------
        // tab Two
        //----------------------
        _itemTabCustomerFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_itemTabCustomerFactor);
        _iconItemTabCustomerFactor = (ImageView) findViewById(R.id.imageView_infoFactorActivity_iconItemTabCustomerFactor);
        _titleItemTabCustomerFactor = (TextView) findViewById(R.id.textView_infoFactorActivity_titleItemTabCustomerFactor);
        _formCustomer = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_formCustomer);

        _nameCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_nameCustomer);
        _phoneCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_phoneCustomer);
        _addressCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_addressCustomer);


        // ---------------------
        // tab three
        //----------------------
        _itemTabDescriptionFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_itemTabDescriptionFactor);
        _iconItemTabDescriptionFactor = (ImageView) findViewById(R.id.imageView_infoFactorActivity_iconItemTabDescriptionFactor);
        _titleItemTabDescriptionFactor = (TextView) findViewById(R.id.textView_infoFactorActivity_titleItemTabDescriptionFactor);
        _formDescription = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_formDescription);

        _description = (EditText) findViewById(R.id.editText_infoFactorActivity_description);


        // ---------------------
        // tab four
        //----------------------
        _itemTabProductsFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_itemTabProductsFactor);
        _iconItemTabProductsFactor = (ImageView) findViewById(R.id.imageView_infoFactorActivity_iconItemTabProductsFactor);
        _titleItemTabProductsFactor = (TextView) findViewById(R.id.textView_infoFactorActivity_titleItemTabProductsFactor);
        _formProducts = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_formProducts);

        _btnAddProduct = (CardView) findViewById(R.id.cardView_infoFactorActivity_formBtnAddProduct);
        _listProducts = (RecyclerView) findViewById(R.id.recyclerView_infoFactorActivity_listProducts);
        _totalPriceProduct = (TextView) findViewById(R.id.textView_footerCustomLayout_totalPriceProduct);

        _layoutNotExistProduct = (FrameLayout) findViewById(R.id.frameLayout_infoFactorActivity_layoutNotExistProduct);
        _btnGoToAddProduct = (Button) findViewById(R.id.button_infoFactorActivity_btnGoToAddProduct);
        _layoutListProducts = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_layoutListProducts);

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
                _infoFactorPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoFactorPresenter = new InfoFactorPresenter(InfoFactorActivity.this , this , _factorId  , _formId, _btnAddFactor);
        _infoFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        if (_factorId == 0){
            _layoutExportFactor.setVisibility(View.GONE);
            _btnExportFactor.setVisibility(View.GONE);
            _formBtnExportFactor.setVisibility(View.GONE);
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


        _itemTabStoreFactor.setOnClickListener(this);
        _itemTabCustomerFactor.setOnClickListener(this);
        _itemTabDescriptionFactor.setOnClickListener(this);
        _itemTabProductsFactor.setOnClickListener(this);

        _btnCancelAddFactor.setOnClickListener(this);
        _btnAddProduct.setOnClickListener(this);
        _btnAddStore.setOnClickListener(this);
        _btnExportFactor.setOnClickListener(this);

        _btnGoToAddProduct.setOnClickListener(this);

        _infoFactorPresenter.selectedTab(Variables.tabOneInfoFactor);
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {


        int itemId = v.getId();
        switch (itemId){

            case R.id.linearLayout_infoFactorActivity_itemTabStoreFactor:
                _infoFactorPresenter.selectedTab(Variables.tabOneInfoFactor);
                break;
            case R.id.linearLayout_infoFactorActivity_itemTabCustomerFactor:
                _infoFactorPresenter.selectedTab(Variables.tabTwoInfoFactor);
                break;
            case R.id.linearLayout_infoFactorActivity_itemTabDescriptionFactor:
                _infoFactorPresenter.selectedTab(Variables.tabThreeInfoFactor);
                break;
            case R.id.linearLayout_infoFactorActivity_itemTabProductsFactor:
                _infoFactorPresenter.selectedTab(Variables.tabFourInfoFactor);
                break;



            case R.id.button_infoFactorActivity_btnCancelAddFactor:
                onBackPressed();
                break;
            case R.id.cardView_infoFactorActivity_formBtnAddProduct:
                _infoFactorPresenter.onGoToAddProductActivity();
                break;
            case R.id.button_infoFactorActivity_btnGoToAddProduct:
                _infoFactorPresenter.onGoToAddProductActivity();
                break;
            case R.id.cardView_infoFactorActivity_btnAddStore:
                _infoFactorPresenter.onGoToAddStoreFroResult();
                break;
            case R.id.button_infoFactorActivity_btnExportFactor:
                _infoFactorPresenter.gotoExportFactorActivity();
                break;
        }
    }



    @Override
    public void getDataItemTabInfoFactor(String tabName, int ColorItemNotSelected, int ColorItemSelected) {

        _formStore.setVisibility(View.GONE);
        _formCustomer.setVisibility(View.GONE);
        _formDescription.setVisibility(View.GONE);
        _formProducts.setVisibility(View.GONE);

        _iconItemTabStoreFactor.setColorFilter(ColorItemNotSelected);
        _iconItemTabCustomerFactor.setColorFilter(ColorItemNotSelected);
        _iconItemTabDescriptionFactor.setColorFilter(ColorItemNotSelected);
        _iconItemTabProductsFactor.setColorFilter(ColorItemNotSelected);

        _titleItemTabStoreFactor.setTextColor(ColorItemNotSelected);
        _titleItemTabCustomerFactor.setTextColor(ColorItemNotSelected);
        _titleItemTabDescriptionFactor.setTextColor(ColorItemNotSelected);
        _titleItemTabProductsFactor.setTextColor(ColorItemNotSelected);

        switch (tabName){
            case Variables.tabOneInfoFactor:
                _titleItemTabStoreFactor.setTextColor(ColorItemSelected);
                _iconItemTabStoreFactor.setColorFilter(ColorItemSelected);
                _formStore.setVisibility(View.VISIBLE);
                break;
            case Variables.tabTwoInfoFactor:
                _titleItemTabCustomerFactor.setTextColor(ColorItemSelected);
                _iconItemTabCustomerFactor.setColorFilter(ColorItemSelected);
                _formCustomer.setVisibility(View.VISIBLE);
                break;
            case Variables.tabThreeInfoFactor:
                _titleItemTabDescriptionFactor.setTextColor(ColorItemSelected);
                _iconItemTabDescriptionFactor.setColorFilter(ColorItemSelected);
                _formDescription.setVisibility(View.VISIBLE);
                break;
            case Variables.tabFourInfoFactor:
                _titleItemTabProductsFactor.setTextColor(ColorItemSelected);
                _iconItemTabProductsFactor.setColorFilter(ColorItemSelected);
                _formProducts.setVisibility(View.VISIBLE);
                break;
        }

    }





    @Override
    public void onGetInfoFactorSelected(String resNum ,String customerName, String customerPhone, String customerAddress, String description) {
        _txtResNum.setText(resNum);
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
    public void onGetListProducts(boolean existProduct , RecyclerViewItemProductsInFactor recyclerViewItemProductsInFactor, LinearLayoutManager linearLayoutManager) {
        if (existProduct){
            _layoutNotExistProduct.setVisibility(View.GONE);
            _layoutListProducts.setVisibility(View.VISIBLE);
        }
        else {
            _layoutNotExistProduct.setVisibility(View.VISIBLE);
            _layoutListProducts.setVisibility(View.GONE);
        }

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
                _spinnerSelectStore.getSelectedItem() != null ?  _spinnerSelectStore.getSelectedItem().toString() : "",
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