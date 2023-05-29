package com.gogCompany.factorsaz.Activities.Comments.Add;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Comments.List.ListCommentActivity;
import com.gogCompany.factorsaz.R;

public class AddCommentActivity extends AppCompatActivity implements IAddCommentContract.AddCommentView {

    IAddCommentContract.AddCommentPresenter _addCommentPresenter;

    Toolbar _toolbar;
    TextView _textClientName;
    EditText _commentBody;
    LinearLayout _layoutSendComment;
    View _checkNet ,_layoutBtnSubmitComment;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_comment);


        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_addCommentActivity);
        _toolbar.setTitle(this.getString(R.string.textView_addCommentActivity_titlePage));
        setSupportActionBar(_toolbar);

        _layoutSendComment = (LinearLayout) findViewById(R.id.linearLayout_addCommentActivity_layoutSendComment);
        _checkNet = (View) findViewById(R.id.layout_addCommentActivity_checkNet);

        _textClientName = (TextView) findViewById(R.id.textView_addCommentActivity_textClientName);
        _commentBody = (EditText) findViewById(R.id.editText_addCommentActivity_commentBody);
        _layoutBtnSubmitComment = (View) findViewById(R.id.layout_addCommentActivity_layoutBtnSubmitComment);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _addCommentPresenter = new AddCommentPresenter(AddCommentActivity.this , this ,_checkNet , _layoutBtnSubmitComment);
        _addCommentPresenter.onAttach(this);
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
                _addCommentPresenter.goToHome();
                return  true;
            case R.id.menu_public_btnBack:
                onBackPressed();
                return  true;
        }
        return  false;
    }


    private void actionPage() {

    }

    @Override
    public void onHideFormSendComment() {
        _layoutSendComment.setVisibility(View.GONE);
    }

    @Override
    public void getFullNameClient(String fullName) {
        _textClientName.setText(fullName);
    }

    @Override
    public void onShowFormSendComment() {
        _layoutSendComment.setVisibility(View.VISIBLE);
    }

    @Override
    public void readyGetBodyCommentClient() {
        _addCommentPresenter.sendBodyCommentClient(_commentBody.getText().toString());
    }

    @Override
    public void goToBackActivity() {
        onBackPressed();
    }


    @Override
    protected void onDestroy() {
        _addCommentPresenter.onDetach();
        super.onDestroy();
    }


}