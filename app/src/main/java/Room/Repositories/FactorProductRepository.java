package Room.Repositories;

import android.content.Context;

import Room.Context.BaseDatabase;
import Room.Interfaces.Dao.IFactorProductDao;
import Room.Interfaces.Repository.IFactorProductRepository;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorProductModel;

public class FactorProductRepository extends BaseRepository<FactorProductModel , IFactorProductDao> implements IFactorProductRepository {

    public FactorProductRepository(Context context){
        super(FactorProductModel.tableName , BaseDatabase.getInstance(context).getIFactorProductRepository());
    }

}
