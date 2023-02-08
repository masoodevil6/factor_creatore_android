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
import java.time.LocalDate;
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

    public static boolean checkExistFile(String fileName) {
        File file = Helpers.getFileInDownloadDirection(fileName);
        if(file.exists()){
            return true;
        }
        return false;
    }

    public static File getFileInDownloadDirection(String fileName){
        return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileName);
    }

}
