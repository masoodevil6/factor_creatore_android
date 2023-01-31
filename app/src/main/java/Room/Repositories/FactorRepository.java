package Room.Repositories;

import android.content.Context;

import java.util.List;

import Room.Context.BaseDatabase;
import Room.Context.LocalBaseContext;
import Room.Interfaces.Dao.IFactorDao;
import Room.Interfaces.Repository.IFactorProductRepository;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.FactorWithProductsModel;
import Room.Models.UserStoreModel;

public class FactorRepository extends BaseRepository<FactorModel , IFactorDao> implements IFactorRepository {

    Context context;
    public FactorRepository(Context context){
        super(FactorModel.tableName , BaseDatabase.getInstance(context).getIFactorRepository());
        this.context = context;
    }



    @Override
    public List<FactorModel> SearchFactorByResNum(String resNum) {
        return _dao.SearchFactorByResNum(resNum);
    }


    @Override
    public FactorWithProductsModel GetInfoFactor(long factorId) {
        return _dao.GetInfoFactor(factorId);
    }


    @Override
    public long insertInfoFactor(FactorModel factor, List<FactorProductModel> products) {
        long id = 0;
        if (factor.getFactorStoreId() > 0){

            UserStoreModel store = getInfoStoreSelected(factor.getFactorStoreId());
            if (store != null)
            {
                factor.setFactorResNum("123");
                //FactorResNum = Helpers.RandomNumber().ToString(),
                factor.setFactorStoreName(store.getStoreName());
                factor.setFactorStorePhone(store.getStorePhone());
                factor.setFactorStoreAddress(store.getStoreAddress());

                id = _dao.InsertResult(factor);
                for (FactorProductModel product: products){
                    product.setFactorId(id);
                    LocalBaseContext.factorProductRepository(context).InsertResult(product);
                }
            }

        }
        return id;
    }


    @Override
    public long updateInfoFactor(FactorModel factor, List<FactorProductModel> products) {

        FactorWithProductsModel factorWithProductsModel = GetInfoFactor(factor.getFactorId());
        FactorModel factorInfo = factorWithProductsModel.factor;
        List<FactorProductModel> ListProduct = factorWithProductsModel.products;

        if (factorInfo != null){
            if (factor.getFactorStoreId() > 0){
               UserStoreModel store =  LocalBaseContext.userStoreRepository(context).GetResult(factor.getFactorStoreId());

                if (store != null)
                {
                    factor.setFactorStoreName(store.getStoreName());
                    factor.setFactorStorePhone(store.getStorePhone());
                    factor.setFactorStoreAddress(store.getStoreAddress());
                }
                else
                {
                    return 0;
                }

                for (FactorProductModel product: ListProduct){
                    LocalBaseContext.factorProductRepository(context).DeleteResult(product);
                }

                for (FactorProductModel product: products){
                    product.setFactorId(factor.getFactorId());
                    LocalBaseContext.factorProductRepository(context).InsertResult(product);
                }

                if (UpdateResult(factor))
                {
                    return factor.getFactorId();
                }
            }

        }
        return 0;
    }




    public long GetFormFactor(int factorId)
    {
        FactorModel factor = GetResult(factorId);
        if (factor != null)
        {
            return factor.getFormId();
        }
        return 0;
    }

    public boolean SetFormFactor(int factorId , int formId)
    {
        FactorModel factor = GetResult(factorId);
        if (factor != null)
        {
            factor.setFormId(formId);
            if (UpdateResult(factor))
            {
                return true;
            }
        }
        return false;
    }


    /// =====================================================
    private UserStoreModel getInfoStoreSelected(long StoreId)
    {
        return LocalBaseContext.userStoreRepository(context).GetResult(StoreId);
    }


}
