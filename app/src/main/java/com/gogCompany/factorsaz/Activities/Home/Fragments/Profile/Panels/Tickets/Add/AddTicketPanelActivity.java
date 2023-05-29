package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Add;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info.InfoTicketPanelActivity;
import com.gogCompany.factorsaz.R;

public class AddTicketPanelActivity extends AppCompatActivity implements IAddTicketPanelContract.AddTicketPanelView , View.OnClickListener {

    IAddTicketPanelContract.AddTicketPanelPresenter _addTicketPanelPresenter;

    Toolbar _toolbar;
    LinearLayout _layoutSendTicket;
    TextView _textClientName;
    EditText _ticketTitle , _ticketText ;
    Spinner _spinnerSelectCategory;
    View _layoutBtnSubmitTicket , _checkNet;

    long _ticketFolderId =0;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_ticket_panel);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }


    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("ticketFolderId")){
                _ticketFolderId = extras.getLong("ticketFolderId" , 0);
            }
        }
    }


    private void castViews() {
        _toolbar = (Toolbar) findViewById(R.id.toolbar_addTicketActivity);
        _toolbar.setTitle(this.getString(R.string.textView_addTicketActivity_titlePage));
        setSupportActionBar(_toolbar);

        _checkNet = (View) findViewById(R.id.layout_addTicketActivity_checkNet);
        _layoutSendTicket = (LinearLayout) findViewById(R.id.linearLayout_addTicketActivity_layoutSendTicket);
        _ticketTitle = (EditText) findViewById(R.id.editText_addTicketActivity_ticketTitle);
        _textClientName = (TextView) findViewById(R.id.textView_addTicketActivity_textClientName);
        _spinnerSelectCategory = (Spinner) findViewById(R.id.spinner_addTicketActivity_spinnerSelectCategory);
        _ticketText = (EditText) findViewById(R.id.editText_addTicketActivity_ticketText);
        _layoutBtnSubmitTicket = (View) findViewById(R.id.layout_addTicketActivity_layoutBtnSubmitTicket);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _addTicketPanelPresenter = new AddTicketPanelPresenter(AddTicketPanelActivity.this , this , _ticketFolderId, _layoutBtnSubmitTicket , _checkNet);
        _addTicketPanelPresenter.onAttach(this);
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
                _addTicketPanelPresenter.goToHome();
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
    public void onClick(View v) {

    }

    @Override
    public void getDataFormTicket(String titleTicket, ArrayAdapter<String> arrayAdapter, int categorySelected) {
        _spinnerSelectCategory.setAdapter(arrayAdapter);
        _spinnerSelectCategory.setSelection(categorySelected);

        _ticketTitle.setText(titleTicket);
        if (!titleTicket.equals("")){
            _ticketTitle.setEnabled(false);
            _spinnerSelectCategory.setEnabled(false);
        }
    }


    @Override
    public void readyForSendFormTicket() {
        _addTicketPanelPresenter.sendFormTicket(
                _spinnerSelectCategory.getSelectedItem().toString() ,
                _ticketTitle.getText().toString() ,
                _ticketText.getText().toString()
        );
    }

    @Override
    public void goToBackActivity() {
        onBackPressed();
    }

    @Override
    public void onHideFormSendTicket() {
        _layoutSendTicket.setVisibility(View.GONE);
    }

    @Override
    public void getFullNameClient(String fullName) {
        _textClientName.setText(fullName);
    }

    @Override
    public void onShowFormSendTicket() {
        _layoutSendTicket.setVisibility(View.VISIBLE);
    }


    @Override
    protected void onDestroy() {
        _addTicketPanelPresenter.onDetach();
        super.onDestroy();
    }


}