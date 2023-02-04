package com.gogCompany.factorsaz.Activities.Unit.List;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
//import androidx.appcompat.widget.Toolbar;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;


import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemUnits;

import java.util.List;

import Room.Models.ProductUnitModel;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class ListUnitActivity extends AppCompatActivity implements IListUnitContract.ListUnitView{

    IListUnitContract.ListUnitPresenter _listUnitPresenter;

    Toolbar _toolbar;
    RecyclerView _listUnits;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_unit);

        castViews();
        preparationMVP();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_listUnitActivity);
        _toolbar.setTitle(ListUnitActivity.this.getString(R.string.textView_listUnitActivity_titlePage));
        setSupportActionBar(_toolbar);

        _listUnits = (RecyclerView) findViewById(R.id.recyclerView_listUnitActivity_listUnits);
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
        _listUnitPresenter = new ListUnitPresenter(ListUnitActivity.this);
        _listUnitPresenter.onAttach(this);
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