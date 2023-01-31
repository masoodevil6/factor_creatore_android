package Room.Interfaces.Dao;

import androidx.room.Dao;
import androidx.room.Query;

import java.util.List;

import Room.Models.FactorModel;
import Room.Models.FactorWithProductsModel;

@Dao
public interface IFactorDao extends IBaseDao<FactorModel> {

    @Query("Select * from factor" +
            " where res_num like :resNum " +
            "or res_num like :resNum||'%' " +
            "or res_num like '%'||:resNum " +
            "or res_num like '%'||:resNum||'%'")
    List<FactorModel> SearchFactorByResNum(String resNum);



    @Query("Select * from factor where id=:factorId")
    FactorWithProductsModel GetInfoFactor(long factorId);


}
