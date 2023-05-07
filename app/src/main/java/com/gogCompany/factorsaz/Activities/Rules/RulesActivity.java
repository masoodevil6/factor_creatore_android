package com.gogCompany.factorsaz.Activities.Rules;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.gogCompany.factorsaz.Activities.Product.ProductActivity;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemRule;

public class RulesActivity extends AppCompatActivity implements IRulesContract.RulesView {

    IRulesContract.RulesPresenter _rulesPresenter;
    Toolbar _toolbar;

    View _checkNet;
    RecyclerView _listRules;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rules);

        castViews();
        actionPage();
        preparationMVP();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_rulesActivity);
        _toolbar.setTitle(RulesActivity.this.getString(R.string.textView_rulesActivity_titlePage));
        setSupportActionBar(_toolbar);

        _checkNet = (View) findViewById(R.id.layout_rulesActivity_checkNet);
        _listRules = (RecyclerView) findViewById(R.id.recyclerView_rulesActivity_listRules);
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
                _rulesPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }



    private void actionPage() {
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _rulesPresenter = new RulePresenter(RulesActivity.this , this , _checkNet);
        _rulesPresenter.onAttach(this);
    }



    @Override
    public void startLoadingFormInfoSubscribe() {
        _listRules.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingFormInfoSubscribe() {
        _listRules.setVisibility(View.VISIBLE);
    }

    @Override
    public void hideFormInfoSubscribe() {
        _listRules.setVisibility(View.GONE);
    }

    @Override
    public void onGetListRules(RecyclerViewItemRule recyclerViewItemRule, LinearLayoutManager linearLayoutManager) {
        _listRules.setLayoutManager(linearLayoutManager);
        _listRules.setAdapter(recyclerViewItemRule);
    }


    @Override
    protected void onDestroy() {
        _rulesPresenter.onDetach();
        super.onDestroy();
    }


}