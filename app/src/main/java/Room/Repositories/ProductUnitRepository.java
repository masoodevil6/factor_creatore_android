package Room.Repositories;

import android.content.Context;

import Room.Context.BaseDatabase;
import Room.Interfaces.Dao.IProductUnitDao;
import Room.Interfaces.Repository.IFactorProductRepository;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Models.FactorModel;
import Room.Models.ProductUnitModel;

public class ProductUnitRepository  extends BaseRepository<ProductUnitModel , IProductUnitDao> implements IProductUnitRepository {

    public ProductUnitRepository(Context context){
        super(ProductUnitModel.tableName , BaseDatabase.getInstance(context).getIProductUnitRepository());
    }
}
