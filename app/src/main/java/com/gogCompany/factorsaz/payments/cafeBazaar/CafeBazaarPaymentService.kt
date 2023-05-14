package com.gogCompany.factorsaz.payments.cafeBazaar

import android.content.Context
import ir.cafebazaar.poolakey.Connection
import ir.cafebazaar.poolakey.Payment
import ir.cafebazaar.poolakey.config.PaymentConfiguration
import ir.cafebazaar.poolakey.config.SecurityCheck
import ir.cafebazaar.poolakey.request.PurchaseRequest


open class CafeBazaarPaymentService(context: Context) {

    protected var _context: Context
    protected lateinit var _payment: Payment;
    protected lateinit var _paymentConnection : Connection;

    init {
        this._context = context
    }


    fun startService(rsaToken: String , startConnection : ICafeBazaarService.IStartConnection) {

        val localSecurityCheck = SecurityCheck.Enable(
                rsaPublicKey = rsaToken
        )
        val paymentConfiguration = PaymentConfiguration(
                localSecurityCheck = localSecurityCheck
        )
        _payment = Payment(
                context = _context,
                config = paymentConfiguration
        );


        _paymentConnection = _payment.connect {
            connectionSucceed {
                startConnection.connectionSucceed();
            }
            connectionFailed { throwable ->
                startConnection.connectionFailed(throwable);
            }
            disconnected {
                startConnection.disconnected();
            }
        }
    }


    fun onStopService() {
        _paymentConnection.disconnect();
    }





    fun getPurchaseRequest(productId: String , payload:String, dynamicPriceToken:String?) : PurchaseRequest {

        if (dynamicPriceToken != null && dynamicPriceToken != ""){
            return PurchaseRequest(
                productId = productId,
                payload = payload ,
                dynamicPriceToken = dynamicPriceToken
            )
        }
        else{
            return PurchaseRequest(
                productId = productId,
                payload = payload
            )
        }
    }



}
