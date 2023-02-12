package Room.Repositories;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.util.List;

import Public.Helpers;
import Room.Context.BaseDatabase;
import Room.Context.LocalContext;
import Room.Interfaces.Dao.IFactorDao;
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


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public long insertInfoFactor(FactorModel factor, List<FactorProductModel> products) {
        long id = 0;
        if (factor.getFactorStoreId() > 0){

            UserStoreModel store = getInfoStoreSelected(factor.getFactorStoreId());
            if (store != null) {
                factor.setFactorStoreName(store.getStoreName());
                factor.setFactorStorePhone(store.getStorePhone());
                factor.setFactorStoreAddress(store.getStoreAddress());
            }

            factor.setFactorDateCreate(Helpers.getPersianDateTimeNow());
            factor.setFactorDateUpdate(Helpers.getPersianDateTimeNow());

            factor.setFactorResNum(String.valueOf(Helpers.GenerateRandomNum()));
            id = _dao.InsertResult(factor);
            for (FactorProductModel product: products){
                product.setFactorId(id);
                LocalContext.factorProductRepository(context).InsertResult(product);
            }

        }
        return id;
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public long updateInfoFactor(FactorModel factor, List<FactorProductModel> products) {

        FactorWithProductsModel factorWithProductsModel = GetInfoFactor(factor.getFactorId());
        FactorModel factorInfo = factorWithProductsModel.factor;
        List<FactorProductModel> ListProduct = factorWithProductsModel.products;

        if (factorInfo != null){
            if (factor.getFactorStoreId() > 0){

               UserStoreModel store =  LocalContext.userStoreRepository(context).GetResult(factor.getFactorStoreId());
                if (store != null)
                {
                    factor.setFactorStoreName(store.getStoreName());
                    factor.setFactorStorePhone(store.getStorePhone());
                    factor.setFactorStoreAddress(store.getStoreAddress());
                }

                factor.setFactorDateUpdate(Helpers.getPersianDateTimeNow());

                for (FactorProductModel product: ListProduct){
                    LocalContext.factorProductRepository(context).DeleteResult(product);
                }

                for (FactorProductModel product: products){
                    product.setFactorId(factor.getFactorId());
                    LocalContext.factorProductRepository(context).InsertResult(product);
                }

                if (UpdateResult(factor))
                {
                    return factor.getFactorId();
                }
            }

        }
        return 0;
    }




    public long GetFormFactor(long factorId)
    {
        FactorModel factor = GetResult(factorId);
        if (factor != null)
        {
            return factor.getFormId();
        }
        return 0;
    }

    public boolean SetFormFactor(long factorId , long formId)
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
        return LocalContext.userStoreRepository(context).GetResult(StoreId);
    }


}
