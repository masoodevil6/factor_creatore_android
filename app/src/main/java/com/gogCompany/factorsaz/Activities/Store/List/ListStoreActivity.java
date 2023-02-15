package com.gogCompany.factorsaz.Activities.Store.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemStores;

public class ListStoreActivity extends AppCompatActivity implements IListStoreContract.ListStoreView {

    IListStoreContract.ListStorePresenter _listStorePresenter;

    Toolbar _toolbar;
    RecyclerView _listStores;
    Button _btnAddStore;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_store);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_listStoreActivity);
        _toolbar.setTitle(ListStoreActivity.this.getString(R.string.textView_listStoreActivity_titlePage));
        setSupportActionBar(_toolbar);

        _listStores = (RecyclerView) findViewById(R.id.recyclerView_listStoreActivity_listStore);
        _btnAddStore = (Button) findViewById(R.id.button_listStoreActivity_btnAddUnit);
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
                _listStorePresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listStorePresenter = new ListStorePresenter(ListStoreActivity.this , this);
        _listStorePresenter.onAttach(this);
    }

    private void actionPage() {
        _btnAddStore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _listStorePresenter.goToInfoStore();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _listStorePresenter.getResultInfoStoreActivity(requestCode , resultCode);
    }

    @Override
    public void onGetListStores(RecyclerViewItemStores recyclerViewItemStores , LinearLayoutManager linearLayoutManager) {
        _listStores.setLayoutManager(linearLayoutManager);
        _listStores.setAdapter(recyclerViewItemStores);
    }

    @Override
    protected void onDestroy() {
        _listStorePresenter.onDetach();
        super.onDestroy();
    }
}