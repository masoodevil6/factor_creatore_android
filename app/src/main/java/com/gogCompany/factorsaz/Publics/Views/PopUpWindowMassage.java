package com.gogCompany.factorsaz.Publics.Views;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.content.res.AppCompatResources;

import com.gogCompany.factorsaz.R;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class PopUpWindowMassage{

    int durationPopupWindow = 5000;
    private Toast _toast;


    PopupWindow _popupWindow;
    private  View view ;

    Context context;

    public PopUpWindowMassage(Context context){
        this.context = context;
    }






    public void showMassage(String massage , Boolean showBtn){
        preparePopUpWindowMassage(massage , showBtn);
    }
    public void showMassage(String massage){
        preparePopUpWindowMassage( massage , true);
    }


    public void preparePopUpWindowMassage(String message , Boolean showBtn){
        initToastMassage(message , showBtn);
    }

    private void initToastMassage(String message , Boolean showBtn){

        if (_toast != null) {
            _toast.cancel(); // لغو Toast قبلی اگر وجود دارد
        }

        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = layoutInflater.inflate(R.layout.custom_layout_toast_massage , null , false);
        View  layout  = (ViewGroup) view.findViewById(R.id.relativeLayout_layoutToastMassage_layout);

        TextView txtMassage = (TextView) layout.findViewById(R.id.textView_layoutToastMassage_massage);
        txtMassage.setText(message);

        Button closeButton = layout.findViewById(R.id.button_layoutToastMassage_dismiss);
        if (!showBtn){
            closeButton.setVisibility(View.GONE);
        }
        closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _toast.cancel();
            }
        });

        _toast = new Toast(context);
        _toast.setDuration(Toast.LENGTH_LONG);
        _toast.setView(layout);
        _toast.show();
    }







    private void initPopUpWindowMassage(){
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = layoutInflater.inflate(R.layout.custom_layout_toast_massage , null , false);
        Drawable drawable = (Drawable) AppCompatResources.getDrawable(context , R.drawable.drawable_form_pupop_window);

        _popupWindow = new PopupWindow(context);
        _popupWindow.setBackgroundDrawable(drawable);
        _popupWindow.setContentView(view);
        _popupWindow.setWidth(LinearLayout.LayoutParams.WRAP_CONTENT);
        _popupWindow.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private void readyPopUpWindowMassage(String message , Boolean showBtn){

        TextView txtMassage = (TextView) view.findViewById(R.id.textView_layoutToastMassage_massage);
        txtMassage.setText(message);

        Button btnDismiss = (Button) view.findViewById(R.id.button_layoutToastMassage_dismiss);
        if (!showBtn){
            _popupWindow.setFocusable(false);
            btnDismiss.setVisibility(View.GONE);
        }
        else{
            _popupWindow.setFocusable(true);
        }

        btnDismiss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _popupWindow.dismiss();
            }
        });


        Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                _popupWindow.dismiss();
            }
        };
        handler.postDelayed(runnable, durationPopupWindow);
    }



}
