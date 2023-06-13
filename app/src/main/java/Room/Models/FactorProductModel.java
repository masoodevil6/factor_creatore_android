package Room.Models;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Relation;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = FactorProductModel.tableName)
public class FactorProductModel implements Serializable {

    public static final String tableName = "factor_product";
    public FactorProductModel(){}

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "id")
    private long factorProductId;

    @ColumnInfo(name = "name")
    private String factorProductName;

    @ColumnInfo(name = "num")
    private double factorProductNum = 1;

    @ColumnInfo(name = "unit")
    private String factorProductUnit;

    @ColumnInfo(name = "price")
    private long factorProductPrice;

    @ColumnInfo(name = "off")
    private long factorProductOff;

    @ColumnInfo(name = "factor_id")
    private long factorId;



    public long getFactorProductId() {
        return factorProductId;
    }

    public void setFactorProductId(long factorProductId) {
        this.factorProductId = factorProductId;
    }

    public String getFactorProductName() {
        return factorProductName;
    }

    public void setFactorProductName(String factorProductName) {
        this.factorProductName = factorProductName;
    }

    public double getFactorProductNum() {
        return factorProductNum;
    }

    public void setFactorProductNum(double factorProductNum) {
        this.factorProductNum = factorProductNum;
    }

    public String getFactorProductUnit() {
        return factorProductUnit;
    }

    public void setFactorProductUnit(String factorProductUnit) {
        this.factorProductUnit = factorProductUnit;
    }

    public long getFactorProductPrice() {
        return factorProductPrice;
    }

    public void setFactorProductPrice(long factorProductPrice) {
        this.factorProductPrice = factorProductPrice;
    }

    public long getFactorProductOff() {
        return factorProductOff;
    }

    public void setFactorProductOff(long factorProductOff) {
        this.factorProductOff = factorProductOff;
    }

    public long getFactorId() {
        return factorId;
    }

    public void setFactorId(long factorId) {
        this.factorId = factorId;
    }

    public double getProductTotalPrice() {
        return (getFactorProductPrice() - getFactorProductOff()) * getFactorProductNum();
    }



}
