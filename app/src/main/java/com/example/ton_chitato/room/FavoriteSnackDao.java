package com.example.ton_chitato.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface FavoriteSnackDao {

    @Query("SELECT * FROM favorite_snacks ORDER BY id DESC")
    List<FavoriteSnack> getAllFavorites();

    @Insert
    void insertFavorite(FavoriteSnack snack);

    @Update
    void updateFavorite(FavoriteSnack snack);

    @Delete
    void deleteFavorite(FavoriteSnack snack);
}