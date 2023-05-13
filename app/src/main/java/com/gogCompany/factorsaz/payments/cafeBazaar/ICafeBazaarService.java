package com.gogCompany.factorsaz.payments.cafeBazaar;

import java.util.List;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;
import ir.cafebazaar.poolakey.entity.TrialSubscriptionInfo;

public interface ICafeBazaarService {

    interface IStartConnection{
        void connectionSucceed();
        void connectionFailed(Throwable throwable);
        void disconnected ();
    }


    interface IStartPayment {
        void purchaseFlowBegan();
        void failedToBeginFlow(Throwable throwable);
        void purchaseSucceed(PurchaseInfo purchaseInfo );
        void purchaseCanceled();
        void purchaseFailed(Throwable throwable);
    }


    interface IConsumeProduct{
        void consumeSucceed();
        void consumeFailed(Throwable throwable);
    }


    interface  IOnGetPurchasedProducts{
        void querySucceed(List<PurchaseInfo> purchasedProducts);
        void queryFailed(Throwable throwable);
    }


    interface IOnCheckTrialSubscription{
        void checkTrialSubscriptionSucceed (TrialSubscriptionInfo trialSubscriptionInfo );
        void checkTrialSubscriptionFailed (Throwable throwable);
    }

}
