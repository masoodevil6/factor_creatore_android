package Public;

import android.Manifest;

public class Variables {

    ////-------------------------------------------------------
    public static final String APP_NAME = "Factor Saz";

    ////-------------------------------------------------------
    public static final String Web = "https://factorcreator.ir/";
    public static final String WebSubscribesApps = Web + "subscribe/list/";
    public static final String WebDownloadFactor = Web + "api/user/factors/download/";
    public static final String WebSubscribeInfoApps = Web + "subscribe/info/";

    public static final String WebApi = Web+"api/";
    public static final String WebDownloadApps = Web + "/download-apps";

    ////-------------------------------------------------------
    public static final String tabOneOfflineFragment = "offline";
    public static final String tabTwoOnlineFragment = "online";
    public static final String tabThreeImageFragment = "image";
    public static final String tabFourBasketFragment = "basket";
    public static final String tabFiveProfileFragment = "profile";

    ////-------------------------------------------------------
    public static final String tabOneInfoFactor = "Store";
    public static final String tabTwoInfoFactor = "Customer";
    public static final String tabThreeInfoFactor = "Description";
    public static final String tabFourInfoFactor = "Products";

    ////-------------------------------------------------------
    public static final String profilePersonPanel = "person";
    public static final String profileSubscribePanel = "subscribe";
    public static final String profileTicketPanel = "ticket";
    public static final String profileCommandPanel = "command";
    public static final String profileMessagePanel = "message";
    public static final String profileOrderPanel = "order";


    ////-------------------------------------------------------
    public static final int REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE =3000;
    public static final int REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE =3001;

    ////-------------------------------------------------------
    public static final int REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT =2000;
    public static final int REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_LOGO =2001;
    public static final int REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_MOHR =2002;
    public static final String[] PERMISSION_STORAGE  = new String[]{
            Manifest.permission.WRITE_EXTERNAL_STORAGE ,
            Manifest.permission.READ_EXTERNAL_STORAGE ,

    };


    public static final String PassPrice  = " تومان ";

    ////-------------------------------------------------------
   // public static final String BACK_STACK_CLIENT_FRAGMENT="BACK_STACK_CLIENT_FRAGMENT";
    public static final String BACK_STACK_PERSON_PANEL_FRAGMENT="BACK_STACK_PERSON_PANEL_FRAGMENT";
    public static final String BACK_STACK_SUBSCRIBE_PANEL_FRAGMENT="BACK_STACK_SUBSCRIBE_PANEL_FRAGMENT";
    public static final String BACK_STACK_TICKET_PANEL_FRAGMENT="BACK_STACK_TICKET_PANEL_FRAGMENT";
    public static final String BACK_STACK_COMMENT_PANEL_FRAGMENT="BACK_STACK_COMMENT_PANEL_FRAGMENT";
    public static final String BACK_STACK_MESSAGE_PANEL_FRAGMENT="BACK_STACK_MESSAGE_PANEL_FRAGMENT";
    public static final String BACK_STACK_ORDER_PANEL_FRAGMENT="BACK_STACK_ORDER_PANEL_FRAGMENT";
    public static final String BACK_STACK_PURCHASE_PANEL_FRAGMENT="BACK_STACK_PURCHASE_PANEL_FRAGMENT";
    //public static final String BACK_STACK_REGISTER_FRAGMENT="BACK_STACK_REGISTER_FRAGMENT";
    public static final String BACK_STACK_CONFIRM_FRAGMENT="BACK_STACK_CONFIRM_FRAGMENT";
    public static final String BACK_STACK_CHOOSE_FORM_FACTOR="BACK_STACK_CHOOSE_FORM_FACTOR";
    public static final String BACK_STACK_CHOOSE_PAGE_FORM_FACTOR="BACK_STACK_CHOOSE_PAGE_FORM_FACTOR";
    public static final String BACK_STACK_INFO_ORDER_SELECTED="BACK_STACK_INFO_ORDER_SELECTED";
    public static final String BACK_STACK_INFO_PURCHASE_SELECTED="BACK_STACK_INFO_PURCHASE_SELECTED";

    ////-------------------------------------------------------
    public static final int REQUEST_CODE_ADD_UNIT_ACTIVITY=1001;
    public static final int REQUEST_CODE_ADD_STORE_ACTIVITY=1002;
    public static final int REQUEST_CODE_ADD_FACTOR_ACTIVITY=1003;
    public static final int REQUEST_CODE_ADD_PRODUCT_ACTIVITY=1004;
    public static final int REQUEST_CODE_EXPORT_FACTOR_ACTIVITY=1005;
    public static final int REQUEST_CODE_FOR_PAYMENT=1006;

    ////-------------------------------------------------------
    public static final int ResultSmsBroadcastReceiver=2001;



    ////-------------------------------------------------------
    public static final String LOG  = "log";
    public static final String ViewHolder  = "view_holder";
}
