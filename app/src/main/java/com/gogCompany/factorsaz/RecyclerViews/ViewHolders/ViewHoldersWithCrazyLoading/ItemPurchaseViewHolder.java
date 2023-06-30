package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemPurchaseViewHolder extends RecyclerView.ViewHolder{

    public TextView _resNumPurchase , _amountPurchase , _dateCreatedPurchase , _resultPurchase;
    public CardView _formVisitPurchase;

    public ItemPurchaseViewHolder(@NonNull View itemView) {
        super(itemView);
        _resNumPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_resNumPurchase);
        _amountPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_amountPurchase);
        _dateCreatedPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_dateCreatedPurchase);
        _resultPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_resultPurchase);
        _formVisitPurchase = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemPurchaseClient_formVisitPurchase);
    }
}
