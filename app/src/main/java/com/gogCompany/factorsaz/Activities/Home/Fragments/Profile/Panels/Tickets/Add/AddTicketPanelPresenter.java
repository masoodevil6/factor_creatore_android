package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Add;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.Models.Tickets.DataTicketModel;
import Retrofit.Models.Tickets.TicketCategoryModel;

public class AddTicketPanelPresenter extends AddTicketPanelModel implements IAddTicketPanelContract.AddTicketPanelPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    ButtonSubmitData _buttonSubmitTicket;
    LoadingDataLayout _loadingDataLayout;

    List<TicketCategoryModel> _categories = new ArrayList<>();

    Context _context;
    Activity _activity;
    long _ticketFolderId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public AddTicketPanelPresenter(Context context , Activity activity , long ticketFolderId, View layoutBtnSubmitTicket , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _ticketFolderId = ticketFolderId;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _loadingDataLayout =new LoadingDataLayout(context , checkNet);
        _buttonSubmitTicket = new ButtonSubmitData(
                layoutBtnSubmitTicket,
                context.getString(R.string.button_addCommentActivity_btnSendComment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForSendFormTicket();
                    }
                });
    }

    @Override
    public void onAttach(IAddTicketPanelContract.AddTicketPanelView view) {
        _view = view;

        _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataPage();
            }
        });
    }

    private void getDataPage() {
        if (_view != null){
            _view.onHideFormSendTicket();

            setOnGetFormTicket(_ticketFolderId, new OnGetFormTicket() {
                @Override
                public void onGetSuccess(DataTicketModel formTicket) {
                    _categories = formTicket.getCategories();
                    readyItemSpinnerCategories(formTicket.getCategories() , formTicket.getCategoryId() ,formTicket.getTicketTitle() );
                    _view.getFullNameClient(formTicket.getFullName());
                    _view.onShowFormSendTicket();
                    _loadingDataLayout.finishLoadingData();
                }
                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _loadingDataLayout.showErrorLayout();
                }
            });
        }
    }

    private void readyItemSpinnerCategories(List<TicketCategoryModel> categories , long categoryId , String titleTicket ) {
        if (_view != null){
            List<String> listTitleCategories = new ArrayList<>();
            for (TicketCategoryModel itemCategory: categories ) {
                listTitleCategories.add(itemCategory.getTitle());
            }

            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(_context , android.R.layout.simple_spinner_item , listTitleCategories);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            int itemCategorySelected = 0;
            if (listTitleCategories.size() > 0 && categoryId>0){
                for (int i=0; i< _categories.size() ; i++) {
                    if (categoryId == _categories.get(i).getId()){
                        itemCategorySelected = i;
                        break;
                    }
                }
            }

            _view.getDataFormTicket(titleTicket , arrayAdapter , itemCategorySelected);
        }
    }


    @Override
    public void sendFormTicket(String titleCategory, String titleTicket, String textTicket) {
        if (_view != null){
            _buttonSubmitTicket.showProgress();

            long categoryId = 0;
            for (TicketCategoryModel itemCategory: _categories ) {
                if (titleCategory.equals(itemCategory.getTitle())){
                    categoryId = itemCategory.getId();
                    break;
                }
            }

            setOnSendNewTicket(categoryId, _ticketFolderId, titleTicket, textTicket, new OnSendNewTicket() {
                @Override
                public void onSend(String msg, boolean statusSend) {
                    _popUpWindowMassage.showMassage(msg);
                    if (statusSend){
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                _view.goToBackActivity();
                            }
                        }, 2000);
                    }
                    _buttonSubmitTicket.showButton();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitTicket.showButton();
                }
            });
        }
    }



    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }




    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
