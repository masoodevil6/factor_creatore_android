package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;

public class MessagePanelActivity extends AppCompatActivity implements IMessagesPanelContract.MessagesPanelView , View.OnClickListener{


    IMessagesPanelContract.MessagesPanelPresenter _messagesPanelPresenter;

    View _checkNet , _layoutNotExistMessages;
    ImageView _iconBack;
    RecyclerView _listMessages;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message_panel);


        castViews();
        preparationMVP();
        actionPage();
    }
    private void castViews() {
        _checkNet = (View) findViewById(R.id.layout_messagesPanelActivity_checkNet);
        _iconBack = (ImageView) findViewById(R.id.imageView_messagesPanelActivity_iconBack);
        _layoutNotExistMessages = (View) findViewById(R.id.frameLayout_messagesPanelActivity_layoutNotExistMessages);
        _listMessages = (RecyclerView) findViewById(R.id.recyclerView_messagesPanelActivity_listMessages);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _messagesPanelPresenter = new MessagesPanelPresenter(MessagePanelActivity.this , this , _checkNet , _listMessages);
        _messagesPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_messagesPanelActivity_iconBack:
                onBackPressed();
                break;
        }
    }

    @Override
    public void showNotExistComment() {
        _layoutNotExistMessages.setVisibility(View.VISIBLE);
        _listMessages.setVisibility(View.GONE);
    }

    @Override
    public void showListComments() {
        _layoutNotExistMessages.setVisibility(View.GONE);
        _listMessages.setVisibility(View.VISIBLE);
    }


    @Override
    public void onDestroy() {
        _messagesPanelPresenter.onDetach();
        super.onDestroy();
    }


}