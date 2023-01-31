package Room.Context;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import Room.Interfaces.Dao.IFactorProductDao;
import Room.Interfaces.Dao.IFactorDao;
import Room.Interfaces.Dao.IProductUnitDao;
import Room.Interfaces.Dao.IUserStoreDao;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;


@Database(
        version = 1,
        entities = {
                FactorModel.class ,
                FactorProductModel.class ,
                ProductUnitModel.class ,
                UserStoreModel.class ,
        })
public abstract class BaseDatabase extends RoomDatabase {

    public BaseDatabase(){}

    private static BaseDatabase baseDatabase;

    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static BaseDatabase getInstance(Context context){
        if (baseDatabase == null){
            baseDatabase =  Room.databaseBuilder(
                    context.getApplicationContext()
                    , BaseDatabase.class , "dbFactorSaze")
                    .allowMainThreadQueries()
                    .build();
        }
        return baseDatabase;
    }


    public abstract IFactorDao getIFactorRepository();
    public abstract IFactorProductDao getIFactorProductRepository();
    public abstract IProductUnitDao getIProductUnitRepository();
    public abstract IUserStoreDao getUserStoreRepository();


}
