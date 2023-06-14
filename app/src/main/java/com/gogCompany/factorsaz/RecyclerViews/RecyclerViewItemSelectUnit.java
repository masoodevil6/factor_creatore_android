package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

import Room.Models.ProductUnitModel;

public class RecyclerViewItemSelectUnit extends RecyclerView.Adapter<RecyclerViewItemSelectUnit.ItemSelectUnitViewHolder> {

    List<ItemSelectUnit> _listUnitItems = new ArrayList<>();
    String _textSelectedEmpty;



    Context _context;
    long _unitIdDefault =0;
    List<ProductUnitModel> _listUnits = new ArrayList<>();
    OnClickItemSelectUnit _onClickItemSelectUnit;
    public RecyclerViewItemSelectUnit(Context context ,String  unitTitleDefault, List<ProductUnitModel> listUnits , OnClickItemSelectUnit onClickItemSelectUnit){
        this._context = context;
        this._onClickItemSelectUnit = onClickItemSelectUnit;
        _textSelectedEmpty = _context.getString(R.string.textView_recyclerViewItemSelectStore_titleDeleteStore);

        ProductUnitModel productUnitModel = new ProductUnitModel();
        productUnitModel.setProductUnitTitle(_textSelectedEmpty);
        this._listUnits.add(productUnitModel);
        this._listUnits.addAll(listUnits);

        for (ProductUnitModel itemUnit:_listUnits) {
            if (unitTitleDefault.trim().equals(itemUnit.getProductUnitTitle())){
                this._unitIdDefault = itemUnit.getProductUnitId();
                break;
            }
        }
    }


    @NonNull
    @Override
    public ItemSelectUnitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_select_unit , parent , false);
        return new ItemSelectUnitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSelectUnitViewHolder holder, int position) {
        ProductUnitModel productUnitModel = _listUnits.get(position);

        addToListItemSelectUnit(holder , productUnitModel.getProductUnitId());
        setItemsSelectUnitToTargetBg(_unitIdDefault);
        holder._titleUnit.setText(productUnitModel.getProductUnitTitle());

        holder._cardUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ( productUnitModel.getProductUnitId() == 0){
                    _onClickItemSelectUnit.onSelectProductUnit("");
                }
                else {
                    _onClickItemSelectUnit.onSelectProductUnit(productUnitModel.getProductUnitTitle());
                }
                _unitIdDefault = productUnitModel.getProductUnitId();
                setItemsSelectUnitToTargetBg(productUnitModel.getProductUnitId());
            }
        });

        holder._moreUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(_context , v);
                MenuInflater inflater = popupMenu.getMenuInflater();
                if ( productUnitModel.getProductUnitId() == 0){
                    inflater.inflate(R.menu.menu_more_select_recycler_view , popupMenu.getMenu());
                }
                else {
                    inflater.inflate(R.menu.menu_more_select_and_delete_recycler_view , popupMenu.getMenu());
                }
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int itemId = item.getItemId();
                        switch (itemId){
                            case R.id.menu_selectRecyclerView_btnSelect:

                                if ( productUnitModel.getProductUnitId() == 0){
                                    _onClickItemSelectUnit.onSelectProductUnit("");
                                }
                                else {
                                    _onClickItemSelectUnit.onSelectProductUnit(productUnitModel.getProductUnitTitle());
                                }
                                _unitIdDefault = productUnitModel.getProductUnitId();
                                setItemsSelectUnitToTargetBg(productUnitModel.getProductUnitId());

                                break;
                            case R.id.menu_selectRecyclerView_btnEdite:
                                _onClickItemSelectUnit.onEditProductUnit(productUnitModel.getProductUnitId());
                                break;

                            case R.id.menu_selectRecyclerView_btnDelete:
                                _onClickItemSelectUnit.onDeleteProductUnit(productUnitModel.getProductUnitId() , _unitIdDefault);
                                break;
                        }

                        return false;
                    }
                });

                popupMenu.show();
            }
        });
    }



    @Override
    public int getItemCount() {
        return _listUnits.size();
    }

    private void addToListItemSelectUnit(ItemSelectUnitViewHolder holder, long userUnitId) {

        ItemSelectUnit itemSelectUnit = new ItemSelectUnit();
        itemSelectUnit.setUnitId(userUnitId);
        itemSelectUnit.setUnitViewHolder(holder);
        _listUnitItems.add(itemSelectUnit);

    }

    private void setItemsSelectUnitToTargetBg(long userUnitPosition) {
        int colorDefault = _context.getResources().getColor(R.color.grey_100);
        int colorSelected = _context.getResources().getColor(R.color.lightBlue_500);
        int colorEmpty = _context.getResources().getColor(R.color.red_danger);

        int textColorWhite = _context.getResources().getColor(R.color.white);
        int textColorBlack = _context.getResources().getColor(R.color.black);

        for(int i=0 ; i<_listUnitItems.size() ; i++){
            ItemSelectUnit itemSelectUnit = _listUnitItems.get(i);

            if (itemSelectUnit.getUnitId() == userUnitPosition){
                itemSelectUnit.getUnitViewHolder()._cardUnit.setCardBackgroundColor(colorSelected);
                itemSelectUnit.getUnitViewHolder()._titleUnit.setTextColor(textColorWhite);
            }
            else {
                if (itemSelectUnit.getUnitId() == 0){
                    itemSelectUnit.getUnitViewHolder()._cardUnit.setCardBackgroundColor(colorEmpty);
                    itemSelectUnit.getUnitViewHolder()._titleUnit.setTextColor(textColorWhite);
                }
                else {
                    itemSelectUnit.getUnitViewHolder()._cardUnit.setCardBackgroundColor(colorDefault);
                    itemSelectUnit.getUnitViewHolder()._titleUnit.setTextColor(textColorBlack);
                }
            }
        }
    }




    public class ItemSelectUnitViewHolder extends RecyclerView.ViewHolder{
        ImageView _moreUnit;
        CardView _cardUnit;
        TextView _titleUnit;

        public ItemSelectUnitViewHolder(@NonNull View itemView) {
            super(itemView);
            _moreUnit = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemSelectUnit_moreUnit);
            _cardUnit = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSelectUnit_cardUnit);
            _titleUnit = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSelectUnit_titleUnit);
        }
    }


    public interface OnClickItemSelectUnit{
        void onSelectProductUnit(String productUnit);
        void onEditProductUnit(long unitId);
        void onDeleteProductUnit(long unitId , long productUnitSelected);
    }



    class ItemSelectUnit{
        private long unitId;
        private ItemSelectUnitViewHolder unitViewHolder;

        public long getUnitId() {
            return unitId;
        }

        public void setUnitId(long unitId) {
            this.unitId = unitId;
        }

        public ItemSelectUnitViewHolder getUnitViewHolder() {
            return unitViewHolder;
        }

        public void setUnitViewHolder(ItemSelectUnitViewHolder unitViewHolder) {
            this.unitViewHolder = unitViewHolder;
        }
    }

}
