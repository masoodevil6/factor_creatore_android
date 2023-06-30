package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormPageModel;

public class RecyclerViewItemPageForm extends RecyclerView.Adapter<RecyclerViewItemPageForm.ItemPageInFormViewHolder> {

    Context _context;
    List<InfoFormPageModel> _listPage;
    public RecyclerViewItemPageForm(Context context , List<InfoFormPageModel> listPage){
        _context = context;
        _listPage = listPage;
    }


    @NonNull
    @Override
    public ItemPageInFormViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_page_form_table , parent , false);
        return new ItemPageInFormViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemPageInFormViewHolder holder, int position) {
        InfoFormPageModel itemPage = _listPage.get(position);

        holder._txtNameSize.setText(itemPage.getSize().getName());
        holder._txtNumSize.setText(itemPage.getSize().getSize());
        holder._txtNumInPage.setText(itemPage.getNumInPageUnit());
    }

    @Override
    public int getItemCount() {
        return _listPage.size();
    }

    public class ItemPageInFormViewHolder extends RecyclerView.ViewHolder{
        TextView _txtNameSize , _txtNumSize , _txtNumInPage;
        public ItemPageInFormViewHolder(@NonNull View itemView) {
            super(itemView);
            _txtNameSize = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPageForm_txtNameSize);
            _txtNumSize = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPageForm_txtNumSize);
            _txtNumInPage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemPageForm_txtNumInPage);
        }
    }

}
