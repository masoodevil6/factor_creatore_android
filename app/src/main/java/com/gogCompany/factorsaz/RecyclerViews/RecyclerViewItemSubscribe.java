package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.Forms.FormSelectedModel;
import Retrofit.Models.Subscribes.SubscribesModel;

public class RecyclerViewItemSubscribe extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM_SUBSCRIBE = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<SubscribesModel> _listSubscribes;
    OnClickItemSubscribe _onClickItemSubscribe;
    public RecyclerViewItemSubscribe(Context context , List<SubscribesModel> listSubscribes , OnClickItemSubscribe onClickItemSubscribe){
        _context = context;
        _listSubscribes = listSubscribes;
        _onClickItemSubscribe = onClickItemSubscribe;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_SUBSCRIBE) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_subscribe , parent ,false);
            return  new ItemSubscribeViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new  ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemSubscribeViewHolder) {
            prepareHolderItemSubscribe((ItemSubscribeViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }

    private void prepareHolderItemSubscribe(ItemSubscribeViewHolder holder, int position) {
        SubscribesModel itemSubscribe = _listSubscribes.get(position);

        holder._titleSubscribe.setText(itemSubscribe.getTitle());
        holder._describeSubscribe.loadDataWithBaseURL(null, itemSubscribe.getDescriptionHtml(), "text/html", "utf-8", null);
        holder._durationSubscribe.setText(itemSubscribe.getDurationText());

        if (itemSubscribe.getOffPrice() > 0){
            holder._formRealPriceSubscribe.setVisibility(View.VISIBLE);
        }
        else {
            holder._formRealPriceSubscribe.setVisibility(View.GONE);
        }

        if (itemSubscribe.getActive()){
            holder._titleActive.setVisibility(View.VISIBLE);
        }
        else{
            holder._titleActive.setVisibility(View.INVISIBLE);
        }

        holder._realPriceSubscribe.setText(itemSubscribe.getRealPriceText());
        holder._totalPriceSubscribe.setText(itemSubscribe.getTotalPriceText());

        holder._btnFormsSubscribe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemSubscribe.onClickShowForms(itemSubscribe.getSlug());
            }
        });


        List<FormSelectedModel> listForms = itemSubscribe.getForms();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);

        RecyclerViewItemFormSelected recyclerViewItemFormSelected = new RecyclerViewItemFormSelected(_context, listForms, new RecyclerViewItemFormSelected.OnClickItemForm() {
            @Override
            public void onClickImageForm(String imageSrc) {
                if (imageSrc != null && !imageSrc.equals("")){
                    _onClickItemSubscribe.onClickImageForm(imageSrc);
                }
            }
        });

        holder._ListForms.setLayoutManager(linearLayoutManager);
        holder._ListForms.setAdapter(recyclerViewItemFormSelected);
    }

    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {

    }


    @Override
    public int getItemCount() {
        if (_listSubscribes == null){
            return 0;
        }
        else {
            return _listSubscribes.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listSubscribes.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_SUBSCRIBE;
        }
    }


    public class ItemSubscribeViewHolder extends RecyclerView.ViewHolder{

        TextView _titleSubscribe , _durationSubscribe , _realPriceSubscribe , _totalPriceSubscribe;
        WebView _describeSubscribe;
        LinearLayout _formRealPriceSubscribe;
        Button _btnFormsSubscribe;
        CardView _titleActive;
        RecyclerView _ListForms;

        public ItemSubscribeViewHolder(@NonNull View itemView) {
            super(itemView);
            _titleSubscribe = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSubscribe_titleSubscribe);
            _describeSubscribe = (WebView) itemView.findViewById(R.id.webView_recyclerViewItemSubscribe_describeSubscribe);
            _durationSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_durationSubscribe);
            _formRealPriceSubscribe = (LinearLayout) itemView.findViewById(R.id.linearLayout_customFormPriceSubscribe_formRealPriceSubscribe);
            _realPriceSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_realPriceSubscribe);
            _totalPriceSubscribe = (TextView) itemView.findViewById(R.id.textView_customFormPriceSubscribe_totalPriceSubscribe);
            _btnFormsSubscribe = (Button) itemView.findViewById(R.id.button_recyclerViewItemSubscribe_btnFormsSubscribe);
            _titleActive = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSubscribe_titleActive);
            _ListForms = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewItemSubscribe_ListForms);
        }
    }

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }


    public interface OnClickItemSubscribe {
        void onClickShowForms(String subscribeSlug);
        void onClickImageForm(String imageSrc);
    }
}
