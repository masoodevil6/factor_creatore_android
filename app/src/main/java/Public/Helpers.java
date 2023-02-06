package Public;

import android.content.Context;

import com.gogCompany.factorsaz.R;

import java.text.NumberFormat;
import java.util.Locale;

public class Helpers {

    private static final int _minNumRandom = 10;
    private static final int _maxNumRandom = 10000;

    public static int GenerateRandomNum(){
        return  (int)Math.floor(Math.random() * (_maxNumRandom - _minNumRandom + 1) + _maxNumRandom);
    }


    /*public static String PersianDateToString(DateTime dt = default(DateTime))

    }*/




    public static String getPublicErrorResponse(Context context){
        return context.getString(R.string.Errors_getErrorInResponse);
    }




    public static String numberFormat(long amount){
        return NumberFormat.getNumberInstance(Locale.US).format(amount) + Variables.PassPrice;
    }

}
