package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemMessageViewHolder extends RecyclerView.ViewHolder{

    public TextView _titleMessage , _dateMessage , _titleStatusMessage , _textTicket;
    public CardView _formTitleStatusMessage;

    public ItemMessageViewHolder(@NonNull View itemView) {
        super(itemView);

        _titleMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_titleMessage);
        _dateMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_dateMessage);
        _formTitleStatusMessage = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemMessageClient_formTitleStatusMessage);
        _titleStatusMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_titleStatusMessage);
        _textTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_textTicket);
    }
}
