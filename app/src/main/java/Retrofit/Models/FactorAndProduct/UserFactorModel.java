package Retrofit.Models.FactorAndProduct;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class UserFactorModel {

    @SerializedName("id")
    private long id;
    @SerializedName("form_id")
    private long formId;
    @SerializedName("status")
    private boolean status;

    @SerializedName("res_num")
    private String resNum;
    @SerializedName("description")
    private String description;
    @SerializedName("size")
    private String size;

    @SerializedName("store_name")
    private String storeName;
    @SerializedName("store_phone")
    private String storePhone;
    @SerializedName("store_address")
    private String storeAddress;

    @SerializedName("customer_name")
    private String customerName;
    @SerializedName("customer_phone")
    private String customerPhone;
    @SerializedName("customer_address")
    private String customerAddress;

    @SerializedName("logo_name")
    private String logoName;
    @SerializedName("mohr_name")
    private String mohrName;

    @SerializedName("created_at_jalili")
    public String createdAtJalili;

    @SerializedName("products")
    private List<UserFactorProductModel> products;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFormId() {
        return formId;
    }

    public void setFormId(long formId) {
        this.formId = formId;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStorePhone() {
        return storePhone;
    }

    public void setStorePhone(String storePhone) {
        this.storePhone = storePhone;
    }

    public String getStoreAddress() {
        return storeAddress;
    }

    public void setStoreAddress(String storeAddress) {
        this.storeAddress = storeAddress;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getLogoName() {
        return logoName;
    }

    public void setLogoName(String logoName) {
        this.logoName = logoName;
    }

    public String getMohrName() {
        return mohrName;
    }

    public void setMohrName(String mohrName) {
        this.mohrName = mohrName;
    }

    public String getCreatedAtJalili() {
        return createdAtJalili;
    }

    public void setCreatedAtJalili(String createdAtJalili) {
        this.createdAtJalili = createdAtJalili;
    }

    public List<UserFactorProductModel> getProducts() {
        return products;
    }

    public void setProducts(List<UserFactorProductModel> products) {
        this.products = products;
    }
}
