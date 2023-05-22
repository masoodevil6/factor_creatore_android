package com.gogCompany.factorsaz.Activities.AboutUs;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.Activities.Export.ExportPresenter;
import com.gogCompany.factorsaz.Activities.Store.List.ListStoreActivity;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSocial;

public class AboutUsActivity extends AppCompatActivity implements IAboutUsContract.AboutUsView{

    IAboutUsContract.AboutUsPresenter _aboutUsPresenter;

    Toolbar _toolbar;
    FrameLayout _layoutData;
    View _checkNet;
    TextView _titleAppName , _txtAddress , _txtEmail , _txtPhone , _txtVersion;
    WebView _textAboutUs;
    RecyclerView _listSocial;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_aboutUsActivity);
        _toolbar.setTitle(this.getString(R.string.textView_aboutUsActivity_titlePage));
        setSupportActionBar(_toolbar);

        _checkNet = (View) findViewById(R.id.layout_aboutUsActivity_layoutProgress);
        _layoutData = (FrameLayout) findViewById(R.id.frameLayout_aboutUsActivity_layoutData);
        _titleAppName = (TextView) findViewById(R.id.textView_aboutUsActivity_titleAppName);
        _textAboutUs = (WebView) findViewById(R.id.webView_aboutUsActivity_textAboutUs);
        _txtAddress = (TextView) findViewById(R.id.textView_aboutUsActivity_txtAddress);
        _txtEmail = (TextView) findViewById(R.id.textView_aboutUsActivity_txtEmail);
        _txtPhone = (TextView) findViewById(R.id.textView_aboutUsActivity_txtPhone);
        _txtVersion = (TextView) findViewById(R.id.textView_aboutUsActivity_txtVersion);
        _listSocial = (RecyclerView) findViewById(R.id.recyclerView_aboutUsActivity_listSocial);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_public_layout_with_back_and_title , menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.menu_public_btnHome:
                _aboutUsPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _aboutUsPresenter = new AboutUsPresenter(AboutUsActivity.this , this , _checkNet);
        _aboutUsPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void startLoadingAboutUs() {
        _layoutData.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingAboutUs() {
        _layoutData.setVisibility(View.VISIBLE);
    }

    @Override
    public void getDataAboutUs(String appName, String aboutUs, String address, String phone, String email, String appVersion) {
        _titleAppName.setText(appName);
        _textAboutUs.loadDataWithBaseURL(null, aboutUs, "text/html", "utf-8", null);
        _txtAddress.setText(address);
        _txtEmail.setText(email);
        _txtPhone.setText(phone);
        _txtVersion.setText(appVersion);
    }

    @Override
    public void onGetListSocials(RecyclerViewItemSocial recyclerViewItemSocial, LinearLayoutManager linearLayoutManager) {
        _listSocial.setLayoutManager(linearLayoutManager);
        _listSocial.setAdapter(recyclerViewItemSocial);
    }


    @Override
    protected void onDestroy() {
        _aboutUsPresenter.onDetach();
        super.onDestroy();
    }


}