package com.gogCompany.factorsaz.payments.cafeBazaar

import android.content.Context
import androidx.activity.result.ActivityResultRegistry
import ir.cafebazaar.poolakey.request.PurchaseRequest

class CafeBazaarSubscriptPaymentService(context: Context) : CafeBazaarPaymentService(context) {

    fun gotoSubscriptPayment(purchaseRequest : PurchaseRequest, activityResultRegistry: ActivityResultRegistry, startPayment : ICafeBazaarService.IStartPayment){
        _payment.subscribeProduct (
                registry = activityResultRegistry,
                request = purchaseRequest
        ) {
            purchaseFlowBegan {
                startPayment.purchaseFlowBegan();
            }
            failedToBeginFlow { throwable ->
                startPayment.failedToBeginFlow(throwable);
            }
            purchaseSucceed { purchaseEntity ->
                startPayment.purchaseSucceed(purchaseEntity);
            }
            purchaseCanceled {
                startPayment.purchaseCanceled();
            }
            purchaseFailed { throwable ->
                startPayment.purchaseFailed(throwable);
            }
        }
    }


    fun getSubscribedProducts(_onGetPurchasedProducts : ICafeBazaarService.IOnGetPurchasedProducts){
        _payment.getSubscribedProducts {
            querySucceed { purchasedProducts ->
                _onGetPurchasedProducts.querySucceed(purchasedProducts);
            }
            queryFailed { throwable ->
                _onGetPurchasedProducts.queryFailed(throwable);
            }
        };
    }


    fun checkTrialSubscription(onCheckTrialSubscription : ICafeBazaarService.IOnCheckTrialSubscription){
        _payment.checkTrialSubscription {
            checkTrialSubscriptionSucceed { trialSubscriptionInfo ->
                onCheckTrialSubscription.checkTrialSubscriptionSucceed(trialSubscriptionInfo);
            }

            checkTrialSubscriptionFailed { throwable ->
                onCheckTrialSubscription.checkTrialSubscriptionFailed(throwable);
            }
        }
    }
}