package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Tickets.TicketModel;

public class RecyclerViewItemTicketClient extends RecyclerView.Adapter<RecyclerViewItemTicketClient.ItemTicketClientViewHolder>{

    Context _context;
    List<TicketModel> _listTickets;
    OnClickItemTicket _onClickItemTicket;
    public RecyclerViewItemTicketClient(Context context , List<TicketModel> listTickets, OnClickItemTicket onClickItemTicket){
        _context = context;
        _listTickets = listTickets;
        _onClickItemTicket = onClickItemTicket;
    }

    @NonNull
    @Override
    public ItemTicketClientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_ticket_client , parent , false);
        return new ItemTicketClientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemTicketClientViewHolder holder, int position) {
        TicketModel itemTicket = _listTickets.get(position);

        holder._titleTicket.setText(itemTicket.getTitle());
        holder._dateTicket.setText(itemTicket.getCreatedAt());
        holder._titleStatusTicket.setText(itemTicket.getStatusTitle());
        holder._textTicket.setText(itemTicket.getText());

        int red = _context.getResources().getColor(R.color.red_danger);
        int green = _context.getResources().getColor(R.color.green_success);
        if (itemTicket.getStatus_id() == 0){
            holder._titleStatusTicket.setTextColor(red);
        }
        else if (itemTicket.getStatus_id() == 1){
            holder._titleStatusTicket.setTextColor(green);
        }

        holder._btnGoToAddComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemTicket.onClickItem(itemTicket.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listTickets.size();
    }

    public class ItemTicketClientViewHolder extends RecyclerView.ViewHolder{
        TextView _titleTicket , _dateTicket , _titleStatusTicket , _textTicket;
        Button _btnGoToAddComment;
        public ItemTicketClientViewHolder(@NonNull View itemView) {
            super(itemView);
            _titleTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_titleTicket);
            _dateTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_dateTicket);
            _titleStatusTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_titleStatusTicket);
            _textTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_textTicket);
            _btnGoToAddComment = (Button) itemView.findViewById(R.id.button_recyclerViewItemTicketClient_btnGoToAddComment);
        }
    }

    public interface OnClickItemTicket {
        void onClickItem(long ticketFolderId);
    }

}
