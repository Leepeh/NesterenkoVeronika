package com.example.placemanager;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "places")
public class Place {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String name;
    private String description;
    private String photoUri; // Uri фотографии в строке
    private Long visitDate;  // время посещения в миллисекундах (nullable)

    public Place(String name, String description, String photoUri, Long visitDate) {
        this.name = name;
        this.description = description;
        this.photoUri = photoUri;
        this.visitDate = visitDate;
    }

    // Геттеры и сеттеры
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPhotoUri() { return photoUri; }
    public void setPhotoUri(String photoUri) { this.photoUri = photoUri; }

    public Long getVisitDate() { return visitDate; }
    public void setVisitDate(Long visitDate) { this.visitDate = visitDate; }
}
