package Room.Interfaces.Repository;

import androidx.room.Dao;

import java.util.List;

import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.FactorWithProductsModel;

@Dao
public interface IFactorRepository extends IBaseRepository<FactorModel> {

    List<FactorModel> SearchFactorByResNum(String resNum);

    FactorWithProductsModel GetInfoFactor(long factorId);

    long insertInfoFactor(FactorModel factor , List<FactorProductModel> products);

    long updateInfoFactor(FactorModel factor , List<FactorProductModel> products);

    long GetFormFactor(long factorId);

    boolean SetFormFactor(long factorId, long formId);
}
