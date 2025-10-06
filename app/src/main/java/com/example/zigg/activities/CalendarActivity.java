package com.example.zigg.activities;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.GridView;
import android.widget.TextView;
import com.example.zigg.adapters.DateAdapter;
import com.example.zigg.database.AppDatabase;
import com.example.zigg.database.Event;
import com.example.zigg.utils.SessionManager;
import androidx.appcompat.app.AppCompatActivity;
import com.example.zigg.R;
import java.util.ArrayList;

public class CalendarActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private TextView tvSelectedDate;
    private GridView gridView;
    private ArrayList<String> markedDates = new ArrayList<>();
    private DateAdapter adapter;
    private AppDatabase db; // для базы данных
    private SessionManager sessionManager; //  SessionManager

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_calendar);

        // Инициализация базы данных и SessionManager
        db = AppDatabase.getInstance(this);
        sessionManager = new SessionManager(this); //  есть конструктор для SessionManager (будет)

        calendarView = findViewById(R.id.calendarView);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        gridView = findViewById(R.id.gridView);

        adapter = new DateAdapter(this, markedDates);
        gridView.setAdapter(adapter);

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                tvSelectedDate.setText(selectedDate);

                // Обработка добавления или удаления даты из списка
                if (markedDates.contains(selectedDate)) {
                    markedDates.remove(selectedDate);
                } else {
                    markedDates.add(selectedDate);
                    // Создание и сохранение нового мероприятия
                    saveEvent(selectedDate);
                }

                adapter.notifyDataSetChanged();
            }
        });
    }

    private void saveEvent(String selectedDate) {
        String title = "Мероприятие на " + selectedDate;
        String description = "Описание мероприятия";
        String creatorUserId = sessionManager.getUserId();
        long dateMillis = System.currentTimeMillis();
        boolean someFlag = false;

        Event event = new Event(title, description, creatorUserId, dateMillis, someFlag);

        new Thread(() -> {
            db.eventDao().insert(event);
        }).start();
    }
}
