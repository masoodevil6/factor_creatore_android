package Room.Interfaces.Repository;

import androidx.room.Dao;

import Room.Models.UserStoreModel;

@Dao
public interface IUserStoreRepository extends IBaseRepository<UserStoreModel> {

}
