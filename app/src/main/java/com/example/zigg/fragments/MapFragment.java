package com.example.zigg.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;

public class MapFragment extends SupportMapFragment implements OnMapReadyCallback {

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Получаем карту асинхронно
        getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        // Здесь можно настроить карту, например, установить позицию или добавить маркеры
        // Например, установить центр карты на определенную точку:
        // LatLng location = new LatLng(55.7558, 37.6173); // Москва
        // googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 10));
    }
}