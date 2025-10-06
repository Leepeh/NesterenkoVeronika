package com.example.zigg.database;  // Используйте один и тот же пакет во всем проекте

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EventDao {

    @Insert
    long insert(Event event);

    @Delete
    void delete(Event event);

    @Query("SELECT * FROM events ORDER BY dateMillis ASC")
    List<Event> getAllEvents();

    @Query("SELECT * FROM events WHERE id = :eventId LIMIT 1")
    Event getEventById(int eventId);
}
