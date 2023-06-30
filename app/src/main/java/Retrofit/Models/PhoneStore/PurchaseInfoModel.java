package Retrofit.Models.PhoneStore;

import android.os.Parcel;
import android.os.Parcelable;

import ir.cafebazaar.poolakey.entity.PurchaseState;

public class PurchaseInfoModel implements Parcelable {

    private String orderId;
    private String purchaseToken;
    private String payload;
    private String packageName;
    private PurchaseState purchaseState;
    private Long purchaseTime;
    private String productId;
    private String originalJson;
    private String dataSignature;


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPurchaseToken() {
        return purchaseToken;
    }

    public void setPurchaseToken(String purchaseToken) {
        this.purchaseToken = purchaseToken;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public PurchaseState getPurchaseState() {
        return purchaseState;
    }

    public void setPurchaseState(PurchaseState purchaseState) {
        this.purchaseState = purchaseState;
    }

    public Long getPurchaseTime() {
        return purchaseTime;
    }

    public void setPurchaseTime(Long purchaseTime) {
        this.purchaseTime = purchaseTime;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getOriginalJson() {
        return originalJson;
    }

    public void setOriginalJson(String originalJson) {
        this.originalJson = originalJson;
    }

    public String getDataSignature() {
        return dataSignature;
    }

    public void setDataSignature(String dataSignature) {
        this.dataSignature = dataSignature;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.orderId);
        dest.writeString(this.purchaseToken);
        dest.writeString(this.payload);
        dest.writeString(this.packageName);
        dest.writeInt(this.purchaseState == null ? -1 : this.purchaseState.ordinal());
        dest.writeValue(this.purchaseTime);
        dest.writeString(this.productId);
        dest.writeString(this.originalJson);
        dest.writeString(this.dataSignature);
    }

    public void readFromParcel(Parcel source) {
        this.orderId = source.readString();
        this.purchaseToken = source.readString();
        this.payload = source.readString();
        this.packageName = source.readString();
        int tmpPurchaseState = source.readInt();
        this.purchaseState = tmpPurchaseState == -1 ? null : PurchaseState.values()[tmpPurchaseState];
        this.purchaseTime = (Long) source.readValue(Long.class.getClassLoader());
        this.productId = source.readString();
        this.originalJson = source.readString();
        this.dataSignature = source.readString();
    }

    public PurchaseInfoModel() {
    }

    protected PurchaseInfoModel(Parcel in) {
        this.orderId = in.readString();
        this.purchaseToken = in.readString();
        this.payload = in.readString();
        this.packageName = in.readString();
        int tmpPurchaseState = in.readInt();
        this.purchaseState = tmpPurchaseState == -1 ? null : PurchaseState.values()[tmpPurchaseState];
        this.purchaseTime = (Long) in.readValue(Long.class.getClassLoader());
        this.productId = in.readString();
        this.originalJson = in.readString();
        this.dataSignature = in.readString();
    }

    public static final Parcelable.Creator<PurchaseInfoModel> CREATOR = new Parcelable.Creator<PurchaseInfoModel>() {
        @Override
        public PurchaseInfoModel createFromParcel(Parcel source) {
            return new PurchaseInfoModel(source);
        }

        @Override
        public PurchaseInfoModel[] newArray(int size) {
            return new PurchaseInfoModel[size];
        }
    };
}
