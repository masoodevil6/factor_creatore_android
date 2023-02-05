package com.gogCompany.factorsaz.Publics.Views;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.R;

public class DialogConfirmDelete {

    OnGetResultDeleteConfirm _onGetResultDeleteConfirm;
    Dialog _dialog;
    LinearLayout _layoutButtons;
    ProgressBar _progress;

    Context _context;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public DialogConfirmDelete(Context context){
        _context = context;
        prepareDialogWindow();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void prepareDialogWindow() {
        _dialog = new Dialog(_context);
        _dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        _dialog.setCancelable(false);
        _dialog.setContentView(R.layout.custom_layout_confirm_delete);

        _layoutButtons = (LinearLayout) _dialog.findViewById(R.id.linearLayout_layoutDeleteConfirm_layoutButtons);
        _progress = (ProgressBar) _dialog.findViewById(R.id.progressBar_layoutDeleteConfirm_progress);
    }

    public void show(long requestId, OnGetResultDeleteConfirm onGetResultDeleteConfirm){
        _onGetResultDeleteConfirm = onGetResultDeleteConfirm;
        _dialog.show();
        Button doDelete = (Button) _dialog.findViewById(R.id.button_layoutDeleteConfirm_doRequest);
        Button dismiss = (Button) _dialog.findViewById(R.id.button_layoutDeleteConfirm_dismiss);

        doDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onGetResultDeleteConfirm.doDelete(requestId);
            }
        });

        dismiss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _dialog.dismiss();
            }
        });
    }

    public void ShowLoadingDialog(){
        _layoutButtons.setVisibility(View.GONE);
        _progress.setVisibility(View.VISIBLE);
    }
    public void ShowButtonDialog(){
        _progress.setVisibility(View.GONE);
        _layoutButtons.setVisibility(View.VISIBLE);
    }
    public void DismisDialog(){
        _dialog.dismiss();
    }




    public interface OnGetResultDeleteConfirm {
        void doDelete(long requestId);
    }

}
