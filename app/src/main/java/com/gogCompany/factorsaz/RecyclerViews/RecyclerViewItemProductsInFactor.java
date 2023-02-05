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
    }

    @NonNull
    @Override
    public ItemProductInFactorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_product_table , parent , false);
        return new ItemProductInFactorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductInFactorViewHolder holder, int position) {
        FactorProductModel productModel = _listProducts.get(position);

        holder._txtNumRow.setText(position + 1);
        holder._txtNameProduct.setText(productModel.getFactorProductName());
        holder._txtNumProduct.setText(productModel.getFactorProductNum() + " " + productModel.getFactorProductUnit());
        holder._txtPriceTotalProduct.setText((int) productModel.getProductTotalPrice());
        holder._btnEditProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemProduct.onClickEditIcon(productModel.getFactorProductId());
            }
        });
        holder._btnDeleteProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemProduct.onClickDeleteIcon(productModel.getFactorProductId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listProducts.size();
    }

    public class ItemProductInFactorViewHolder extends RecyclerView.ViewHolder{

        TextView _txtNumRow , _txtNameProduct , _txtNumProduct , _txtPriceTotalProduct;
        ImageView _btnEditProduct , _btnDeleteProduct;

        public ItemProductInFactorViewHolder(@NonNull View itemView) {
            super(itemView);

            _txtNumRow = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtNumRow);
            _txtNameProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtNameProduct);
            _txtNumProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtNumProduct);
            _txtPriceTotalProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemProduct_txtPriceTotalProduct);
            _btnEditProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemProduct_btnEditProduct);
            _btnDeleteProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemUnit_btnDeleteProduct);
        }
    }


    public interface OnClickItemProduct{
        void onClickEditIcon(long productId);
        void onClickDeleteIcon(long productId);
        void onGetTotalPrice(long totalPrice);
    }

}
