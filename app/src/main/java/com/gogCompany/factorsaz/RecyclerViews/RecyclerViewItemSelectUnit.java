package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;

public class RecyclerViewItemSelectUnit extends RecyclerView.Adapter<RecyclerViewItemSelectUnit.ItemSelectUnitViewHolder> {

    List<ItemSelectUnit> _listUnitItems = new ArrayList<>();
    String _textSelectedEmpty;


    Context _context;
    String _unitTitleDefault;
    List<ProductUnitModel> _listUnits = new ArrayList<>();
    OnClickItemSelectUnit _onClickItemSelectUnit;
    public RecyclerViewItemSelectUnit(Context context ,String  unitTitleDefault, List<ProductUnitModel> listUnits , OnClickItemSelectUnit onClickItemSelectUnit){
        this._context = context;
        this._unitTitleDefault = unitTitleDefault;
        this._onClickItemSelectUnit = onClickItemSelectUnit;
        _textSelectedEmpty = _context.getString(R.string.textView_recyclerViewItemSelectStore_titleDeleteStore);

        ProductUnitModel productUnitModel = new ProductUnitModel();
        productUnitModel.setProductUnitTitle(_textSelectedEmpty);
        this._listUnits.add(productUnitModel);
        this._listUnits.addAll(listUnits);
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

        addToListItemSelectUnit(holder , productUnitModel.getProductUnitTitle());
        if (_unitTitleDefault == null || _unitTitleDefault.equals("")){
            setItemsSelectUnitToTargetBg(_textSelectedEmpty);
        }
        else {
            setItemsSelectUnitToTargetBg(_unitTitleDefault);
        }
        holder._titleUnit.setText(productUnitModel.getProductUnitTitle());

        int unitPosition = position;
        holder._cardUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (unitPosition == 0){
                    _onClickItemSelectUnit.onSelectProductUnit("");
                }
                else {
                    _onClickItemSelectUnit.onSelectProductUnit(productUnitModel.getProductUnitTitle());
                }
                setItemsSelectUnitToTargetBg(productUnitModel.getProductUnitTitle());

            }
        });
    }

    @Override
    public int getItemCount() {
        return _listUnits.size();
    }

    private void addToListItemSelectUnit(ItemSelectUnitViewHolder holder, String userUnitTitle) {
        boolean existInList = false;
        for (ItemSelectUnit itemSelectUnit: _listUnitItems) {
            if (itemSelectUnit.getUnitTitle().equals(userUnitTitle)){
                existInList = true;
                break;
            }
        }
        if (!existInList){
            ItemSelectUnit itemSelectUnit = new ItemSelectUnit();
            itemSelectUnit.setUnitTitle(userUnitTitle);
            itemSelectUnit.setUnitViewHolder(holder);
            _listUnitItems.add(itemSelectUnit);
        }
    }

    private void setItemsSelectUnitToTargetBg(String userUnitTitle) {
        int colorDefault = _context.getResources().getColor(R.color.grey_100);
        int colorSelected = _context.getResources().getColor(R.color.lightBlue_500);
        int colorEmpty = _context.getResources().getColor(R.color.red_danger);

        int textColorWhite = _context.getResources().getColor(R.color.white);
        int textColorBlack = _context.getResources().getColor(R.color.black);

        boolean selected = false;
        for(int i=0 ; i<_listUnitItems.size() ; i++){
            ItemSelectUnit itemSelectUnit = _listUnitItems.get(i);

            if (itemSelectUnit.getUnitTitle().trim().equals(userUnitTitle) && !selected){
                itemSelectUnit.getUnitViewHolder()._cardUnit.setCardBackgroundColor(colorSelected);
                itemSelectUnit.getUnitViewHolder()._titleUnit.setTextColor(textColorWhite);
                selected = true;
            }
            else {
                if (i == 0){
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
        CardView _cardUnit;
        TextView _titleUnit;

        public ItemSelectUnitViewHolder(@NonNull View itemView) {
            super(itemView);
            _cardUnit = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSelectUnit_cardUnit);
            _titleUnit = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSelectUnit_titleUnit);
        }
    }


    public interface OnClickItemSelectUnit{
        void onSelectProductUnit(String productUnit);
    }



    class ItemSelectUnit{
        private String unitTitle;
        private ItemSelectUnitViewHolder unitViewHolder;

        public String getUnitTitle() {
            return unitTitle;
        }

        public void setUnitTitle(String unitTitle) {
            this.unitTitle = unitTitle;
        }

        public ItemSelectUnitViewHolder getUnitViewHolder() {
            return unitViewHolder;
        }

        public void setUnitViewHolder(ItemSelectUnitViewHolder unitViewHolder) {
            this.unitViewHolder = unitViewHolder;
        }
    }

}
