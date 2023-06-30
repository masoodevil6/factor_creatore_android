package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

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

import Room.Models.FactorModel;

public class RecyclerViewItemOfflineFactor extends RecyclerView.Adapter<RecyclerViewItemOfflineFactor.ItemOfflineFactorViewHolder> {

    private Context _context;
    private List<FactorModel> _listOfflineFactor;
    private OnClickItemOfflineFactor _onClickItemOfflineFactor;

    public RecyclerViewItemOfflineFactor(Context context ,List<FactorModel> listOfflineFactor , OnClickItemOfflineFactor onClickItemOfflineFactor){
        _context = context;
        _listOfflineFactor = listOfflineFactor;
        _onClickItemOfflineFactor = onClickItemOfflineFactor;
    }

    @NonNull
    @Override
    public ItemOfflineFactorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_offline_factor_table , parent , false);
        return new ItemOfflineFactorViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ItemOfflineFactorViewHolder holder, int position) {
        FactorModel factorModel = _listOfflineFactor.get(position);

        holder._txtNameResNum.setText(factorModel.getFactorResNum());
        holder._txtCustomerName.setText(factorModel.getFactorCustomerName());
        holder._txtDateCreatedAt.setText(factorModel.getFactorDateCreate());

        holder._btnDeleteFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemOfflineFactor.onClickDeleteIcon(factorModel.getFactorId());
            }
        });

        holder._btnEditFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemOfflineFactor.onClickEditIcon(factorModel.getFactorId());
            }
        });

        holder._btnPrintFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemOfflineFactor.onClickPrintIcon(factorModel.getFactorId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listOfflineFactor.size();
    }

    public class ItemOfflineFactorViewHolder extends RecyclerView.ViewHolder{

        TextView _txtNameResNum , _txtCustomerName , _txtDateCreatedAt;
        CardView _btnEditFactor , _btnDeleteFactor , _btnPrintFactor;
        public ItemOfflineFactorViewHolder(@NonNull View itemView) {
            super(itemView);

            _txtNameResNum = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOfflineFactor_txtNameResNum);
            _txtCustomerName = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOfflineFactor_txtCustomerName);
            _txtDateCreatedAt = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemOfflineFactor_txtDateCreatedAt);
            _btnEditFactor = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemOfflineFactor_btnEditFactor);
            _btnDeleteFactor = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemOfflineFactor_btnDeleteFactor);
            _btnPrintFactor = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemOfflineFactor_btnPrintFactor);
        }
    }

    public interface OnClickItemOfflineFactor{
        void onClickEditIcon(long factorId);
        void onClickDeleteIcon(long factorId);
        void onClickPrintIcon(long factorId);
    }
}
