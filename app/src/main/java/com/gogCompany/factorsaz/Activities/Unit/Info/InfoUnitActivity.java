package com.gogCompany.factorsaz.Activities.Unit.Info;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitActivity;
import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitPresenter;
import com.gogCompany.factorsaz.R;

public class InfoUnitActivity extends AppCompatActivity implements IInfoUnitContract.InfoUnitView{

    IInfoUnitContract.InfoUnitPresenter _infoUnitPresenter;
    int _unitId = 0;

    public InfoUnitActivity(int unitId){
        _unitId = unitId;
    }
    public InfoUnitActivity(){}


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_unit);

        castViews();
        preparationMVP();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _infoUnitPresenter = new InfoUnitPresenter(InfoUnitActivity.this , _unitId);
        _infoUnitPresenter.onAttach(this);
    }

    @Override
    protected void onDestroy() {
        _infoUnitPresenter.onDetach();
        super.onDestroy();
    }
}