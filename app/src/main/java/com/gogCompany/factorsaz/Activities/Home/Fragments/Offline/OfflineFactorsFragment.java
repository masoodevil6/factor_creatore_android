package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFromSelected;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemOfflineFactor;


public class OfflineFactorsFragment extends Fragment implements IOfflineFactorsContract.OfflineFactorView , View.OnClickListener  {

    IOfflineFactorsContract.OfflineFactorPresenter _offlineFactorPresenter;
    boolean _viewCreated = false;
    View _view;

    RecyclerView _listOfflineFactors;
    EditText _editTextSearchResNum;
    CardView _btnSearchFactor;
    SwipeRefreshLayout _layoutOfflineFactors ;
    FrameLayout _layoutProgressSearch, _layoutNotExistFactor;
    Button _btnGoToAddFactor;
    CardView _FormListFormSelected;
    RecyclerView _listFormSelected;



    static OnGetFunc _onGetFunc;
    public static OfflineFactorsFragment newInstance() {
        return new OfflineFactorsFragment();
    }

    public void setOnGetFunc(OnGetFunc onGetFunc){
        _onGetFunc = onGetFunc;
    }

    public OfflineFactorsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_offline_factors, container, false);
        return _view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
        _viewCreated = true;
    }


    private void castViews() {
        _listOfflineFactors = (RecyclerView) _view.findViewById(R.id.recyclerView_fragmentOfflineActivity_listOfflineFactors);
        _editTextSearchResNum = (EditText) _view.findViewById(R.id.editText_fragmentOfflineFactor_editTextSearchResNum);
        _btnSearchFactor = (CardView) _view.findViewById(R.id.cardView_fragmentOfflineFactor_btnSearchFactor);
        _layoutOfflineFactors = (SwipeRefreshLayout) _view.findViewById(R.id.swipRefreshLayout_fragmentOfflineActivity_layoutOfflineFactors);
        _layoutProgressSearch = (FrameLayout) _view.findViewById(R.id.linearLayout_fragmentOfflineActivity_layoutProgressSearch);
        _layoutNotExistFactor = (FrameLayout) _view.findViewById(R.id.frameLayout_fragmentOfflineFactors_layoutNotExistFactor);
        _btnGoToAddFactor = (Button) _view.findViewById(R.id.button_fragmentOfflineFactors_btnGoToAddFactor);

        _FormListFormSelected = (CardView) _view.findViewById(R.id.view_offlineFactorFragment_formListFormsSelected);
        _listFormSelected = (RecyclerView) _view.findViewById(R.id.recyclerView_offlineFactorFragment_listFormSelected);
    }

    private void preparationMVP() {
        _offlineFactorPresenter = new OfflineFactorPresenter(getContext() , getActivity());
        _offlineFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnSearchFactor.setOnClickListener(this);
        _btnGoToAddFactor.setOnClickListener(this);

        _layoutOfflineFactors.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getOfflineFactor();
                _layoutOfflineFactors.setRefreshing(false);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        getOfflineFactor();
    }


    @Override
    public void loadingGetData() {
        _layoutOfflineFactors.setVisibility(View.GONE);
        _layoutProgressSearch.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingData() {
        _layoutOfflineFactors.setVisibility(View.VISIBLE);
        _layoutProgressSearch.setVisibility(View.GONE);
    }

    @Override
    public void onGetListOfflineFactors(RecyclerViewItemOfflineFactor recyclerViewItemOfflineFactor, LinearLayoutManager linearLayoutManager, boolean existFactor) {
        if (existFactor){
            _layoutOfflineFactors.setVisibility(View.VISIBLE);
            _layoutNotExistFactor.setVisibility(View.GONE);
        }
        else {
            _layoutOfflineFactors.setVisibility(View.GONE);
            _layoutNotExistFactor.setVisibility(View.VISIBLE);
        }

        _listOfflineFactors.setLayoutManager(linearLayoutManager);
        _listOfflineFactors.setAdapter(recyclerViewItemOfflineFactor);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.cardView_fragmentOfflineFactor_btnSearchFactor:
                getOfflineFactor();
                break;
            case R.id.button_fragmentOfflineFactors_btnGoToAddFactor:
                _onGetFunc.gotoAddFactor();
                break;
        }
    }


    @Override
    public void hideFormSelected() {
        _FormListFormSelected.setVisibility(View.GONE);
    }

    @Override
    public void showFormSelected() {
        _FormListFormSelected.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetListFormsSelected(RecyclerViewItemFromSelected recyclerViewItemFromSelected, LinearLayoutManager linearLayoutManager) {
        _listFormSelected.setLayoutManager(linearLayoutManager);
        _listFormSelected.setAdapter(recyclerViewItemFromSelected);
    }

    @Override
    public void getErrorAndGoToLoginFragment(String msgError) {
        _onGetFunc.getErrorAndGoToLoginFragment(msgError);
    }


    @Override
    public void onDestroyView() {
        _offlineFactorPresenter.onDetach();
        super.onDestroyView();
    }

    //// =========================================
    public void getOfflineFactor(){
        if (_offlineFactorPresenter != null){
            _offlineFactorPresenter.getOfflineFactor(!(_editTextSearchResNum.getText().toString().equals("")) ? _editTextSearchResNum.getText().toString() : "");
        }
    }


    public interface OnGetFunc {
        void gotoAddFactor();
        void getErrorAndGoToLoginFragment(String msgError);
    }
}