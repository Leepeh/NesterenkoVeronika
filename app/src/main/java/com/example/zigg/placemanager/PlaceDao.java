package com.example.placemanager;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PlaceDao {
    @Insert
    void insert(Place place);

    @Query("SELECT * FROM places ORDER BY id DESC")
    List<Place> getAll();
}
