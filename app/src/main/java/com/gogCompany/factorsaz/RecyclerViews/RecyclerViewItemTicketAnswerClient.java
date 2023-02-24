package com.gogCompany.factorsaz.RecyclerViews;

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

public class RecyclerViewItemTicketAnswerClient extends RecyclerView.Adapter<RecyclerViewItemTicketAnswerClient.ItemAnswerTicketClientViewHolder> {

    Context _context;
    List<TicketModel> _listAnswersTickets;
    public RecyclerViewItemTicketAnswerClient(Context context , List<TicketModel> listAnswersTickets){
        _context = context;
        _listAnswersTickets = listAnswersTickets;
    }


    @NonNull
    @Override
    public ItemAnswerTicketClientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_ticket_answers_client , parent , false);
        return new ItemAnswerTicketClientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAnswerTicketClientViewHolder holder, int position) {
        TicketModel itemTicket = _listAnswersTickets.get(position);

        holder._titleClient.setText(_context.getString(R.string.textView_infoTicketActivity_titleClientSend));
        if (itemTicket.isAdmin()){
            holder._titleClient.setText(_context.getString(R.string.textView_infoTicketActivity_titleAdminSend));
        }
        holder._dateTicket.setText(itemTicket.getCreatedAt());
        holder._textTicket.setText(itemTicket.getText());

    }

    @Override
    public int getItemCount() {
        return _listAnswersTickets.size();
    }

    public class ItemAnswerTicketClientViewHolder extends RecyclerView.ViewHolder{

        TextView _titleClient , _dateTicket , _textTicket;

        public ItemAnswerTicketClientViewHolder(@NonNull View itemView) {
            super(itemView);
            _titleClient = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketAnswerClient_titleClient);
            _dateTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketAnswerClient_dateTicket);
            _textTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketAnswerClient_textTicket);
        }
    }
}
