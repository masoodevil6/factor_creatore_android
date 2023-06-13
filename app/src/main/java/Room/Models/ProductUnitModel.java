package Room.Models;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = ProductUnitModel.tableName)
public class ProductUnitModel {

    public static final String tableName = "product_unit";
    public ProductUnitModel(){}

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "id")
    private long productUnitId = 0;

    @ColumnInfo(name = "title")
    private String productUnitTitle = "";


    public long getProductUnitId() {
        return productUnitId;
    }

    public void setProductUnitId(long productUnitId) {
        this.productUnitId = productUnitId;
    }

    public String getProductUnitTitle() {
        return productUnitTitle;
    }

    public void setProductUnitTitle(String productUnitTitle) {
        this.productUnitTitle = productUnitTitle;
    }
}
