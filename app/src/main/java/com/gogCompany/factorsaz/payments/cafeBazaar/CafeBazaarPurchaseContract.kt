package com.gogCompany.factorsaz.payments.cafeBazaar

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts

class CafeBazaarPurchaseContract : ActivityResultContract<String, Int>() {
    override fun createIntent(context: Context, input: String): Intent {
        TODO("Not yet implemented")
    }

    override fun parseResult(resultCode: Int, intent: Intent?): Int {
        TODO("Not yet implemented")
    }
}