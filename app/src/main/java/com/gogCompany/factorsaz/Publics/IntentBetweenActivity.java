package com.gogCompany.factorsaz.Publics;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.gogCompany.factorsaz.Activities.AboutUs.AboutUsActivity;
import com.gogCompany.factorsaz.Activities.Comments.Add.AddCommentActivity;
import com.gogCompany.factorsaz.Activities.Comments.List.ListCommentActivity;
import com.gogCompany.factorsaz.Activities.Export.ExportActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments.CommentPanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages.MessagePanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person.PersonPanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.PurchasePanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe.SubscribePanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Add.AddTicketPanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info.InfoTicketPanelActivity;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.TicketPanelActivity;
import com.gogCompany.factorsaz.Activities.Home.HomeActivity;
import com.gogCompany.factorsaz.Activities.InfoFactor.InfoFactorActivity;
import com.gogCompany.factorsaz.Activities.Payment.PaymentActivity;
import com.gogCompany.factorsaz.Activities.PaymentPurchase.PaymentPurchaseActivity;
import com.gogCompany.factorsaz.Activities.Product.ProductActivity;
import com.gogCompany.factorsaz.Activities.Rules.RulesActivity;
import com.gogCompany.factorsaz.Activities.Store.Info.InfoStoreActivity;
import com.gogCompany.factorsaz.Activities.Store.List.ListStoreActivity;
import com.gogCompany.factorsaz.Activities.Subscribe.InfoAndForms.InfoSubscribeActivity;
import com.gogCompany.factorsaz.Activities.Subscribe.List.ListSubscribeActivity;
import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitActivity;
import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitActivity;
import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.Services.DownloadService;

import java.io.File;

import Public.Helpers;
import Public.Variables;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.DownloadModel;
import Room.Models.FactorProductModel;

public class IntentBetweenActivity {

    private static IntentBetweenActivity intentBetweenActivity;
    Context context;
    public IntentBetweenActivity(Context context){
        this.context = context;
    }

    public static IntentBetweenActivity getInstance(Context context){
        if (intentBetweenActivity == null){
            intentBetweenActivity = new IntentBetweenActivity(context);
        }
        return intentBetweenActivity;
    }




    public void goToHomeActivityWithFinishActivity(Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        goToActivity(intent);
        activity.finish();
    }



    public void goToCommentPanelActivity(){
        Intent intent = new Intent(context , CommentPanelActivity.class);
        goToActivity(intent);
    }

    public void goToMessagePanelActivity(){
        Intent intent = new Intent(context , MessagePanelActivity.class);
        goToActivity(intent);
    }

    public void goToPersonPanelActivity(){
        Intent intent = new Intent(context , PersonPanelActivity.class);
        goToActivity(intent);
    }


    public void goToPurchasePanelActivity(String purchaseResNum){
        Intent intent = new Intent(context , PurchasePanelActivity.class);
        intent.putExtra("purchaseResNum" , purchaseResNum);
        goToActivity(intent);
    }
    public void goToPurchasePanelActivity(){
        Intent intent = new Intent(context , PurchasePanelActivity.class);
        goToActivity(intent);
    }

    public void goToSubscribePanelActivity(){
        Intent intent = new Intent(context , SubscribePanelActivity.class);
        goToActivity(intent);
    }

    public void goToTicketPanelActivity(){
        Intent intent = new Intent(context , TicketPanelActivity.class);
        goToActivity(intent);
    }






    //* =========================
    //* Activity = Home
    //* Fragment = tab profile [register fragment]
    //* extra = error [string]
    //* =========================
    public void goToHomeActivityInLoginFragment(String msgError , Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        intent.putExtra("tab" , Variables.tabFiveProfileFragment);
        intent.putExtra("errorMsg" , msgError);
        goToActivity(intent);
        activity.finish();
    }


    /*public void goToHomeActivityInBasketFragment(Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        intent.putExtra("tab" , Variables.tabFourBasketFragment);
        goToActivity(intent);
        activity.finish();
    }*/





    public void goToAboutUsActivity(){
        Intent intent = new Intent(context , AboutUsActivity.class);
        goToActivity(intent);
    }


    /*public void goToLoginActivityForResult(String errorMsg , Activity activity){
        //Intent intent = new Intent(context , LoginActivity.class);
        //intent.putExtra("errorMsg" , errorMsg);
        //goToActivityForResult(intent , activity , Variables.REQUEST_CODE_LOGIN_ACTIVITY);
    }
    public void goToLoginActivityForResult(Activity activity){
        //Intent intent = new Intent(context , LoginActivity.class);
        //goToActivityForResult(intent , activity , Variables.REQUEST_CODE_LOGIN_ACTIVITY);
    }
    public void goBackHomeFromLoginActivityForResult(Activity activity){
        //Intent intent = new Intent(context , HomeActivity.class);
        //activity.setResult(Activity.RESULT_OK , intent);
        //activity.finish();
    }*/




    public void goToAddFactorActivityForResult(long factorId, long formId, Activity activity){
        Intent intent = new Intent(context , InfoFactorActivity.class);
        intent.putExtra("formId" , formId);
        intent.putExtra("factorId" , factorId);
        goToActivityForResult(intent ,activity , Variables.REQUEST_CODE_ADD_FACTOR_ACTIVITY);
    }
    public void goBackHomeFromInfoFactorActivityForResult(long factorId , Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        intent.putExtra("factorId" , factorId);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }



    public void goToListUnitsActivity(){
        Intent intent = new Intent(context , ListUnitActivity.class);
        goToActivity(intent);
    }
    public void goToInfoUnitActivityForResult(long unitId , Activity activity){
        Intent intent = new Intent(context , InfoUnitActivity.class);
        intent.putExtra("unitId" , unitId);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_UNIT_ACTIVITY);
    }
    public void goBackListUnitsFromInfoActivityForResultWithError(Activity activity){
        Intent intent = new Intent(context , ListUnitActivity.class);
        activity.setResult(Activity.RESULT_CANCELED , intent);
        activity.finish();
    }
    public void goBackListUnitsFromInfoActivityForResultWithSuccess(Activity activity , long unitId){
        Intent intent = new Intent(context , ListUnitActivity.class);
        intent.putExtra("unitId" , unitId);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }




    public void goToListStoresActivity(){
        Intent intent = new Intent(context , ListStoreActivity.class);
        goToActivity(intent);
    }
    public void goToInfoStoreActivityForResult(long storeId , Activity activity){
        Intent intent = new Intent(context , InfoStoreActivity.class);
        intent.putExtra("storeId" , storeId);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_STORE_ACTIVITY);
    }
    public void goBackListStoreFromInfoActivityForResultWithError(Activity activity){
        Intent intent = new Intent(context , ListStoreActivity.class);
        activity.setResult(Activity.RESULT_CANCELED , intent);
        activity.finish();
    }
    public void goBackListStoreFromInfoActivityForResultWithSuccess(Activity activity , long storeId){
        Intent intent = new Intent(context , ListStoreActivity.class);
        intent.putExtra("storeId" , storeId);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }





    public void goToProductActivityForResult(FactorProductModel productModel , long productKey , Activity activity ){
        Intent intent = new Intent(context , ProductActivity.class);
        intent.putExtra("productModel" ,  productModel);
        intent.putExtra("productKey" , productKey);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_PRODUCT_ACTIVITY);
    }
    public void goBackInfoFactorFromProductActivityForResultSuccess(FactorProductModel productModel , long productKey ,Activity activity){
        Intent intent = new Intent(context , ListUnitActivity.class);
        intent.putExtra("productModel" ,  productModel);
        intent.putExtra("productKey" , productKey);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }





    public void goToExportActivityForResult(long factorId , Activity activity){
        Intent intent = new Intent(context , ExportActivity.class);
        intent.putExtra("factorId" ,  factorId);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_EXPORT_FACTOR_ACTIVITY);
    }
    public void goBackFromExportActivityForResult(Activity activity , boolean withError){
        Intent intent = new Intent();
        if (withError){
            activity.setResult(Activity.RESULT_CANCELED , intent);
        }
        else {
            activity.setResult(Activity.RESULT_OK , intent);
        }
        activity.finish();
    }







    public void goToListSubscribesActivity(){
        Intent intent = new Intent(context , ListSubscribeActivity.class);
        goToActivity(intent);
    }
    public void goToInfoSubscribeActivity(String subscribeSlug){
        Intent intent = new Intent(context , InfoSubscribeActivity.class);
        intent.putExtra("subscribeSlug" ,  subscribeSlug);
        goToActivity(intent);
    }
    public void goToListFormsActivity(){
        Intent intent = new Intent(context , InfoSubscribeActivity.class);
        goToActivity(intent);
    }





    public void goToPaymentPurchaseActivity(String subscribeSlug){
        Intent intent = new Intent(context , PaymentPurchaseActivity.class);
        intent.putExtra("subscribeSlug" ,  subscribeSlug);
        goToActivity(intent);
    }
    public void goToInfoPurchaseActivityFromPaymentActivity(String purchaseResNum , Activity activity){
        Intent intent = new Intent(context , PurchasePanelActivity.class);
        intent.putExtra("purchaseResNum" , purchaseResNum);
        intent.putExtra("existBackStack" , false);
        goToActivity(intent);
        activity.finish();
    }



    public void goToListCommentActivity(){
        Intent intent = new Intent(context , ListCommentActivity.class);
        goToActivity(intent);
    }

    public void goToAddCommentActivity(){
        Intent intent = new Intent(context , AddCommentActivity.class);
        goToActivity(intent);
    }






    public void goToInfoTicketActivity(long ticketFolderId){
        Intent intent = new Intent(context , InfoTicketPanelActivity.class);
        intent.putExtra("ticketFolderId" ,  ticketFolderId);
        goToActivity(intent);
    }


    public void goToAddTicketActivity(){
        Intent intent = new Intent(context , AddTicketPanelActivity.class);
        goToActivity(intent);
    }
    public void goToAddTicketActivity(long ticketFolderId){
        Intent intent = new Intent(context , AddTicketPanelActivity.class);
        intent.putExtra("ticketFolderId" ,  ticketFolderId);
        goToActivity(intent);
    }



    public void goToRuleActivity(){
        Intent intent = new Intent(context , RulesActivity.class);
        goToActivity(intent);
    }



    public void goToPaymentActivity(Activity activity){
        Intent intent = new Intent(context , PaymentActivity.class);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_FOR_PAYMENT);
    }


    public void goToUrlSubmitPayment(Activity activity , String url){
        Intent intent = new Intent();
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();

        String uri = Uri.parse(url).buildUpon().build().toString();
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
        startActivity(browserIntent);
    }




    public void goToGalleryForSelectImageFactorForResult(boolean selectLogoImage , Activity activity){
        Intent intent = new Intent(Intent.ACTION_PICK , android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        goToActivityForResult(
                intent ,
                activity ,
                (selectLogoImage) ? Variables.REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE : Variables.REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE
        );
    }



    public void startServiceDownloadFactor(String resNum){
        Intent intent = new Intent(context , DownloadService.class);
        DownloadModel downloadModel = new DownloadModel();
        downloadModel.setResNum(resNum);
        intent.putExtra("downloadModel" , downloadModel);
        context.startService(intent);
    }



    public void openFilePdfFactor(String resNum){
        String fileName = resNum+".pdf";
        if (Helpers.checkExistFileFactorInDirectory(fileName)){
            File file = Helpers.getFileInAppFactorsDirectory(fileName);
            Uri uriPdfPath = FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider",file);
            Intent pdfOpenIntent = new Intent(Intent.ACTION_VIEW);
            pdfOpenIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            pdfOpenIntent.setClipData(ClipData.newRawUri("", uriPdfPath));
            pdfOpenIntent.setDataAndType(uriPdfPath, "application/pdf");
            pdfOpenIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION |  Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
            try {
                context.startActivity(pdfOpenIntent);
            } catch (ActivityNotFoundException activityNotFoundException) {
                Toast.makeText(context,"فایل یافت نشد",Toast.LENGTH_LONG).show();
            }
        }
    }

    public void openFilePdfFactor(Uri uri){
        Intent pdfOpenIntent = new Intent(Intent.ACTION_VIEW);
        pdfOpenIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        pdfOpenIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        pdfOpenIntent.setClipData(ClipData.newRawUri("", uri));
        pdfOpenIntent.setDataAndType(uri, "application/pdf");
        pdfOpenIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION |  Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        try {
            context.startActivity(pdfOpenIntent);
        } catch (ActivityNotFoundException activityNotFoundException) {
            Toast.makeText(context,"فایل یافت نشد",Toast.LENGTH_LONG).show();
        }
    }

    public void openFolderStorageDownload(){
        Intent intent=new Intent(DownloadManager.ACTION_VIEW_DOWNLOADS);
        context.startActivity(intent);
        /*File file = new File(Helpers.getDirectoryDownloadStorage() );
        Uri uriPdfPath = FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider",file);

        Intent pdfOpenIntent = new Intent(Intent.ACTION_GET_CONTENT);
        pdfOpenIntent.setDataAndType(uriPdfPath , "application/pdf");
        //context.startActivity(pdfOpenIntent);
        //pdfOpenIntent.putExtra(Intent.EXTRA_INITIAL_INTENTS , uriPdfPath);

        goToActivityForResult(pdfOpenIntent , activity , Variables.REQUEST_CODE_CHOOSE_FACTOR_FILE);*/
    }


    public void shareFilePdfFactor(String resNum){
        String fileName = resNum+".pdf";
        if (Helpers.checkExistFileFactorInDirectory(fileName)){
            File file = Helpers.getFileInAppFactorsDirectory(fileName);
            Uri uriPdfPath = FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider",file);
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("application/pdf");
            intent.putExtra(Intent.EXTRA_STREAM, uriPdfPath);
            context.startActivity(intent);
        }
    }




    public void goToUrl(String url){
        Uri uri = Uri.parse(url); // missing 'http://' will cause crashed
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setFlags(Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY);
        intent.setData(uri);
        startActivity(intent);
    }

    public void resetActivity(Activity activity){
        Intent intent=new Intent();
        intent.setClass(context, activity.getClass());
        activity.finish();
        goToActivity(intent);
    }


    public void startActivityForResultSmsReceiver(Intent intent , Activity activity){
        goToActivityForResult(intent , activity ,  Variables.ResultSmsBroadcastReceiver);
    }


    ///// ====================================================================

    public void finishActivity(){
        ((Activity) context).finish();
    }

    private void goToActivity(Intent intent){
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    private void goToActivityForResult(Intent intent , Activity activity , int requestCode){
        activity.startActivityForResult(intent , requestCode);
    }


    private void startActivity(Intent intent){
        context.startActivity(intent);
    }

}
