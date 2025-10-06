package com.example.zigg.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "events")
public class Event {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String title;
    private String description;
    private String date; // Поле для даты
    private long dateMillis;  // дата события в миллисекундах
    private boolean isFavorite;

    public Event(String title, String description, String date, long dateMillis, boolean isFavorite) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.dateMillis = dateMillis;
        this.isFavorite = isFavorite;
    }

    // Геттеры и сеттеры

    public int getId() {
        return id;
    }

    public void setId(int id) {  // Room сам назначит id при вставке
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date; // Геттер для date
    }

    public void setDate(String date) {
        this.date = date; // Сеттер для date
    }

    public long getDateMillis() {
        return dateMillis;
    }

    public void setDateMillis(long dateMillis) {
        this.dateMillis = dateMillis;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
