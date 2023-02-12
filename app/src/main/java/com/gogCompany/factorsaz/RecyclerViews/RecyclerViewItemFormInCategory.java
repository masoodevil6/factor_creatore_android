package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class RecyclerViewItemFormInCategory extends RecyclerView.Adapter<RecyclerViewItemFormInCategory.ItemFormInCategoryViewHolder> {

    Context _context;
    List<FormModel> _listForms;
    OnClickItemFormInCategoryFactor _onClickItemFormInCategoryFactor;
    public RecyclerViewItemFormInCategory(Context context , List<FormModel> listForms , OnClickItemFormInCategoryFactor onClickItemFormInCategoryFactor){
        _context = context;
        _listForms = listForms;
        _onClickItemFormInCategoryFactor = onClickItemFormInCategoryFactor;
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
        int colorActive = _context.getResources().getColor(R.color.green_400);

        holder._formTxtStatusForm.setCardBackgroundColor(colorDeActive);
        if (itemForm.isActive()){
            holder._formTxtStatusForm.setCardBackgroundColor(colorActive);
        }

        holder._txtStatusForm.setText(itemForm.getActiveText());
        holder._txtNameForm.setText(itemForm.getName());
        holder._btnSelectForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemFormInCategoryFactor.onSelectForm(itemForm.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listForms.size();
    }

    public class ItemFormInCategoryViewHolder extends RecyclerView.ViewHolder{

        TextView _txtNameForm , _txtStatusForm;
        CardView _formTxtStatusForm;
        Button _btnSelectForm;

        public ItemFormInCategoryViewHolder(@NonNull View itemView) {
            super(itemView);

            _txtNameForm = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemFormInCategory_txtNameForm);
            _formTxtStatusForm = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemFormInCategory_formTxtStatusForm);
            _txtStatusForm = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemFormInCategory_txtStatusForm);
            _btnSelectForm = (Button) itemView.findViewById(R.id.button_recyclerViewItemFormInCategory_btnSelectForm);
        }
    }

    public interface OnClickItemFormInCategoryFactor{
        void onSelectForm(long formId);
    }
}
