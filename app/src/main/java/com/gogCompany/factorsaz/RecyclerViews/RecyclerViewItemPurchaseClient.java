package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;

public class RecyclerViewItemPurchaseClient   extends RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private final int VIEW_TYPE_ITEM_PURCHASE = 0;
    private final int VIEW_TYPE_PROGRESS = 1;


    Context _context;
    List<PhoneStorePurchaseModel> _listPurchases;
    OnClickPurchase _onClickPurchase;
    public RecyclerViewItemPurchaseClient(Context context , List<PhoneStorePurchaseModel> listPurchases, OnClickPurchase onClickPurchase){
        _context = context;
        _listPurchases = listPurchases;
        _onClickPurchase = onClickPurchase;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_PURCHASE) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_purchase_client , parent ,false);
            return  new ItemPurchaseViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemPurchaseViewHolder) {
            prepareHolderItemPurchase((ItemPurchaseViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }

    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {

    }

    private void prepareHolderItemPurchase(ItemPurchaseViewHolder holder, int position) {
        PhoneStorePurchaseModel phoneStorePurchaseModel = _listPurchases.get(position);

        holder._resNumPurchase.setText(phoneStorePurchaseModel.getResNum());
        holder._amountPurchase.setText(phoneStorePurchaseModel.getPaymentPrice());
        holder._dateCreatedPurchase.setText(phoneStorePurchaseModel.getPurchaseTime());
        holder._resultPurchase.setText(phoneStorePurchaseModel.getPurchaseStateTitle());

        holder._formVisitPurchase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickPurchase.onClickItemPurchase(phoneStorePurchaseModel.getResNum());
            }
        });

    }

    @Override
    public int getItemCount() {
        if (_listPurchases == null){
            return 0;
        }
        else {
            return _listPurchases.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listPurchases.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_PURCHASE;
        }
    }



    public class ItemPurchaseViewHolder extends RecyclerView.ViewHolder{

        TextView _resNumPurchase , _amountPurchase , _dateCreatedPurchase , _resultPurchase;
        CardView _formVisitPurchase;

        public ItemPurchaseViewHolder(@NonNull View itemView) {
            super(itemView);
            _resNumPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_resNumPurchase);
            _amountPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_amountPurchase);
            _dateCreatedPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_dateCreatedPurchase);
            _resultPurchase = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPurchaseClient_resultPurchase);
            _formVisitPurchase = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemPurchaseClient_formVisitPurchase);
        }
    }

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    public interface OnClickPurchase{
        void onClickItemPurchase(String PurchaseResNum);
    }

}
