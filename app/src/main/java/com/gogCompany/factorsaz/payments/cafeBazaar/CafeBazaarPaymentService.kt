package com.gogCompany.factorsaz.payments.cafeBazaar

import android.app.Activity
import android.content.Context
import android.os.Build
import androidx.activity.result.ActivityResultRegistry
import androidx.annotation.RequiresApi
import com.gogCompany.factorsaz.payments.Models.BazaarOffModel
import ir.cafebazaar.poolakey.Connection
import ir.cafebazaar.poolakey.Payment
import ir.cafebazaar.poolakey.config.PaymentConfiguration
import ir.cafebazaar.poolakey.config.SecurityCheck
import ir.cafebazaar.poolakey.config.SecurityCheck.Enable
import ir.cafebazaar.poolakey.request.PurchaseRequest
import java.util.*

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



    @RequiresApi(Build.VERSION_CODES.O)
    fun getPurchaseRequestWithOff(productId: String, priceOff: Long, date: Date, accountId:String, nonce:String, jwtKey:String) : PurchaseRequest {

        val dynamicPriceToken = BazaarOffModel();
        dynamicPriceToken.setPrice(priceOff);
        dynamicPriceToken.setSku(productId);
        dynamicPriceToken.setExp(date);
        dynamicPriceToken.setAccountId(accountId);
        dynamicPriceToken.setNonce(nonce);
        return PurchaseRequest(
                productId = productId,
                payload = dynamicPriceToken.toJWT(_context , jwtKey) ,
                dynamicPriceToken = jwtKey
        )
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getPurchaseRequestWithOff(productId: String, priceOff: Long, date: Date, nonce:String, jwtKey:String) : PurchaseRequest {

        val dynamicPriceToken = BazaarOffModel();
        dynamicPriceToken.setPrice(priceOff);
        dynamicPriceToken.setSku(productId);
        dynamicPriceToken.setExp(date);
        dynamicPriceToken.setNonce(nonce);
        return PurchaseRequest(
                productId = productId,
                payload = dynamicPriceToken.toJWT(_context , jwtKey) ,
                dynamicPriceToken = jwtKey
        )
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getPurchaseRequest(productId: String) : PurchaseRequest {
        return PurchaseRequest(
                productId = productId
        )
    }


}
