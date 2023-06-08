package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Form.FormFactorFragment;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;
import com.squareup.picasso.Picasso;


public class PageFormFragment extends Fragment implements IPageFormContract.IPageFormView , View.OnClickListener {

    IPageFormContract.IPageFormPresenter _pageFormPresenter;

    View _view;
    FrameLayout _layoutProgress;
    RelativeLayout _layoutInfoForm;
    Button _btnBack , _btnNext;
    Spinner _spinnerSelectSizeForm;
    ImageView _imageForm;
    View _btnZoomImage;
    TextView _txtStatusForm , _txtTitleForm;
    WebView _webTextDescriptionForm;
    RecyclerView _listPagesForm;




    long _factorId;
    long _formId;
    onClickButtons _onClickButtons;
    public PageFormFragment(long factorId , long formId , onClickButtons onClickButtons) {
        this._factorId = factorId;
        this._formId = formId;
        this._onClickButtons = onClickButtons;
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_page_form, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }


    private void castViews() {
        _btnBack = (Button) _view.findViewById(R.id.button_infoFormFragment_btnBack);
        _btnNext = (Button) _view.findViewById(R.id.button_infoFormFragment_btnNext);

        _layoutInfoForm = (RelativeLayout) _view.findViewById(R.id.linearLayout_infoFormFragment_layoutInfoForm);
        _layoutProgress = (FrameLayout) _view.findViewById(R.id.linearLayout_infoFormFragment_layoutProgress);

        _imageForm = (ImageView) _view.findViewById(R.id.imageView_infoFormFragment_imageForm);
        _btnZoomImage = (View) _view.findViewById(R.id.layout_infoFormFragment_btnZoomImage);
        _txtStatusForm = (TextView) _view.findViewById(R.id.textView_infoFormFragment_txtStatusForm);
        _txtTitleForm = (TextView) _view.findViewById(R.id.textView_infoFormFragment_txtTitleForm);
        _webTextDescriptionForm = (WebView) _view.findViewById(R.id.webView_infoFormFragment_txtDescriptionForm);
        _listPagesForm = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFormFragment_listPagesForm);
        _spinnerSelectSizeForm = (Spinner) _view.findViewById(R.id.spinner_infoFormFragment_spinnerSelectSizeForm);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _pageFormPresenter = new PageFormPresenter(getContext() , getActivity() , _factorId , _formId);
        _pageFormPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnBack.setOnClickListener(this);
        _btnNext.setOnClickListener(this);
        _btnZoomImage.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_infoFormFragment_btnBack:
                _onClickButtons.onClickGoBack(true);
                break;
            case R.id.button_infoFormFragment_btnNext:
                _pageFormPresenter.onCheckFinishSelectForm(_spinnerSelectSizeForm.getSelectedItem().toString());
                break;
            case R.id.layout_infoFormFragment_btnZoomImage:
                _pageFormPresenter.onClickBtnZoomImageForm();
                break;
        }
    }






    @Override
    public void onGetDataFormSelected(String formName, String formStatus, String formUrlImage, String formDescription) {
        _txtStatusForm.setText(formStatus);
        _txtTitleForm.setText(formName);
        Picasso.with(getContext()).load(formUrlImage).into(_imageForm);

        _webTextDescriptionForm.loadDataWithBaseURL(null, formDescription, "text/html", "utf-8", null);
        //_webTextDescriptionForm.setText(formDescription);
    }

    @Override
    public void onGetListPagesInForm(RecyclerViewItemPageForm recyclerViewItemPageForm, LinearLayoutManager linearLayoutManager) {
        _listPagesForm.setLayoutManager(linearLayoutManager);
        _listPagesForm.setAdapter(recyclerViewItemPageForm);
    }

    @Override
    public void onGetArrayAdapterPagesInForm(ArrayAdapter<String> arrayAdapter) {
        _spinnerSelectSizeForm.setAdapter(arrayAdapter);
    }



    @Override
    public void startLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.GONE);
        _layoutProgress.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.VISIBLE);
        _layoutProgress.setVisibility(View.GONE);
    }

    @Override
    public void existErrorForForm(boolean unauthenticated) {
        _onClickButtons.onClickGoBack( unauthenticated);
    }

    @Override
    public void onSuccessFinish(long formId , String pageTitle) {
        _onClickButtons.onClickGoNext(pageTitle , formId);
    }

    @Override
    public void onFailedFinishSelectedForm(String slug) {
        _onClickButtons.onGetNotActiveForm(slug);
    }






    @Override
    public void onDestroyView() {
        _pageFormPresenter.onDetach();
        super.onDestroyView();
    }




    //// ============================================================
    public interface onClickButtons{
        void onGetNotActiveForm(String subscribeSlug);
        void onClickGoNext(String pageTitle ,long formId);
        void onClickGoBack(boolean unauthenticated);
    }
}