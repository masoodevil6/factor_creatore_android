package Room.Context;

import android.annotation.SuppressLint;
import android.content.Context;

import Room.Interfaces.Repository.IFactorProductRepository;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Repositories.FactorProductRepository;
import Room.Repositories.FactorRepository;
import Room.Repositories.ProductUnitRepository;
import Room.Repositories.UserStoreRepository;

public class LocalBaseContext {

    private static IFactorRepository _factorRepository;
    private static IFactorProductRepository _factorProductRepository;
    private static IProductUnitRepository _productUnitRepository;
    private static IUserStoreRepository _userStoreRepository;


    public static IFactorRepository factorRepository(Context context){
        if (_factorRepository == null)
        {
            _factorRepository = new FactorRepository(context);
        }
        return _factorRepository;
    }



    public static IFactorProductRepository factorProductRepository(Context context){
        if (_factorProductRepository == null)
        {
            _factorProductRepository = new FactorProductRepository(context);
        }
        return _factorProductRepository;
    }


    public static IProductUnitRepository productUnitRepository(Context context){
        if (_productUnitRepository == null)
        {
            _productUnitRepository = new ProductUnitRepository(context);
        }
        return _productUnitRepository;
    }


    public static IUserStoreRepository userStoreRepository(Context context){
        if (_userStoreRepository == null)
        {
            _userStoreRepository = new UserStoreRepository(context);
        }
        return _userStoreRepository;
    }
}
