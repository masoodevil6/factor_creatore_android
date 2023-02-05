package com.gogCompany.factorsaz.Activities.InfoFactor;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

public class InfoFactorActivity extends AppCompatActivity implements IInfoFactorContract.InfoFactorView{

    IInfoFactorContract.InfoFactorPresenter _infoFactorPresenter;
    long _factorId =0;

    Toolbar _toolbar;
    View _btnAddFactor;
    CardView _btnCancelAddFactor;
    Button _btnExportFactor;
    LinearLayout _layoutExportFactor;
    TextView _txtResNum , _nameStore , _phoneStore , _addressStore;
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
        _toolbar = (Toolbar) findViewById(R.id.toolbar_InfoStoreActivity);
        _toolbar.setTitle(InfoFactorActivity.this.getString(R.string.textView_infoFactorActivity_titlePage));
        setSupportActionBar(_toolbar);

        _layoutExportFactor = (LinearLayout) findViewById(R.id.linearLayout_infoFactorActivity_layoutExportFactor);
        _txtResNum = (TextView) findViewById(R.id.textView_infoFactorActivity_txtResNum);
        _btnExportFactor = (Button) findViewById(R.id.button_infoFactorActivity_btnExportFactor);

        _spinnerSelectStore = (Spinner) findViewById(R.id.spinner_infoFactorActivity_spinnerSelectStore);
        _nameStore = (TextView) findViewById(R.id.textView_infoFactorActivity_nameStore);
        _phoneStore = (TextView) findViewById(R.id.textView_infoFactorActivity_phoneStore);
        _addressStore = (TextView) findViewById(R.id.textView_infoFactorActivity_addressStore);

        _nameCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_nameCustomer);
        _phoneCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_phoneCustomer);
        _addressCustomer = (EditText) findViewById(R.id.editText_infoFactorActivity_addressCustomer);

        _description = (EditText) findViewById(R.id.editText_infoFactorActivity_description);

        _listProducts = (RecyclerView) findViewById(R.id.recyclerView_InfoStoreActivity_listProducts);

        _btnAddFactor = (View) findViewById(R.id.button_InfoStoreActivity_btnAddFactor);
        _btnCancelAddFactor = (CardView) findViewById(R.id.button_InfoStoreActivity_btnCancelAddFactor);
    }


    private void actionPage() {
        if (_factorId == 0){
            _layoutExportFactor.setVisibility(View.GONE);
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

    @Override
    protected void onDestroy() {
        _infoFactorPresenter.onDetach();
        super.onDestroy();
    }
}