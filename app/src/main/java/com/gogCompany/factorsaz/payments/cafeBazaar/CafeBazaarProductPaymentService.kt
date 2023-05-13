package com.gogCompany.factorsaz.payments.cafeBazaar

import android.content.Context
import android.os.Build
import androidx.activity.result.ActivityResultRegistry
import androidx.annotation.RequiresApi
import com.gogCompany.factorsaz.payments.Models.BazaarOffModel
import ir.cafebazaar.poolakey.request.PurchaseRequest
import java.util.*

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