package Public;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.util.Base64;
import androidx.core.content.FileProvider;

import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.R;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Helpers {

    private static final int _minNumRandom = 10;
    private static final int _maxNumRandom = 10000;

    public static int GenerateRandomNum(){
        return  (int)Math.floor(Math.random() * (_maxNumRandom - _minNumRandom + 1) + _maxNumRandom);
    }


    public static String GenerateRandomString(int stringLength){
        byte[] array = new byte[stringLength]; // length is bounded by 7
        new Random().nextBytes(array);
        return new String(array, StandardCharsets.UTF_8);
    }







    public static String getUnauthenticatedResponse(Context context){
        return context.getString(R.string.Errors_notUnauthenticated);
    }
    public static String getPublicErrorResponse(Context context){
        return context.getString(R.string.Errors_getErrorInResponse);
    }
    public static String getPublicErrorNotExistInternet(Context context){
        return context.getString(R.string.Errors_getErrorNotExistInternet);
    }


    public static String numberFormat(long amount){
        return NumberFormat.getNumberInstance(Locale.US).format(amount) + Variables.PassPrice;
    }



    public static String getPersianDateTimeNow(){
        Date myDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        return dateFormat.format(myDate);
    }

    /*public static String PersianDateToString(DateTime dt = default(DateTime))

    }*/



    public static boolean isInternetConnection(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }




    public static String getOtpCodeFromMessage(String msg , int numDigit){
        Pattern pattern = Pattern.compile("(|^)\\d{"+numDigit+"}");
        Matcher matcher = pattern.matcher(msg);
        if (matcher.find()){
            return matcher.group(0);
        }
        return null;
    }








    public static String getFileName(Context context, Uri uri) {
        String result = null;
        /*if (uri.getScheme().equals("content")) {
            Cursor cursor = context.getContentResolver().query(uri, null, null, null, null);
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                }
            }
            catch (Exception e){

            }
            finally {
                cursor.close();
            }
        }*/
        result = queryName(context , uri);


        if (result == null) {
            result = uri.getPath();
            int cut = result.lastIndexOf('/');
            if (cut != -1) {
                result = result.substring(cut + 1);
            }
        }
        return result;
    }

    private static String queryName( Context context ,Uri uri) {
        Cursor returnCursor = context.getContentResolver().query(uri, null, null, null, null);
        assert returnCursor != null;
        int nameIndex = returnCursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
        returnCursor.moveToFirst();
        String name = returnCursor.getString(nameIndex);
        returnCursor.close();
        return name;
    }




    public static String getFilePath(Context context, Uri uri){
        String result = null;
        String[] filePathColumn = {MediaStore.Images.Media.DATA};
        Cursor cursor = context.getContentResolver().query(uri, filePathColumn, null, null, null);
        try {
            if (cursor != null && cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndex(filePathColumn[0]);
                result = cursor.getString(columnIndex);
            }
        } finally {
            cursor.close();
        }
        return result;
    }


    public static void saveFile(
            Context context ,Uri  sourceUri ,
            String destinationDir  , String fileName , String LastFileName , String mimeFile ,
            OnCopySaveFile onCopySaveFile)
    {
        String fileSource = Helpers.getFilePath(context , sourceUri);
        if (fileName == null){
            fileName = String.valueOf(System.currentTimeMillis());
        }
        String fileLocation = destinationDir+"/"+ fileName + mimeFile;

        if (!LastFileName.equals("")){
            String lastFileLocation = destinationDir+"/"+ LastFileName + mimeFile;
            File lastFile = new File(lastFileLocation);
            if (lastFile.exists()){
                lastFile.delete();
            }
        }


        File destination = new File(fileLocation);

        try {
            destination.createNewFile();
            FileChannel src = new FileInputStream(fileSource).getChannel();
            FileChannel dst = new FileOutputStream(destination).getChannel();
            dst.transferFrom(src, 0, src.size());
            src.close();
            dst.close();
            onCopySaveFile.onSaveSuccess(fileName);
        } catch (IOException e) {
            e.printStackTrace();
            onCopySaveFile.onError();
        }
    }

    public interface OnCopySaveFile {
        void onSaveSuccess(String fileName);
        void onError();
    }


    public static String convertImageToString(Context context , Uri uri){
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
            if (bitmap != null){
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG , 100 , outputStream);
                byte[] imageByte = outputStream.toByteArray();
                return Base64.encodeToString(imageByte , Base64.DEFAULT);
            }
        }
        catch (Exception exception){
            return null;
        }
        return null;
    }







    public static File getFileInAppFactorsDirectory(String fileName){
        String factorDirectoryPath = Helpers.getFactorsAppDirectory();
        return new File(factorDirectoryPath , fileName);
    }

    public static boolean checkExistFileFactorInDirectory(String fileName){
        File fileFactor = Helpers.getFileInAppFactorsDirectory(fileName);
        if(fileFactor.exists()){
            return true;
        }
        return false;
    }


    public static Uri getPathFileLogoInAppImagesDirectory(Context context , String logoName){
        String directoryPath = Helpers.getImagesAppDirectory();
        String location = directoryPath + "/" +logoName + ".png";

        if (!logoName.equals("")){
            File fileLogo = new File(location);
            if (fileLogo.exists()){
                return FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider",fileLogo);
            }
        }
        return  null;
    }


    public static Uri getPathFileMohrInAppImagesDirectory(Context context ,String mohrName){
        String directoryPath = Helpers.getImagesAppDirectory();
        String location = directoryPath + "/" +mohrName + ".png";

        if (!mohrName.equals("")){
            File fileLogo = new File(location);
            if (fileLogo.exists()){
                return FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider",fileLogo);
            }
        }
        return  null;
    }


    public static String getDirectoryDownloadStorage(){
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
    }
    public static String getDirectoryPictureStorage(){
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getPath();
    }


    public static String getFactorsAppDirectory(){
        return Helpers.getDirectoryDownloadStorage();
    }
    public static String getImagesAppDirectory(){
        String parentPath = Helpers.getDirectoryPictureStorage();
        String childPath = Variables.APP_NAME;
        String ImagesDirectoryPath = parentPath + "/" + childPath;
        Helpers.createDirectory(ImagesDirectoryPath);
        return ImagesDirectoryPath;
    }

    public static boolean createDirectory(String mainPath){
        File FPath = new File(mainPath);
        if (!FPath.exists()){
            return FPath.mkdir();
        }
        return true;
    }



    public static void setOnTimeoutAction(long delayMillis ,OnTimeoutAction onTimeoutAction ){
        Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                onTimeoutAction.run();
            }
        };
        handler.postDelayed(runnable, delayMillis);
    }


    public static void setOnTimeoutAction(OnTimeoutAction onTimeoutAction ){
        Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                onTimeoutAction.run();
            }
        };
        handler.postDelayed(runnable, 1000);
    }


    public interface OnTimeoutAction {
        void run();
    }

}
