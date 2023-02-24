package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info;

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
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Comments.List.ListCommentActivity;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketAnswerClient;

public class InfoTicketPanelActivity extends AppCompatActivity implements IInfoTicketPanelContract.InfoTicketPanelView , View.OnClickListener {

    IInfoTicketPanelContract.InfoTicketPanelPresenter _infoTicketPanelPresenter;

    Toolbar _toolbar;
    FrameLayout _layoutNotExistAnswers;
    TextView _titleTicket , _titleCategory , _dateTicket , _titleStatusTicket , _textTicket;
    Button _btnAddTicket;
    RecyclerView _listComments;
    View _checkNet;

    long _ticketFolderId =0;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_ticket_panel);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("ticketFolderId")){
                _ticketFolderId = extras.getLong("ticketFolderId" , 0);
            }
        }
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_infoTicketActivity);
        _toolbar.setTitle(this.getString(R.string.textView_infoTicketActivity_titlePage));
        setSupportActionBar(_toolbar);

        _layoutNotExistAnswers = (FrameLayout) findViewById(R.id.frameLayout_infoTicketActivity_layoutNotExistAnswers);

        _titleTicket = (TextView) findViewById(R.id.textView_infoTicketActivity_titleTicket);
        _titleCategory = (TextView) findViewById(R.id.textView_infoTicketActivity_titleCategory);
        _dateTicket = (TextView) findViewById(R.id.textView_infoTicketActivity_dateTicket);
        _titleStatusTicket = (TextView) findViewById(R.id.textView_infoTicketActivity_titleStatusTicket);
        _textTicket = (TextView) findViewById(R.id.textView_infoTicketActivity_textTicket);

        _btnAddTicket = (Button) findViewById(R.id.button_infoTicketActivity_btnAddTicket);
        _listComments = (RecyclerView) findViewById(R.id.recyclerView_infoTicketActivity_listTicket);
        _checkNet = (View) findViewById(R.id.layout_infoTicketActivity_checkNet);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoTicketPanelPresenter = new InfoTicketPanelPresenter(InfoTicketPanelActivity.this , this , _checkNet , _ticketFolderId );
        _infoTicketPanelPresenter.onAttach(this);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_public_layout_with_back_and_title , menu );
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.menu_public_btnHome:
                _infoTicketPanelPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }

    @Override
    public void onResume() {
        super.onResume();

        _infoTicketPanelPresenter.getDataInfoTicket();
    }


    private void actionPage() {
        _btnAddTicket.setOnClickListener(this);
    }



    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.button_infoTicketActivity_btnAddTicket:
                _infoTicketPanelPresenter.goToAddTicket();
                break;
        }
    }


    @Override
    public void onGetDataParentTicket(String titleTicket, String titleCategory, String dateTicket, boolean status , int textStatusColor, String titleStatusTicket, String textTicket) {
        _titleTicket.setText(titleTicket);
        _titleCategory.setText(titleCategory);
        _dateTicket.setText(dateTicket);
        _titleStatusTicket.setText(titleStatusTicket);
        _titleStatusTicket.setTextColor(textStatusColor);
        _textTicket.setText(textTicket);

        if (!status){
            _btnAddTicket.setVisibility(View.GONE);
        }
    }


    @Override
    public void onGetListAnswersTicket(RecyclerViewItemTicketAnswerClient recyclerViewItemTicketAnswerClient, LinearLayoutManager linearLayoutManager, boolean existAnswers) {
        if (existAnswers){
            _layoutNotExistAnswers.setVisibility(View.GONE);
            _listComments.setVisibility(View.VISIBLE);

            _listComments.setLayoutManager(linearLayoutManager);
            _listComments.setAdapter(recyclerViewItemTicketAnswerClient);
        }
        else {
            _layoutNotExistAnswers.setVisibility(View.VISIBLE);
            _listComments.setVisibility(View.GONE);
        }
    }


    @Override
    protected void onDestroy() {
        _infoTicketPanelPresenter.onDetach();
        super.onDestroy();
    }



}