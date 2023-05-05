package com.gogCompany.factorsaz.BroadcastReceivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Switch;

import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;

public class SmsReceiver extends BroadcastReceiver {

   public  SmsBroadcastListener _smsBroadcastListener;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction())){
            Bundle bundle = intent.getExtras();
            Status status = (Status) bundle.get(SmsRetriever.EXTRA_STATUS);

            switch (status.getStatusCode()){
                case CommonStatusCodes.SUCCESS:
                    Intent intentSms = bundle.getParcelable(SmsRetriever.EXTRA_CONSENT_INTENT);
                    _smsBroadcastListener.onSuccess(intentSms);
                    break;
                case CommonStatusCodes.TIMEOUT:
                    _smsBroadcastListener.error();
                    break;
            }

        }
    }


    public interface SmsBroadcastListener{
        void onSuccess(Intent intent);
        void error();
    }
}
