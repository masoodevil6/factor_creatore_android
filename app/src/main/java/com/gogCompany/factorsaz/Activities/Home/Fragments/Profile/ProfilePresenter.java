package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client.ClientFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginFragment;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments.CommentPanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages.MessagesPanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders.ListOrdersFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.OrderPanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person.PersonPanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.PurchasePanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe.SubscribePanelFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.TicketPanelFragment;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;


public class ProfilePresenter extends ProfileModel implements IProfileContract.ProfilePresenter {

    PublicCodeFragmentManager _publicCodeFragmentManager;
    /*boolean _changeStatusLogin = false;
    boolean _changeStatusProfile = false;*/

    RegisterLoginFragment _registerLoginFragment;
    ConfirmLoginFragment _confirmLoginFragment;
    ClientFragment _clientFragment;

    /// [ 0 => login  , 1 => profile]
    int _statusFragmentGroup = 0;

    Context _context;
    Activity _activity;
    String _textErrorMsg;
    String _orderResNum;
    public ProfilePresenter(Context context, Activity activity, FragmentManager fragmentManager , String textErrorMsg , String orderResNum) {
        super(context);
        _context = context;
        _activity = activity;
        _orderResNum = orderResNum;
        setTextError(textErrorMsg);

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_profileFragment_formFragment);
    }


    @Override
    public void onAttach(IProfileContract.ProfileView view) {
        _view = view;

        startAttachFragment();
    }


    public void startAttachFragment() {
        if (_view != null){
            if (checkLoginClient()){
                startFragmentProfile();
            }
            else {
                startFragmentLogin();
            }
        }
    }


    @Override
    public void checkAttachFragment(String  textErrorMsg) {
        if (_view != null){
            setTextError(textErrorMsg);
            if (checkLoginClient() && _statusFragmentGroup != 1){
                startFragmentProfile();
            }
            else if (!checkLoginClient() && _statusFragmentGroup != 0){
                startFragmentLogin();
            }
        }
    }

    @Override
    public void resetLoginFragment(String textErrorMsg){
        if (_view != null){
            setTextError(textErrorMsg);
            if (_registerLoginFragment != null){
                _registerLoginFragment.setTextErrorMsg(textErrorMsg);
            }
        }
    }




    /////==================================================
    //// Login Fragments
    /////==================================================
    private void setTextError(String textErrorMsg){
        if (_view != null){
            _textErrorMsg = textErrorMsg;
        }
    }

    private void startFragmentLogin(){
        if (_view != null){
            _publicCodeFragmentManager.deleteAllBackStackFragments();
            preparationRegisterFragment();
            _statusFragmentGroup = 0;
        }
    }

    private void preparationRegisterFragment() {
        if (_view != null){
            _registerLoginFragment = new RegisterLoginFragment(_textErrorMsg ,
                    new RegisterLoginFragment.OnSendRegisterDataClient() {
                        @Override
                        public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                            preparationConfirmFragment(dataRegister);
                        }
                    });
            //_publicCodeFragmentManager.commitFragment(_registerLoginFragment , Variables.BACK_STACK_REGISTER_FRAGMENT);
            _publicCodeFragmentManager.commitFragment(_registerLoginFragment );
        }
    }

    private void preparationConfirmFragment(RegisterEmailOrPhoneClientModel dataRegister) {
        if (_view != null){
            _confirmLoginFragment = new ConfirmLoginFragment(dataRegister , new ConfirmLoginFragment.OnFinishConfirmLoginClient() {
                @Override
                public void onConfirmFinish() {
                    _publicCodeFragmentManager.deleteAllBackStackFragments();
                    startFragmentProfile();
                    _view.loginSuccessClient();
                    _confirmLoginFragment = null;
                    //_publicCodeFragmentManager.deleteAllFragments();
                }
            });
            _publicCodeFragmentManager.commitFragment(_confirmLoginFragment , Variables.BACK_STACK_CONFIRM_FRAGMENT);
        }
    }

    @Override
    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if (_confirmLoginFragment != null){
                _confirmLoginFragment.getOnActivityResultSmsReceiver(requestCode, resultCode, data);
            }
        }
    }




    /////==================================================
    //// profile Fragments
    /////==================================================

    private void startFragmentProfile(){
        if (_view != null){
            _publicCodeFragmentManager.deleteAllBackStackFragments();
            preparationProfileFragment();
            _statusFragmentGroup = 1;
        }
    }

    private void preparationProfileFragment() {
        if (_view != null){
            _clientFragment = new ClientFragment(new ClientFragment.OnGetFunc() {
                @Override
                public void goToPanelFragment(String panelName) {
                    _view.gotoPanelSelectedInClientFragment();
                    gotoFragmentPanelSelected(panelName);
                }

                @Override
                public void goToImageFragment() {
                    _view.goToImageFragment();
                }
                @Override
                public void goToFactorsFragment() {
                    _view.goToFactorsFragment();
                }

                @Override
                public void goToUnitFragment() {_view.goToUnitFragment();}
                @Override
                public void goToStoresFragment() {
                    _view.goToStoresFragment();
                }

                @Override
                public void logoutFromPanel() {
                    _view.logoutFromPanel();
                }

                @Override
                public void goToListSubscribe() {
                    _view.goToListSubscribe();
                }

                @Override
                public void goToAboutUs() {
                    _view.goToAboutUs();
                }

                @Override
                public void goToRules() {
                    _view.goToRules();
                }

                @Override
                public void goToSite() {
                    _view.goToSite();
                }
            });

            //_publicCodeFragmentManager.commitFragment(_clientFragment , Variables.BACK_STACK_CLIENT_FRAGMENT);
            _publicCodeFragmentManager.commitFragment(_clientFragment);

            if (_orderResNum!=null && !_orderResNum.equals("")){
                preparationPurchasePanelFragment();
            }
        }
    }

    @Override
    public void resetClientPanelsToMainPanel(){
        if (_view != null){
            if (_statusFragmentGroup == 1){
                _publicCodeFragmentManager.deleteAllBackStackFragments();
            }
        }
    }




    /////==================================================
    //// panels Fragments
    /////==================================================


    @Override
    public void gotoFragmentPanelSelected(String panelName ){
        if (_view != null){
            switch (panelName){
                case Variables.profilePersonPanel:
                    preparationPersonPanelFragment();
                    break;
                case Variables.profileSubscribePanel:
                    preparationSubscribePanelFragment();
                    break;
                case Variables.profileTicketPanel:
                    preparationTicketPanelFragment();
                    break;
                case Variables.profileCommandPanel:
                    preparationCommentPanelFragment();
                    break;
                case Variables.profileMessagePanel:
                    preparationMessagePanelFragment();
                    break;
                case Variables.profileOrderPanel:
                    preparationPurchasePanelFragment();
                    break;
            }
        }
    }




    private void preparationPersonPanelFragment(){
        if (_view != null){
            PersonPanelFragment personPanelFragment = new PersonPanelFragment(new PersonPanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(personPanelFragment , Variables.BACK_STACK_PERSON_PANEL_FRAGMENT , true);
            _statusFragmentGroup = 1;
        }
    }

    private void preparationSubscribePanelFragment(){
        if (_view != null){
            SubscribePanelFragment subscribePanelFragment = new SubscribePanelFragment(new SubscribePanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(subscribePanelFragment , Variables.BACK_STACK_SUBSCRIBE_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
        }
    }

    private void preparationTicketPanelFragment(){
        if (_view != null){
            TicketPanelFragment ticketPanelFragment = new TicketPanelFragment(new TicketPanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(ticketPanelFragment , Variables.BACK_STACK_TICKET_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
        }
    }

    private void preparationCommentPanelFragment(){
        if (_view != null){
            CommentPanelFragment commentPanelFragment = new CommentPanelFragment(new CommentPanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(commentPanelFragment , Variables.BACK_STACK_COMMENT_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
        }
    }

    private void preparationMessagePanelFragment(){
        if (_view != null){
            MessagesPanelFragment messagesPanelFragment = new MessagesPanelFragment(new MessagesPanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(messagesPanelFragment , Variables.BACK_STACK_MESSAGE_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
        }
    }

    /*private void preparationOrderPanelFragment() {
        if (_view != null){
            OrderPanelFragment orderPanelFragment = new OrderPanelFragment(_orderResNum, new OrderPanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(orderPanelFragment , Variables.BACK_STACK_ORDER_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
            _orderResNum = null;
        }
    }*/


    private void preparationPurchasePanelFragment() {
        if (_view != null){
            PurchasePanelFragment purchasePanelFragment = new PurchasePanelFragment(_orderResNum, new PurchasePanelFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }
            });
            _publicCodeFragmentManager.commitFragment(purchasePanelFragment , Variables.BACK_STACK_PURCHASE_PANEL_FRAGMENT);
            _statusFragmentGroup = 1;
            _orderResNum = null;
        }
    }




    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
