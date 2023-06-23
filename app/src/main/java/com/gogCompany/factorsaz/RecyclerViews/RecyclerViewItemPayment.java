package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gogCompany.factorsaz.R;
//import com.pixplicity.sharp.Sharp;
import com.squareup.picasso.Picasso;

import org.eazegraph.lib.utils.Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.Banks.BankModel;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class RecyclerViewItemPayment extends RecyclerView.Adapter<RecyclerViewItemPayment.ItemPaymentViewHolder> {

    List<ItemPaymentViewHolder> listLayoutPayment = new ArrayList<>();
    private static OkHttpClient httpClient;

    Context _context;
    List<BankModel> _listBanks;
    OnClickItemPayment _onClickItemPayment;
    public RecyclerViewItemPayment(Context context ,List<BankModel> listBanks , OnClickItemPayment onClickItemPayment){
        this._context = context;
        this._listBanks = listBanks;
        this._onClickItemPayment = onClickItemPayment;

        if (httpClient == null) {
            httpClient = new OkHttpClient.Builder()
                    .cache(new Cache(context.getCacheDir(), 5 * 1024 * 1014))
                    .build();
        }
    }


    @NonNull
    @Override
    public ItemPaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_payment , parent , false);
        ItemPaymentViewHolder itemViewHolder = new ItemPaymentViewHolder(view);
        listLayoutPayment.add(itemViewHolder);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemPaymentViewHolder holder, int position) {
        BankModel itemBank = _listBanks.get(position);

        if (position == 0){
            setOnclickItemPayment(holder , itemBank.getClassName());
        }

        Request request = new Request.Builder().url(itemBank.getImage()).build();
        httpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                holder._imgPayment.setImageResource(R.drawable.icon_not_exist_image_gray);
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                InputStream stream = response.body().byteStream();
                //Sharp.loadInputStream(stream).into(holder._imgPayment);
                //implementation "com.pixplicity.sharp:library:1.1.0"
                stream.close();
            }
        });

        holder._formClickablePayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setOnclickItemPayment(holder , itemBank.getClassName());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listBanks.size();
    }


    public void setOnclickItemPayment(ItemPaymentViewHolder holder , String paymentName){
        for (ItemPaymentViewHolder itemViewHolder: listLayoutPayment) {
            itemViewHolder.setBackgroundDefaultBorder();
        }
        holder._formPayment.setCardBackgroundColor(_context.getResources().getColor(R.color.lightBlue_300));

        _onClickItemPayment.onclickItemPayment(paymentName);
    }


    public class ItemPaymentViewHolder extends RecyclerView.ViewHolder{

        CardView _formPayment , _formClickablePayment;
        ImageView _imgPayment;

        public ItemPaymentViewHolder(@NonNull View itemView) {
            super(itemView);

            _formPayment = (CardView)itemView.findViewById(R.id.cardView_recyclerViewItemBank_formPayment);
            _formClickablePayment = (CardView)itemView.findViewById(R.id.cardView_recyclerViewItemBank_formClickablePayment);
            _imgPayment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemBank_imgPayment);
        }

        public void setBackgroundDefaultBorder(){
            _formPayment.setCardBackgroundColor(_context.getResources().getColor(R.color.grey_300));
        }

    }

    public interface OnClickItemPayment{
        void onclickItemPayment(String paymentName);
    }
}
