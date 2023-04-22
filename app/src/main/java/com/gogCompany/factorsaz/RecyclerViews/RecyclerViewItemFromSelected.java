package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class RecyclerViewItemFromSelected extends RecyclerView.Adapter<RecyclerViewItemFromSelected.ItemFormSelectedViewHolder> {

    Context _context;
    List<FormModel> _listForm;
    OnClickItemForm _onClickItemForm;
    public RecyclerViewItemFromSelected(Context context , List<FormModel> listForm , OnClickItemForm onClickItemForm){
        _context = context;
        _listForm = listForm;
        _onClickItemForm = onClickItemForm;
    }

    @NonNull
    @Override
    public ItemFormSelectedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form_selected , parent ,false);
        return new ItemFormSelectedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemFormSelectedViewHolder holder, int position) {
        FormModel itemForm = _listForm.get(position);

        holder._titleSubscribe.setText(itemForm.getName());
        Picasso.with(_context).load(itemForm.getImages().getCurrentImageSource()).into(holder._imgSubscribe);


        holder._btnZoomImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickImageForm(itemForm.getImages().getCurrentImageSource());
            }
        });

        holder._itemFormSelected.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickNewFactor(itemForm.getId());
            }
        });

        holder._gotoNewFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickNewFactor(itemForm.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listForm.size();
    }

    public class ItemFormSelectedViewHolder extends RecyclerView.ViewHolder{

        CardView _itemFormSelected;
        TextView _titleSubscribe;
        ImageView _imgSubscribe;
        Button _gotoNewFactor;
        View _btnZoomImage;

        public ItemFormSelectedViewHolder(@NonNull View itemView) {
            super(itemView);

            _itemFormSelected = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemFormSelected_itemFormSelected);
            _titleSubscribe = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemFormSelected_titleSubscribe);
            _imgSubscribe = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemFormSelected_imgSubscribe);
            _gotoNewFactor = (Button) itemView.findViewById(R.id.button_recyclerViewItemFormSelected_gotoNewFactor);
            _btnZoomImage = (View) itemView.findViewById(R.id.layout_recyclerViewItemFormSelected_btnZoomImage);
        }
    }


    public interface OnClickItemForm {
        void onClickNewFactor(long formId);
        void onClickImageForm(String imageSrc);
    }
}
