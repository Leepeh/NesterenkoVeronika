package com.example.zigg.activities;

import android.os.Bundle;
import android.view.MenuItem;
import com.example.zigg.models.Story;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.zigg.adapters.StoryAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.example.zigg.R;
import com.example.zigg.fragments.ProfileFragment;
import com.example.zigg.fragments.FavoritesFragment;
import com.example.zigg.fragments.CalendarFragment;
import com.example.zigg.fragments.NewsFragment;
import com.example.zigg.fragments.ReviewsFragment;
import com.example.zigg.fragments.MapFragment;
import java.util.List;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView storiesRecyclerView;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        storiesRecyclerView = findViewById(R.id.storiesRecyclerView);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        setupStories();
        setupBottomNavigation();

        // По умолчанию показываем карту
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.mapContainer, new MapFragment())
                    .commit();
        }
    }

    private void setupStories() {
        List<Story> stories = new ArrayList<>();
        // Пример данных
        stories.add(new Story("Пользователь 1", R.drawable.ic_launcher_foreground));
        stories.add(new Story("Пользователь 2", R.drawable.ic_launcher_foreground));
        stories.add(new Story("Пользователь 3", R.drawable.ic_launcher_foreground));
        stories.add(new Story("Пользователь 4", R.drawable.ic_launcher_foreground));
        stories.add(new Story("Пользователь 5", R.drawable.ic_launcher_foreground));

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        storiesRecyclerView.setLayoutManager(layoutManager);
        StoryAdapter adapter = new StoryAdapter(stories);
        storiesRecyclerView.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;
                int id = item.getItemId();

                if (id == R.id.navigation_profile) {
                    selectedFragment = new ProfileFragment();
                } else if (id == R.id.navigation_favorites) {
                    selectedFragment = new FavoritesFragment();
                } else if (id == R.id.navigation_calendar) {
                    selectedFragment = new CalendarFragment();
                } else if (id == R.id.navigation_news) {
                    selectedFragment = new NewsFragment();
                } else if (id == R.id.navigation_reviews) {
                    selectedFragment = new ReviewsFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.mapContainer, selectedFragment)
                            .commit();
                    return true;
                }
                return false;
            }
        });
    }
}