package com.gogCompany.factorsaz.payments.cafeBazaar

import android.content.Context
import androidx.activity.result.ActivityResultRegistry
import ir.cafebazaar.poolakey.request.PurchaseRequest

class CafeBazaarProductPaymentService(context: Context) : CafeBazaarPaymentService(context) {

    fun gotoProductPayment(purchaseRequest : PurchaseRequest, activityResultRegistry: ActivityResultRegistry, startPayment : ICafeBazaarService.IStartPayment){
        _payment.purchaseProduct(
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

    fun consumeProduct(purchaseToken:String ,  _consumeProduct: ICafeBazaarService.IConsumeProduct) {
        _payment.consumeProduct(purchaseToken) {
            consumeSucceed {
                _consumeProduct.consumeSucceed();
            }
            consumeFailed { throwable ->
                _consumeProduct.consumeFailed(throwable);
            }
        };
    }


    fun getPurchasedProducts(_onGetPurchasedProducts : ICafeBazaarService.IOnGetPurchasedProducts){
        _payment.getPurchasedProducts {
            querySucceed { purchasedProducts ->
                _onGetPurchasedProducts.querySucceed(purchasedProducts);
            }
            queryFailed { throwable ->
                _onGetPurchasedProducts.queryFailed(throwable);
            }
        };
    }

}