package Room.Interfaces.Repository;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;

import java.util.List;

import Room.Models.FactorModel;


public interface IBaseRepository<T> {

    List<T> GetAllResult();

    T GetResult(long resultId);

    boolean InsertResult(T Result);

    boolean UpdateResult(T Result);

    boolean DeleteResult(T Result);

    boolean DeleteResult(long resultId);

}
