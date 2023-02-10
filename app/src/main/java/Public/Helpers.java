package Public;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;

import androidx.annotation.RequiresApi;

import com.github.mfathi91.time.PersianDate;
import com.gogCompany.factorsaz.R;

import java.io.File;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Helpers {

    private static final int _minNumRandom = 10;
    private static final int _maxNumRandom = 10000;

    public static int GenerateRandomNum(){
        return  (int)Math.floor(Math.random() * (_maxNumRandom - _minNumRandom + 1) + _maxNumRandom);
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


    @RequiresApi(api = Build.VERSION_CODES.O)
    public static String getPersianDateTimeNow(){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        return dtf.format(PersianDate.now());
    }

    /*public static String PersianDateToString(DateTime dt = default(DateTime))

    }*/



    public static boolean isInternetConnection(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }






    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static File getFileInAppFactorsDirectory(String fileName){
        String factorDirectoryPath = Helpers.getFactorsAppDirectory();
        return new File(factorDirectoryPath , fileName);
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static boolean checkExistFileFactorInDirectory(String fileName){
        File fileFactor = Helpers.getFileInAppFactorsDirectory(fileName);
        if(fileFactor.exists()){
            return true;
        }
        return false;
    }


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static File getFileLogoInAppImagesDirectory(){
        Helpers.getImagesAppDirectory();
        String ImagesDirectoryPath = Helpers.getImagesAppDirectory();
        return new File(ImagesDirectoryPath , "logo.png");
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static File getFileMohrInAppImagesDirectory(){
        Helpers.getImagesAppDirectory();
        String ImagesDirectoryPath = Helpers.getImagesAppDirectory();
        return new File(ImagesDirectoryPath , "mohr.png");
    }




    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static String getDirectoryDownloadStorage(){
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
    }
    public static String getDirectoryPictureStorage(){
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getPath();
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static String getFactorsAppDirectory(){
        return Helpers.getDirectoryDownloadStorage();
    }
    public static String getImagesAppDirectory(){
        String parentPath = Helpers.getDirectoryPictureStorage();
        String childPath = Variables.APP_NAME;
        String ImagesDirectoryPath = parentPath + "/" + childPath;
        Helpers.createDirectory(parentPath , childPath);
        return ImagesDirectoryPath;
    }

    public static boolean createDirectory(String mainPath , String dirName){
        File FPath = new File(mainPath , dirName);
        if (!FPath.exists()) {
            return FPath.mkdir();
        }
        return false;
    }

}
