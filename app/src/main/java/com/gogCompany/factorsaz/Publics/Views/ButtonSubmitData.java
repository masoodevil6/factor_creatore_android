package com.gogCompany.factorsaz.Publics.Views;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

public class ButtonSubmitData {

    View view;
    TextView Button;
    ImageView iconButton;
    ProgressBar progress;
    OnClickButtonSubmit onClickButtonSubmit;

    public ButtonSubmitData(View view , String titleButton , OnClickButtonSubmit onClickButtonSubmit){
        this.view = view;
        Button = (TextView) view.findViewById(R.id.textView_layoutButtonSubmit_titleButton);
        progress = (ProgressBar) view.findViewById(R.id.progressBar_layoutButtonSubmit_progress);
        iconButton = (ImageView) view.findViewById(R.id.imageView_layoutButtonSubmit_iconButton);
        Button.setText(titleButton);
        this.onClickButtonSubmit = onClickButtonSubmit;
        showButton();
    }

    public void showButton(){
        Button.setVisibility(View.VISIBLE);
        iconButton.setVisibility(View.VISIBLE);
        progress.setVisibility(View.GONE);

        Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickButtonSubmit.onclick();
            }
        });
    }

    public void showProgress(){
        progress.setVisibility(View.VISIBLE);
        Button.setVisibility(View.GONE);
        iconButton.setVisibility(View.GONE);
    }


    public interface OnClickButtonSubmit{
        void onclick();
    }



}
