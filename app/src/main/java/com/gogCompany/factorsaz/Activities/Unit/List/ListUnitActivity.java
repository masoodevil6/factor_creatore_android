package com.gogCompany.factorsaz.Activities.Unit.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
//import androidx.appcompat.widget.Toolbar;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;


import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemUnits;

import java.util.List;

import Room.Models.ProductUnitModel;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class ListUnitActivity extends AppCompatActivity implements IListUnitContract.ListUnitView{

    IListUnitContract.ListUnitPresenter _listUnitPresenter;

    Toolbar _toolbar;
    RecyclerView _listUnits;
    Button _btnAddUnit;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_unit);

        castViews();
        preparationMVP();
        actionPage();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_listUnitActivity);
        _toolbar.setTitle(ListUnitActivity.this.getString(R.string.textView_listUnitActivity_titlePage));
        setSupportActionBar(_toolbar);

        _listUnits = (RecyclerView) findViewById(R.id.recyclerView_listUnitActivity_listUnits);
        _btnAddUnit = (Button) findViewById(R.id.button_listUnitActivity_btnAddUnit);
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
                _listUnitPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listUnitPresenter = new ListUnitPresenter(ListUnitActivity.this , this);
        _listUnitPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnAddUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _listUnitPresenter.goToInfoUnit();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _listUnitPresenter.getResultInfoUnitActivity(requestCode , resultCode);
    }

    @Override
    public void onGetListUnits(RecyclerViewItemUnits recyclerViewItemUnits ,  LinearLayoutManager linearLayoutManager) {
        _listUnits.setLayoutManager(linearLayoutManager);
        _listUnits.setAdapter(recyclerViewItemUnits);
    }

    @Override
    protected void onDestroy() {
        _listUnitPresenter.onDetach();
        super.onDestroy();
    }

}