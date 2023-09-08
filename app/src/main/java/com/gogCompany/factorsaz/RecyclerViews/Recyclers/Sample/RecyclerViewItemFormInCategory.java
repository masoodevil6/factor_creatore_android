package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormImageModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class RecyclerViewItemFormInCategory extends RecyclerView.Adapter<RecyclerViewItemFormInCategory.ItemFormInCategoryViewHolder> {

    String _titleSelectForm;

    Context _context;
    List<FormModel> _listForms;
    OnClickItemFormInCategoryFactor _onClickItemFormInCategoryFactor;
    public RecyclerViewItemFormInCategory(Context context , List<FormModel> listForms , OnClickItemFormInCategoryFactor onClickItemFormInCategoryFactor){
        _context = context;
        _listForms = listForms;
        _onClickItemFormInCategoryFactor = onClickItemFormInCategoryFactor;

        _titleSelectForm = _context.getString(R.string.button_exportActivity_textSelectForm);
    }

    @NonNull
    @Override
    public ItemFormInCategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form_in_category , parent , false);
        return new ItemFormInCategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemFormInCategoryViewHolder holder, int position) {
        FormModel itemForm = _listForms.get(position);

        int colorDeActive = _context.getResources().getColor(R.color.red_400);
        int colorActive = _context.getResources().getColor(R.color.lightBlue_500);

        holder._btnSelectForm.setText(" [ " +itemForm.getActiveText() + " ] " + _titleSelectForm);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            holder._btnSelectForm.setBackgroundTintList(ColorStateList.valueOf(colorDeActive));
            if (itemForm.isActive()){
                holder._btnSelectForm.setBackgroundTintList(ColorStateList.valueOf(colorActive));
            }
        }
        holder._itemFormCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemFormInCategoryFactor.onSelectForm(itemForm.getId());
            }
        });
        holder._btnSelectForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemFormInCategoryFactor.onSelectForm(itemForm.getId());
            }
        });



        FormImageModel formImageModel = itemForm.getImages();
        if (formImageModel !=null ){
            String imageFormSrc =  itemForm.getImages().getCurrentImageSource();
            Picasso.with(_context).load(imageFormSrc).into(holder._imageForm);

            holder._btnZoomImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    _onClickItemFormInCategoryFactor.onShowWebImageForm(imageFormSrc);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return _listForms.size();
    }

    public class ItemFormInCategoryViewHolder extends RecyclerView.ViewHolder{

        CardView _itemFormCategory;
        Button _btnSelectForm;
        ImageView _imageForm;
        View _btnZoomImage;

        public ItemFormInCategoryViewHolder(@NonNull View itemView) {
            super(itemView);

            _itemFormCategory = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemFormInCategory_itemFormCategory);
            _btnSelectForm = (Button) itemView.findViewById(R.id.button_recyclerViewItemFormInCategory_btnSelectForm);

            _imageForm = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemFormInCategory_imageForm);
            _btnZoomImage = (View) itemView.findViewById(R.id.layout_recyclerViewItemFormInCategory_btnZoomImage);
        }
    }

    public interface OnClickItemFormInCategoryFactor{
        void onSelectForm(long formId);
        void onShowWebImageForm(String formImage);
    }
}
