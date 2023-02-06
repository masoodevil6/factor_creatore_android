package Room.Repositories;

import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;

import java.util.List;

import Room.Interfaces.Dao.IBaseDao;
import Room.Interfaces.Repository.IBaseRepository;


public class BaseRepository<TModel , T extends IBaseDao> implements IBaseRepository<TModel> {

    protected String _tableName="";
    protected T _dao;

    public BaseRepository(String tableName , T dao){
        this._tableName = tableName;
        this._dao = dao;
    }

    @Override
    public List<TModel> GetAllResult() {
        SimpleSQLiteQuery query = new SimpleSQLiteQuery("SELECT * FROM "+_tableName+" ORDER BY id desc ");
        return _dao.GetAllResult(query);
    }

    @Override
    public TModel GetResult(long resultId) {
        SimpleSQLiteQuery query = new SimpleSQLiteQuery("SELECT * FROM " +_tableName+" where id=?", new Object[] {resultId});
        return (TModel) _dao.GetResult(query);
    }

    @Override
    public boolean InsertResult(TModel Result) {
        try{
            _dao.InsertResult(Result);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }

    @Override
    public boolean UpdateResult(TModel Result) {
        try{
            _dao.UpdateResult(Result);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }

    @Override
    public boolean DeleteResult(TModel Result) {
        try{
            _dao.DeleteResult(Result);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }

    @Override
    public boolean DeleteResult(long resultId) {
        try{
            SimpleSQLiteQuery query = new SimpleSQLiteQuery("Delete FROM " +_tableName+" where id=?", new Object[] {resultId});
            _dao.DeleteResult(query);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }



}
