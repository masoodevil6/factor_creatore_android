package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.gogCompany.factorsaz.R;

public class PurchasePanelActivity extends AppCompatActivity implements IPurchasePanelContract.PurchasePanelView {

    IPurchasePanelContract.PurchasePanelPresenter _purchasePanelPresenter;


    String _purchaseResNum;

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
        }
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _purchasePanelPresenter = new PurchasePanelPresenter(_purchaseResNum , PurchasePanelActivity.this , this , getSupportFragmentManager());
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