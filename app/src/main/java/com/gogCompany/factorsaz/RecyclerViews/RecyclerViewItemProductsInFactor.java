package com.gogCompany.factorsaz.RecyclerViews;

import android.annotation.SuppressLint;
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

import Public.Helpers;
import Room.Models.FactorProductModel;
import Room.Models.UserStoreModel;

public class RecyclerViewItemProductsInFactor extends RecyclerView.Adapter<RecyclerViewItemProductsInFactor.ItemProductInFactorViewHolder> {

    private Context _context;
    private List<FactorProductModel> _listProducts;
    private OnClickItemProduct _onClickItemProduct;

    public RecyclerViewItemProductsInFactor(Context context ,List<FactorProductModel> listProducts , OnClickItemProduct onClickItemProduct){
        _context = context;
        _listProducts = listProducts;
        _onClickItemProduct = onClickItemProduct;

        calculateTottalPrice();
    }

    private void calculateTottalPrice() {
        long totalPrice = 0;
        for (FactorProductModel itemProduct: _listProducts) {
            totalPrice += itemProduct.getProductTotalPrice();
        }
        _onClickItemProduct.onGetTotalPrice(totalPrice);
    }

    @NonNull
    @Override
    public ItemProductInFactorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_product_table , parent , false);
        return new ItemProductInFactorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductInFactorViewHolder holder, @SuppressLint("RecyclerView") int position) {
        FactorProductModel productModel = _listProducts.get(position);

        //int keyRow = position + 1;
        //holder._txtNumRow.setText(String.valueOf(keyRow));
        holder._txtNameProduct.setText(String.valueOf(productModel.getFactorProductName()));
        holder._txtNumProduct.setText( String.valueOf(productModel.getFactorProductNum() + " " + productModel.getFactorProductUnit()) );

        holder._txtPriceOneProduct.setText(Helpers.numberFormat((int) productModel.getFactorProductPrice()));
        holder._txtPriceOffProduct.setText(Helpers.numberFormat((int) productModel.getFactorProductOff()));
        holder._txtPriceTotalProduct.setText(Helpers.numberFormat((int) productModel.getProductTotalPrice()));

        holder._btnEditProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemProduct.onClickEditIcon(productModel , position);
            }
        });
        holder._btnDeleteProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemProduct.onClickDeleteIcon(productModel , position);
            }
        });
    }




    @Override
    public int getItemCount() {
        return _listProducts.size();
    }

    public class ItemProductInFactorViewHolder extends RecyclerView.ViewHolder{

        TextView /*_txtNumRow ,*/ _txtNameProduct , _txtNumProduct  , _txtPriceOneProduct , _txtPriceOffProduct , _txtPriceTotalProduct;
        CardView _btnEditProduct , _btnDeleteProduct;

        public ItemProductInFactorViewHolder(@NonNull View itemView) {
            super(itemView);

            _txtNameProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtNameProduct);
            _txtNumProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtNumProduct);
            _txtPriceOneProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtOnePriceProduct);
            _txtPriceOffProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtOffPriceProduct);
            _txtPriceTotalProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtTotalPriceProduct);

            _btnEditProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemProduct_btnEditProduct);
            _btnDeleteProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemUnit_btnDeleteProduct);
        }
    }


    public interface OnClickItemProduct{
        void onClickEditIcon(FactorProductModel productModel , int position);
        void onClickDeleteIcon(FactorProductModel productModel , int position);
        void onGetTotalPrice(long totalPrice);
    }

}
