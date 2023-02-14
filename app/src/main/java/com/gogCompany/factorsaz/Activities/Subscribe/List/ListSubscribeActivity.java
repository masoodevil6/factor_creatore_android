package com.gogCompany.factorsaz.Activities.Subscribe.List;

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

import com.gogCompany.factorsaz.Activities.Form.List.ListFormActivity;
import com.gogCompany.factorsaz.Activities.Form.List.ListFormPresenter;
import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitActivity;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribe;

public class ListSubscribeActivity extends AppCompatActivity implements IListSubscribeContract.ListSubscribeView{

    IListSubscribeContract.ListSubscribePresenter _listSubscribePresenter;

    Toolbar _toolbar;
    RecyclerView _listSubscribe;
    View _checkNet;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_subscribe);

        castViews();
        preparationMVP();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_listSubscribeActivity);
        _toolbar.setTitle(this.getString(R.string.textView_listSubscribeActivity_titlePage));
        setSupportActionBar(_toolbar);

        _checkNet = (View) findViewById(R.id.layout_listSubscribeActivity_checkNet);
        _listSubscribe = (RecyclerView) findViewById(R.id.recyclerView_listSubscribeActivity_listSubscribe);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listSubscribePresenter = new ListSubscribePresenter(ListSubscribeActivity.this , this , _listSubscribe , _checkNet);
        _listSubscribePresenter.onAttach(this);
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

    @Override
    protected void onDestroy() {
        _listSubscribePresenter.onDetach();
        super.onDestroy();
    }


}