package com.example.zigg.database;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

// Аннотация, указывающая на класс базы данных
@Database(entities = {Event.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    // Абстрактный метод для получения DAO
    public abstract EventDao eventDao();

    // Переменная для хранения экземпляра базы данных
    private static volatile AppDatabase INSTANCE;

    // Метод для получения экземпляра базы данных
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "zigg_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
