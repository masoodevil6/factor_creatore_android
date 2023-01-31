package Room.Models;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class FactorWithProductsModel {
    @Embedded
    public FactorModel factor;
    @Relation(
            parentColumn = "id",
            entityColumn = "factor_id"
    )
    public List<FactorProductModel> products;

    public int getFactorTotalPrice()
    {
        int totalPrice = 0;
        for(FactorProductModel product : products){
            totalPrice +=  product.getProductTotalPrice();
        }
        return totalPrice;
    }

}
