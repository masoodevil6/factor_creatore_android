package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemSubscribeViewHolder extends RecyclerView.ViewHolder{

    public TextView _titleSubscribe , _durationSubscribe , _realPriceSubscribe , _totalPriceSubscribe;
    public WebView _describeSubscribe;
    public LinearLayout _formRealPriceSubscribe;
    public Button _btnFormsSubscribe;
    public CardView _titleActive;
    public RecyclerView _ListForms;

    public ItemSubscribeViewHolder(@NonNull View itemView) {
        super(itemView);
        _titleSubscribe = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSubscribe_titleSubscribe);
        _describeSubscribe = (WebView) itemView.findViewById(R.id.webView_recyclerViewItemSubscribe_describeSubscribe);
        _durationSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_durationSubscribe);
        _formRealPriceSubscribe = (LinearLayout) itemView.findViewById(R.id.linearLayout_customFormPriceSubscribe_formRealPriceSubscribe);
        _realPriceSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_realPriceSubscribe);
        _totalPriceSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_totalPriceSubscribe);
        _btnFormsSubscribe = (Button) itemView.findViewById(R.id.button_recyclerViewItemSubscribe_btnFormsSubscribe);
        _titleActive = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSubscribe_titleActive);
        _ListForms = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewItemSubscribe_ListForms);
    }
}