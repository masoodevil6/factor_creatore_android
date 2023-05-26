package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.gogCompany.factorsaz.R;

public class PurchasePanelActivity extends AppCompatActivity implements IPurchasePanelContract.PurchasePanelView {

    IPurchasePanelContract.PurchasePanelPresenter _purchasePanelPresenter;


    String _purchaseResNum;
    boolean _existBackStack = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_purchase_panel);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("purchaseResNum")){
                _purchaseResNum = extras.getString("purchaseResNum" , "");
            }
            if (extras.containsKey("existBackStack")){
                _existBackStack = extras.getBoolean("existBackStack" , true);
            }
        }
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _purchasePanelPresenter = new PurchasePanelPresenter(_purchaseResNum , _existBackStack , PurchasePanelActivity.this , this , getSupportFragmentManager());
        _purchasePanelPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onDestroy() {
        _purchasePanelPresenter.onDetach();
        super.onDestroy();
    }


}