package com.gogCompany.factorsaz.Activities.Comments.List;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemComment;

public class ListCommentActivity extends AppCompatActivity implements IListCommentContract.ListCommentView  , View.OnClickListener{

    IListCommentContract.ListCommentPresenter _listCommentPresenter;

    Toolbar _toolbar;
    RecyclerView _listComments;
    View _checkNet;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_comment);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_listCommentActivity);
        _toolbar.setTitle(this.getString(R.string.textView_listCommentActivity_titlePage));
        setSupportActionBar(_toolbar);

        _listComments = (RecyclerView) findViewById(R.id.recyclerView_listCommentActivity_listComments);
        _checkNet = (View) findViewById(R.id.layout_listCommentActivity_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listCommentPresenter = new ListCommentPresenter(ListCommentActivity.this , this , _checkNet , _listComments);
        _listCommentPresenter.onAttach(this);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_public_layout_with_comment_and_back_and_title , menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.menu_public_btnHome:
                _listCommentPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
            case R.id.menu_public_btnAddComment:
                _listCommentPresenter.goToAddCommentActivity();
                return  true;
        }
        return  false;
    }



    private void actionPage() {

    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
           /* case R.id.linearLayout_infoFactorActivity_btnShowFormStore:
                _infoFactorPresenter.onRequestOpenTabStore();
                break;*/
        }
    }



    @Override
    protected void onDestroy() {
        _listCommentPresenter.onDetach();
        super.onDestroy();
    }



}