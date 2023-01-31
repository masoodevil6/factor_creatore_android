package Room.Repositories;

import android.content.Context;

import Room.Context.BaseDatabase;
import Room.Interfaces.Dao.IUserStoreDao;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.UserStoreModel;

public class UserStoreRepository extends BaseRepository<UserStoreModel , IUserStoreDao>  implements IUserStoreRepository {

    public UserStoreRepository(Context context){
        super(UserStoreModel.tableName , BaseDatabase.getInstance(context).getUserStoreRepository());
    }


}
