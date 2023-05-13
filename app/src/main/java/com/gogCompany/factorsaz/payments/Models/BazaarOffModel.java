package com.gogCompany.factorsaz.payments.Models;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

import javax.crypto.spec.SecretKeySpec;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class BazaarOffModel {

    private long price;
    private String sku;
    private Date exp;
    private String accountId = null;
    private String nonce = null;

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Date getExp() {
        return exp;
    }

    public void setExp(Date exp) {
        this.exp = exp;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getNonce() {
        return nonce;
    }

    public void setNonce(String nonce) {
        this.nonce = nonce;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public String toJWT(Context context , String secret){

        Key hmacKey = new SecretKeySpec(Base64.getDecoder().decode(secret),
                SignatureAlgorithm.HS256.getJcaName());

        return Jwts.builder()
                .claim("price" , getPrice())
                .claim("package_name" , context.getPackageName())
                .claim("sku" , getSku())
                .setExpiration( getExp())
                .claim("account_id" , getAccountId())
                .claim("nonce" , getNonce())
                .signWith(hmacKey)
                .compact();

    }
}
