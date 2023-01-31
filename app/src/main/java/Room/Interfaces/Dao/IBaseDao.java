package Room.Interfaces.Dao;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;

import java.util.List;


public interface IBaseDao<T>  /*extends  IBaseTable*/ {

    @RawQuery
    List<T> GetAllResult(SupportSQLiteQuery query);

    @RawQuery
    T GetResult(SupportSQLiteQuery query);

    @Insert
    long InsertResult(T Result);

    @Update
    void UpdateResult(T Result);

    @Delete
    void DeleteResult(T Result);

    @RawQuery
    boolean DeleteResult(SupportSQLiteQuery query);

}
