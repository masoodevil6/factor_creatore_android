package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribeActive;

public class SubscribePanelActivity extends AppCompatActivity implements ISubscribePanelContract.SubscribePanelView , View.OnClickListener{

    ISubscribePanelContract.SubscribePanelPresenter _subscribePanelPresenter;

    ImageView _iconBack;
    FrameLayout _layoutNotExistSubscribe;
    RecyclerView _listSubscribe;
    Button _btnGoToListSubscribes;
    View _checkNet;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subscribe_panel);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView) findViewById(R.id.imageView_subscribePanelActivity_iconBack);
        _listSubscribe = (RecyclerView) findViewById(R.id.recyclerView_subscribePanelActivity_listSubscribe);
        _checkNet = (View) findViewById(R.id.layout_subscribePanelActivity_checkNet);
        _layoutNotExistSubscribe = (FrameLayout) findViewById(R.id.frameLayout_subscribePanelActivity_layoutNotExistSubscribe);
        _btnGoToListSubscribes = (Button) findViewById(R.id.button_subscribePanelActivity_btnGoToListSubscribes);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _subscribePanelPresenter = new SubscribePanelPresenter(SubscribePanelActivity.this , this , _checkNet);
        _subscribePanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _btnGoToListSubscribes.setOnClickListener(this);
    }



    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_subscribePanelActivity_iconBack:
                onBackPressed();
                break;
            case R.id.button_subscribePanelActivity_btnGoToListSubscribes:
                _subscribePanelPresenter.gotoListSubscribesActivity();
                break;
        }
    }


    @Override
    public void onGetListSubscribeActive(RecyclerViewItemSubscribeActive recyclerViewItemSubscribeActive, LinearLayoutManager linearLayoutManager, boolean existSubscribe) {
        if (existSubscribe){
            _layoutNotExistSubscribe.setVisibility(View.GONE);
            _listSubscribe.setVisibility(View.VISIBLE);

            _listSubscribe.setLayoutManager(linearLayoutManager);
            _listSubscribe.setAdapter(recyclerViewItemSubscribeActive);
        }
        else {
            _layoutNotExistSubscribe.setVisibility(View.VISIBLE);
            _listSubscribe.setVisibility(View.GONE);
        }
    }


    public void onDestroy() {
        _subscribePanelPresenter.onDetach();
        super.onDestroy();
    }
}