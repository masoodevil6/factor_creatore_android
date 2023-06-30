package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemOrderViewHolder extends RecyclerView.ViewHolder{

    public TextView _resNumOrder , _amountOrder , _dateCreatedOrder , _resultOrder;
    public CardView _formVisitOrder;

    public ItemOrderViewHolder(@NonNull View itemView) {
        super(itemView);
        _resNumOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_resNumOrder);
        _amountOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_amountOrder);
        _dateCreatedOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_dateCreatedOrder);
        _resultOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_resultOrder);
        _formVisitOrder = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemOrderClient_formVisitOrder);
    }
}
