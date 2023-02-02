package Public;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;

import com.gogCompany.factorsaz.Activities.Home.HomeActivity;

import java.util.ArrayList;
import java.util.List;

public class IntentBetweenActivity {

    private static IntentBetweenActivity intentBetweenActivity;
    Context context;
    private IntentBetweenActivity(Context context){
        this.context = context;
    }

    public static IntentBetweenActivity getInstance(Context context){
        if (intentBetweenActivity == null){
            intentBetweenActivity = new IntentBetweenActivity(context);
        }
        return intentBetweenActivity;
    }


    public void goHomeActivity(){
        Intent intent = new Intent(context , HomeActivity.class);
        goToActivity(intent);
        ((Activity) context).finish();
    }



    public void goToUrl(String url){
        Uri uri = Uri.parse(url); // missing 'http://' will cause crashed
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        goToActivity(intent);
    }

    public void resetActivity(Activity activity){
        Intent intent=new Intent();
        intent.setClass(context, activity.getClass());
        activity.finish();
        goToActivity(intent);
    }


    private void goToActivity(Intent intent){
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }


}
