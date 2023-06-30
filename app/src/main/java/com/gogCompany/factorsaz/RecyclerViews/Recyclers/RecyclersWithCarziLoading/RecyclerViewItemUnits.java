package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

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

import Room.Models.ProductUnitModel;

public class RecyclerViewItemUnits extends RecyclerView.Adapter<RecyclerViewItemUnits.ItemUnitViewHolder>{

    private Context _context;
    private List<ProductUnitModel> _listProductUnit;
    private OnClickItemUnit _onClickItemUnit;

    public RecyclerViewItemUnits(Context context ,List<ProductUnitModel> listProductUnit , OnClickItemUnit onClickItemUnit){
        _context = context;
        _listProductUnit = listProductUnit;
        _onClickItemUnit = onClickItemUnit;
    }

    @NonNull
    @Override
    public ItemUnitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_product_unit , parent , false);
        return new ItemUnitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemUnitViewHolder holder, int position) {
        ProductUnitModel unit = _listProductUnit.get(position);

        holder._titleUnit.setText(unit.getProductUnitTitle());

        holder._btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemUnit.onClickEditIcon(unit.getProductUnitId());
            }
        });

        holder._btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemUnit.onClickDeleteIcon(unit.getProductUnitId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listProductUnit.size();
    }

    public class ItemUnitViewHolder extends RecyclerView.ViewHolder{

        TextView _titleUnit;
        CardView _btnEdit , _btnDelete;
        public ItemUnitViewHolder(@NonNull View itemView) {
            super(itemView);
            _titleUnit = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemUnit_titleUnit);
            _btnEdit = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemUnit_btnEdit);
            _btnDelete = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemUnit_btnDelete);
        }
    }


    public interface OnClickItemUnit {
        void onClickEditIcon(long unitId);
        void onClickDeleteIcon(long unitId);
    }
}
