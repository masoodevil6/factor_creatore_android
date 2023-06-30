package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemPurchaseViewHolder;

import java.util.List;

import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;

public class RecyclerViewItemPurchaseClient
        extends BasePagerRecyclerView<PhoneStorePurchaseModel , ItemPurchaseViewHolder> {


    OnClickPurchase _onClickPurchase;
    public RecyclerViewItemPurchaseClient(Context context, List<PhoneStorePurchaseModel> listData , OnClickPurchase onClickPurchase) {
        super(context, listData, ItemPurchaseViewHolder.class);
        _onClickPurchase = onClickPurchase;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_purchase_client , parent ,false);
        return  new ItemPurchaseViewHolder(view);
    }

    @Override
    public void prepareHolderItemData(@NonNull ItemPurchaseViewHolder holder, int position) {
        PhoneStorePurchaseModel phoneStorePurchaseModel = _listData.get(position);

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


    public interface OnClickPurchase{
        void onClickItemPurchase(String PurchaseResNum);
    }


}
