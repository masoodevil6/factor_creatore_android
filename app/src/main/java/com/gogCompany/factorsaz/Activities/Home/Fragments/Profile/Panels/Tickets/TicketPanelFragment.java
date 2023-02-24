package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments.CommentPanelPresenter;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketClient;


public class TicketPanelFragment extends Fragment implements ITicketPanelContract.TicketPanelView , View.OnClickListener {

    ITicketPanelContract.TicketPanelPresenter _ticketPanelPresenter;
    View _view;

    ImageView _iconBack;
    Button _btnGoToAddTicket;
    FrameLayout _layoutNotExistTicket;
    RecyclerView _listTickets;
    View _checkNet;

    OnGetFunc _onGetFunc;
    public TicketPanelFragment(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_ticket_panel, container, false);
        return _view;
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView)_view.findViewById(R.id.imageView_ticketPanelFragment_iconBack);
        _btnGoToAddTicket = (Button)_view.findViewById(R.id.button_ticketPanelFragment_btnGoToAddTicket);
        _layoutNotExistTicket = (FrameLayout)_view.findViewById(R.id.frameLayout_ticketPanelFragment_layoutNotExistTicket);
        _listTickets = (RecyclerView)_view.findViewById(R.id.recyclerView_ticketPanelFragment_listTickets);
        _checkNet = (View)_view.findViewById(R.id.layout_ticketPanelFragment_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _ticketPanelPresenter = new TicketPanelPresenter(getContext() , getActivity() , _checkNet);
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
            case R.id.imageView_ticketPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
            case R.id.button_ticketPanelFragment_btnGoToAddTicket:
                _ticketPanelPresenter.gotoAddTicket();
                break;
        }
    }


    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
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
    public void onDestroyView() {
        _ticketPanelPresenter.onDetach();
        super.onDestroyView();
    }




    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }
}