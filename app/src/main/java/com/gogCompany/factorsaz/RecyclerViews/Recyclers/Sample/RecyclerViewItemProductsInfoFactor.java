package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Room.Models.FactorProductModel;

public class RecyclerViewItemProductsInfoFactor extends RecyclerView.Adapter<RecyclerViewItemProductsInfoFactor.ItemProductInfoFactorViewHolder> {

    private Context _context;
    private List<FactorProductModel> _listProducts;

    public RecyclerViewItemProductsInfoFactor(Context context ,List<FactorProductModel> listProducts){
        _context = context;
        _listProducts = listProducts;
    }

    public long calculateTotalPrice() {
        long totalPrice = 0;
        for (FactorProductModel itemProduct: _listProducts) {
            totalPrice += itemProduct.getProductTotalPrice();
        }
        return totalPrice;
    }

    @NonNull
    @Override
    public ItemProductInfoFactorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_product_info_table , parent , false);
        return new ItemProductInfoFactorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductInfoFactorViewHolder holder, int position) {
        FactorProductModel productModel = _listProducts.get(position);

        holder._txtNameProduct.setText(String.valueOf(productModel.getFactorProductName()));
        holder._txtNumProduct.setText( String.valueOf(productModel.getFactorProductNum() + " " + productModel.getFactorProductUnit()) );

        holder._txtOnePriceProduct.setText(Helpers.numberFormat((int) productModel.getFactorProductPrice()));
        holder._txtOffPriceProduct.setText(Helpers.numberFormat((int) productModel.getFactorProductOff()));
        holder._txtPriceTotalProduct.setText(Helpers.numberFormat((int) productModel.getProductTotalPrice()));
    }

    @Override
    public int getItemCount() {
        return _listProducts.size();
    }

    public class ItemProductInfoFactorViewHolder extends RecyclerView.ViewHolder{

        TextView  _txtNameProduct , _txtNumProduct  , _txtOnePriceProduct , _txtOffPriceProduct , _txtPriceTotalProduct;
        public ItemProductInfoFactorViewHolder(@NonNull View itemView) {
            super(itemView);
            _txtNameProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProductInfo_txtNameProduct);
            _txtNumProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProductInfo_txtNumProduct);
            _txtOnePriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProductInfo_txtOnePriceProduct);
            _txtOffPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProductInfo_txtOffPriceProduct);
            _txtPriceTotalProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProductInfo_txtPriceTotalProduct);
        }
    }
}
