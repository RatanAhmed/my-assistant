package com.example.myassistant.db;
import androidx.room.*;
import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    @Query("SELECT * FROM users WHERE isSynced = 0")
    List<UserEntity> getUnsyncedUsers();

    @Update
    void update(UserEntity user);
}
