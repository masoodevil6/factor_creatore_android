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

import Public.Helpers;
import Retrofit.Models.FactorAndProduct.UserFactorModel;

public class RecyclerViewItemOnlineFactor extends RecyclerView.Adapter<RecyclerViewItemOnlineFactor.ItemOnlineFactorViewHolder> {

    private Context _context;
    private List<UserFactorModel> _listUserFactorModels;
    private OnClickItemOnlineFactor _onClickItemOnlineFactor;

    public RecyclerViewItemOnlineFactor(Context context ,List<UserFactorModel> listUserFactorModels , OnClickItemOnlineFactor onClickItemOnlineFactor){
        _context = context;
        _listUserFactorModels = listUserFactorModels;
        _onClickItemOnlineFactor = onClickItemOnlineFactor;
    }

    @NonNull
    @Override
    public ItemOnlineFactorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_online_factor_table , parent , false);
        return new ItemOnlineFactorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemOnlineFactorViewHolder holder, int position) {
        UserFactorModel userFactorModel = _listUserFactorModels.get(position);

        holder._txtNameResNum.setText(userFactorModel.getResNum());
        holder._txtCustomerName.setText(userFactorModel.getCustomerName());
        holder._txtDateCreatedAt.setText(userFactorModel.getCreatedAtJalili());

        checkFileFactorExist(holder , userFactorModel.getResNum());

        holder._btnDeleteFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemOnlineFactor.onClickDeleteIcon(userFactorModel.getResNum());
            }
        });


        holder._btnDownloadFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!checkFileFactorExist(holder , userFactorModel.getResNum())){
                    _onClickItemOnlineFactor.onClickDownloadIcon(userFactorModel.getResNum());
                }
            }
        });

        holder._btnOpenFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkFileFactorExist(holder , userFactorModel.getResNum())){
                    _onClickItemOnlineFactor.onClickVisitIcon(userFactorModel.getResNum());
                }
            }
        });

        holder._btnShareFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkFileFactorExist(holder , userFactorModel.getResNum())){
                    _onClickItemOnlineFactor.onClickShareIcon(userFactorModel.getResNum());
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return _listUserFactorModels.size();
    }


    private boolean checkFileFactorExist(ItemOnlineFactorViewHolder holder , String resNum){
        if (Helpers.checkExistFile(resNum+".pdf")){
            holder._btnDownloadFactor.setVisibility(View.GONE);
            holder._btnOpenFactor.setVisibility(View.VISIBLE);
            holder._btnShareFactor.setVisibility(View.VISIBLE);
            return  true;
        }
        else {
            holder._btnDownloadFactor.setVisibility(View.VISIBLE);
            holder._btnOpenFactor.setVisibility(View.GONE);
            holder._btnShareFactor.setVisibility(View.GONE);
            return  false;
        }
    }

    public class ItemOnlineFactorViewHolder extends RecyclerView.ViewHolder{
        TextView _txtNameResNum , _txtCustomerName , _txtDateCreatedAt;
        ImageView _btnDownloadFactor , _btnDeleteFactor , _btnOpenFactor , _btnShareFactor;
        public ItemOnlineFactorViewHolder(@NonNull View itemView) {
            super(itemView);

            _txtNameResNum = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOnlineFactor_txtNameResNum);
            _txtCustomerName = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOnlineFactor_txtCustomerName);
            _txtDateCreatedAt = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOnlineFactor_txtDateCreatedAt);
            _btnDownloadFactor = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemOnlineFactor_btnDownloadFactor);
            _btnDeleteFactor = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemOnlineFactor_btnDeleteFactor);
            _btnOpenFactor = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemOnlineFactor_btnOpenFactor);
            _btnShareFactor = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemOnlineFactor_btnShareFactor);
        }
    }

    public interface OnClickItemOnlineFactor{
        void onClickVisitIcon(String resNum);
        void onClickDownloadIcon(String resNum);
        void onClickShareIcon(String resNum);
        void onClickDeleteIcon(String resNum);
    }

}
