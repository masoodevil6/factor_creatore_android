package com.gogCompany.factorsaz.Activities.Form.List;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.Activities.Export.ExportPresenter;
import com.gogCompany.factorsaz.R;

public class ListFormActivity extends AppCompatActivity implements ListFormContract.ListFormView ,  View.OnClickListener{

    ListFormContract.ListFormPresenter _listFormPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_form);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _listFormPresenter = new ListFormPresenter(ListFormActivity.this , this);
        _listFormPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            /*case R.id.button_completeFactorFragment_btnCancel:
                _onClickButtons.onClickCancel();
                break;*/
        }
    }


    @Override
    protected void onDestroy() {
        _listFormPresenter.onDetach();
        super.onDestroy();
    }


}