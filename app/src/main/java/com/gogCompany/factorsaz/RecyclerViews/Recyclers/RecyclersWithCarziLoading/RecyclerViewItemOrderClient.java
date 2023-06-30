package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemOrderViewHolder;

import java.util.List;

import Retrofit.Models.Orders.OrderModel;

public class RecyclerViewItemOrderClient extends BasePagerRecyclerView<OrderModel, ItemOrderViewHolder> {

    OnClickOrder _onClickOrder;
    public RecyclerViewItemOrderClient(Context context ,  List<OrderModel> listData, OnClickOrder onClickOrder){
        super(context, listData, ItemOrderViewHolder.class);
        _onClickOrder = onClickOrder;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_order_client , parent ,false);
        return  new ItemOrderViewHolder(view);
    }

    @Override
    public void prepareHolderItemData(@NonNull ItemOrderViewHolder holder, int position) {
        OrderModel itemOrder = _listData.get(position);

        holder._resNumOrder.setText(itemOrder.getResNum());
        holder._amountOrder.setText(itemOrder.getTotalPriceTextPass());
        holder._dateCreatedOrder.setText(itemOrder.getCreatedAtPersian());
        holder._resultOrder.setText(itemOrder.getDescriptionFinish());

        holder._formVisitOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickOrder.onClickItemOrder(itemOrder.getResNum());
            }
        });
    }

    public interface OnClickOrder{
        void onClickItemOrder(String orderResNum);
    }
}
