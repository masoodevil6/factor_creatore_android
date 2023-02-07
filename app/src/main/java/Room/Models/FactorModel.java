package Room.Models;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Relation;

import java.util.List;


@Entity(tableName = FactorModel.tableName)

public class FactorModel   {

    public static final String tableName = "factor";
    public FactorModel(){}

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "id")
    private long factorId;

    @ColumnInfo(name = "form_id")
    private long formId;

    @ColumnInfo(name = "created_at")
    private String factorDateCreate;
    @ColumnInfo(name = "updated_at")
    private String factorDateUpdate;

    @ColumnInfo(name = "res_num")
    private String factorResNum;
    @ColumnInfo(name = "description")
    private String factorDescription;


    @ColumnInfo(name = "customer_name")
    private String factorCustomerName;
    @ColumnInfo(name = "customer_phone")
    private String factorCustomerPhone;
    @ColumnInfo(name = "customer_address")
    private String factorCustomerAddress;

    @ColumnInfo(name = "store_id")
    private long factorStoreId;
    @ColumnInfo(name = "store_name")
    private String factorStoreName;
    @ColumnInfo(name = "store_phone")
    private String factorStorePhone;
    @ColumnInfo(name = "store_address")
    private String factorStoreAddress;




    public long getFactorId() {
        return factorId;
    }

    public void setFactorId(long factorId) {
        this.factorId = factorId;
    }

    public long getFormId() {
        return formId;
    }

    public void setFormId(long formId) {
        this.formId = formId;
    }

    public String getFactorDateCreate() {
        return factorDateCreate;
    }

    public void setFactorDateCreate(String factorDateCreate) {
        this.factorDateCreate = factorDateCreate;
    }

    public String getFactorDateUpdate() {
        return factorDateUpdate;
    }

    public void setFactorDateUpdate(String factorDateUpdate) {
        this.factorDateUpdate = factorDateUpdate;
    }

    public String getFactorResNum() {
        return factorResNum;
    }

    public void setFactorResNum(String factorResNum) {
        this.factorResNum = factorResNum;
    }

    public String getFactorDescription() {
        return factorDescription;
    }

    public void setFactorDescription(String factorDescription) {
        this.factorDescription = factorDescription;
    }

    public String getFactorCustomerName() {
        return factorCustomerName;
    }

    public void setFactorCustomerName(String factorCustomerName) {
        this.factorCustomerName = factorCustomerName;
    }

    public String getFactorCustomerPhone() {
        return factorCustomerPhone;
    }

    public void setFactorCustomerPhone(String factorCustomerPhone) {
        this.factorCustomerPhone = factorCustomerPhone;
    }

    public String getFactorCustomerAddress() {
        return factorCustomerAddress;
    }

    public void setFactorCustomerAddress(String factorCustomerAddress) {
        this.factorCustomerAddress = factorCustomerAddress;
    }


    public long getFactorStoreId() {
        return factorStoreId;
    }

    public void setFactorStoreId(long factorStoreId) {
        this.factorStoreId = factorStoreId;
    }

    public String getFactorStoreName() {
        return factorStoreName;
    }

    public void setFactorStoreName(String factorStoreName) {
        this.factorStoreName = factorStoreName;
    }

    public String getFactorStorePhone() {
        return factorStorePhone;
    }

    public void setFactorStorePhone(String factorStorePhone) {
        this.factorStorePhone = factorStorePhone;
    }

    public String getFactorStoreAddress() {
        return factorStoreAddress;
    }

    public void setFactorStoreAddress(String factorStoreAddress) {
        this.factorStoreAddress = factorStoreAddress;
    }
}
