package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Orders.OrderModel;

public class RecyclerViewItemOrderClient  extends RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private final int VIEW_TYPE_ITEM_ORDER = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<OrderModel> _listOrder;
    OnClickOrder _onClickOrder;
    public RecyclerViewItemOrderClient(Context context ,  List<OrderModel> listOrder, OnClickOrder onClickOrder){
        _context = context;
        _listOrder = listOrder;
        _onClickOrder = onClickOrder;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_ORDER) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_order_client , parent ,false);
            return  new ItemOrderViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemOrderViewHolder) {
            prepareHolderItemOrder((ItemOrderViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }

    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {
    }

    private void prepareHolderItemOrder(ItemOrderViewHolder holder, int position) {
        OrderModel itemOrder = _listOrder.get(position);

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


    @Override
    public int getItemCount() {
        if (_listOrder == null){
            return 0;
        }
        else {
            return _listOrder.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listOrder.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_ORDER;
        }
    }


    public class ItemOrderViewHolder extends RecyclerView.ViewHolder{

        TextView _resNumOrder , _amountOrder , _dateCreatedOrder , _resultOrder;
        CardView _formVisitOrder;

        public ItemOrderViewHolder(@NonNull View itemView) {
            super(itemView);
            _resNumOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_resNumOrder);
            _amountOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_amountOrder);
            _dateCreatedOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_dateCreatedOrder);
            _resultOrder = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOrderClient_resultOrder);
            _formVisitOrder = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemOrderClient_formVisitOrder);
        }
    }

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    public interface OnClickOrder{
        void onClickItemOrder(String orderResNum);
    }
}
