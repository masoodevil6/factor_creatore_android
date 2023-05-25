package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets;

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
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketClient;

public class TicketPanelActivity extends AppCompatActivity implements ITicketPanelContract.TicketPanelView , View.OnClickListener{

    ITicketPanelContract.TicketPanelPresenter _ticketPanelPresenter;

    ImageView _iconBack;
    Button _btnGoToAddTicket;
    FrameLayout _layoutNotExistTicket;
    RecyclerView _listTickets;
    View _checkNet;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_panel);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView)findViewById(R.id.imageView_ticketPanelActivity_iconBack);
        _btnGoToAddTicket = (Button)findViewById(R.id.button_ticketPanelActivity_btnGoToAddTicket);
        _layoutNotExistTicket = (FrameLayout)findViewById(R.id.frameLayout_ticketPanelActivity_layoutNotExistTicket);
        _listTickets = (RecyclerView)findViewById(R.id.recyclerView_ticketPanelActivity_listTickets);
        _checkNet = (View)findViewById(R.id.layout_ticketPanelActivity_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _ticketPanelPresenter = new TicketPanelPresenter(TicketPanelActivity.this , this , _checkNet);
        _ticketPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnGoToAddTicket.setOnClickListener(this);
        _iconBack.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_ticketPanelActivity_iconBack:
                onBackPressed();
                break;
            case R.id.button_ticketPanelActivity_btnGoToAddTicket:
                _ticketPanelPresenter.gotoAddTicket();
                break;
        }
    }


    @Override
    public void onGetListTicket(RecyclerViewItemTicketClient recyclerViewItemTicketClient, LinearLayoutManager linearLayoutManager, boolean existTicket) {
        if (existTicket){
            _layoutNotExistTicket.setVisibility(View.GONE);
            _listTickets.setVisibility(View.VISIBLE);

            _listTickets.setLayoutManager(linearLayoutManager);
            _listTickets.setAdapter(recyclerViewItemTicketClient);
        }
        else {
            _layoutNotExistTicket.setVisibility(View.VISIBLE);
            _listTickets.setVisibility(View.GONE);
        }
    }

    @Override
    public void onDestroy() {
        _ticketPanelPresenter.onDetach();
        super.onDestroy();
    }

}