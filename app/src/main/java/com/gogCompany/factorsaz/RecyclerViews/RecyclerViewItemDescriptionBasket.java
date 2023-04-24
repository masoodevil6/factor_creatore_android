package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Orders.OrderBasketDescriptionModel;
import Retrofit.Models.Orders.OrderBasketModel;

public class RecyclerViewItemDescriptionBasket extends RecyclerView.Adapter<RecyclerViewItemDescriptionBasket.ItemBasketDescriptionViewHolder> {


    Context _context;
    List<OrderBasketDescriptionModel> _orderBasketDescriptionModel;
    public RecyclerViewItemDescriptionBasket(Context context , List<OrderBasketDescriptionModel> OrderBasketDescriptionModel){
        this._context = context;
        this._orderBasketDescriptionModel = OrderBasketDescriptionModel;
    }

    @NonNull
    @Override
    public ItemBasketDescriptionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_basket_description , parent ,false);
        return new ItemBasketDescriptionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemBasketDescriptionViewHolder holder, int position) {
        OrderBasketDescriptionModel itemBasketDescription = _orderBasketDescriptionModel.get(position);

        holder._titleDescription.setText(itemBasketDescription.getTitle());
        holder._valueDescription.setText(itemBasketDescription.getValue());
    }

    @Override
    public int getItemCount() {
        return _orderBasketDescriptionModel.size();
    }

    public class ItemBasketDescriptionViewHolder extends RecyclerView.ViewHolder{

        TextView _titleDescription;
        TextView _valueDescription;

        public ItemBasketDescriptionViewHolder(@NonNull View itemView) {
            super(itemView);

            _titleDescription = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemBasketDescription_titleDescription);
            _valueDescription = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemBasketDescription_valueDescription);
        }
    }

}
