package com.gogCompany.factorsaz.Publics.Views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

public class PopUpWindowMassage {

    OnStatePopUpWindowMassage onStatePopUpWindowMassage;
    List<String> listMassageId;

    int durationPopupWindow = 5000;
    private PopupWindow popupWindow;
    @SuppressLint("StaticFieldLeak")
    private static View view ;
    @SuppressLint("StaticFieldLeak")
    private static PopUpWindowMassage popUpWindowMassage;

    Context context;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PopUpWindowMassage(Context context){
        this.context = context;
        listMassageId = new ArrayList<>();

        preparePopUpWindowMassage();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public static PopUpWindowMassage getInstance(Context context){
        if (popUpWindowMassage == null){
            popUpWindowMassage = new PopUpWindowMassage(context);
        }
        return popUpWindowMassage;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparePopUpWindowMassage(){
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = layoutInflater.inflate(R.layout.custom_layout_toast_massage , null);
        Drawable drawable = (Drawable) context.getDrawable(R.drawable.drawable_form_pupop_window);

        popupWindow = new PopupWindow(context);
        popupWindow.setBackgroundDrawable(drawable);
        popupWindow.setContentView(view);
        popupWindow.setWidth(LinearLayout.LayoutParams.WRAP_CONTENT);
        popupWindow.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
    }


    public void showMassage(String massageId , String massage , Boolean showBtn){
        preparePopUpWindowMassage(massageId , massage , showBtn);
    }

    public void showMassage(String massage , Boolean showBtn){
        preparePopUpWindowMassage("" , massage , showBtn);
    }

    public void showMassage(String massage){
        preparePopUpWindowMassage("" , massage , true);
    }


    public void preparePopUpWindowMassage(String massageId , String message , Boolean showBtn){
        boolean existId = checkExistMassageIdInList(massageId);
        if (!existId){
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    popupWindow.showAtLocation(view, Gravity.BOTTOM, 0, 200);
                }
            }, 100);

            TextView txtMassage = (TextView) view.findViewById(R.id.textView_layoutToastMassage_massage);
            Button btnDismiss = (Button) view.findViewById(R.id.button_layoutToastMassage_dismiss);
            txtMassage.setText(message);

            if (!showBtn){
                popupWindow.setFocusable(false);
                btnDismiss.setVisibility(View.GONE);
            }
            else{
                popupWindow.setFocusable(true);
            }

            if (massageId.equals("")){
                listMassageId.add("massageId_"+(listMassageId.size()));
            }
            else {
                listMassageId.add("massageId_"+massageId);
            }

            actionWindow(massageId , btnDismiss);
        }
    }



    private void actionWindow(String massageId , Button btnDismiss){
        if (onStatePopUpWindowMassage != null){
            onStatePopUpWindowMassage.onShow();
        }


        Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                popupWindow.dismiss();
            }
        };
        handler.postDelayed(runnable, durationPopupWindow);

        btnDismiss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                popupWindow.dismiss();
            }
        });

        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                if (onStatePopUpWindowMassage != null){
                    onStatePopUpWindowMassage.onFinish();
                }

                removeMassageIdFromList(massageId);

                handler.removeCallbacks(runnable);
            }
        });

    }



    public boolean checkExistMassageIdInList(String massageId){
        boolean existId = false;
        for (int i=0 ; i<listMassageId.size(); i++){
            if (listMassageId.get(i).equals("massageId_"+massageId)){
                existId = true;
                break;
            }
        }
        return existId;
    }

    private void removeMassageIdFromList(String massageId) {
        for (int i=0 ; i<listMassageId.size(); i++){
            if (listMassageId.get(i).equals("massageId_"+massageId)){
                listMassageId.remove(i);
                break;
            }
        }
    }

    /// ========================================================
    /// 1
    public void setOnStatePopUpWindowMassage(OnStatePopUpWindowMassage onStatePopUpWindowMassage){
        this.onStatePopUpWindowMassage = onStatePopUpWindowMassage;
    }



    public interface OnStatePopUpWindowMassage{
        void onShow();
        void onFinish();
    }



}
