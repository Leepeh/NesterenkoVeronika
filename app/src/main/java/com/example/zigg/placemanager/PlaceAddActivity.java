package com.example.placemanager;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.zigg.R;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class PlaceAddActivity extends AppCompatActivity {

    private EditText etName, etDescription;
    private ImageView ivPhoto;
    private Button btnSelectPhoto, btnPickDate, btnSave;
    private TextView tvSelectedDate;

    private Uri photoUri = null;
    private Long visitDateMillis = null;

    private ActivityResultLauncher<String> pickPhotoLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_add);

        etName = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);
        ivPhoto = findViewById(R.id.ivPhoto);
        btnSelectPhoto = findViewById(R.id.btnSelectPhoto);
        btnPickDate = findViewById(R.id.btnPickDate);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        btnSave = findViewById(R.id.btnSave);

        // Инициализация выбора фото из галереи
        pickPhotoLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        photoUri = uri;
                        ivPhoto.setImageURI(uri);
                    }
                });

        btnSelectPhoto.setOnClickListener(v -> pickPhotoLauncher.launch("image/*"));

        btnPickDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> savePlace());
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (DatePicker view, int year, int month, int dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth, 0, 0, 0);
                    visitDateMillis = calendar.getTimeInMillis();
                    tvSelectedDate.setText(android.text.format.DateFormat.format("dd.MM.yyyy", calendar));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void savePlace() {
        final String name = etName.getText().toString().trim();
        final String description = etDescription.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Введите название");
            etName.requestFocus();
            return;
        }

        if (photoUri == null) {
            Toast.makeText(this, "Выберите фото", Toast.LENGTH_SHORT).show();
            return;
        }

        final String photoUriStr = photoUri.toString();

        // Сохраняем в базу в фоне
        new AsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackground(Void... voids) {
                Place place = new Place(name, description, photoUriStr, visitDateMillis);
                AppDatabase db = AppDatabase.getInstance(getApplicationContext());
                db.placeDao().insert(place);
                return null;
            }

            @Override
            protected void onPostExecute(Void aVoid) {
                Toast.makeText(PlaceAddActivity.this, "Место сохранено", Toast.LENGTH_SHORT).show();

                if (visitDateMillis != null) {
                    addEventToCalendar(name, description, visitDateMillis);
                }

                finish();
            }
        }.execute();
    }

    private void addEventToCalendar(String title, String description, long startMillis) {
        Intent intent = new Intent(Intent.ACTION_INSERT)
                .setData(CalendarContract.Events.CONTENT_URI)
                .putExtra(CalendarContract.Events.TITLE, title)
                .putExtra(CalendarContract.Events.DESCRIPTION, description)
                .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMillis)
                .putExtra(CalendarContract.EXTRA_EVENT_END_TIME, startMillis + 60 * 60 * 1000); // 1 час

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Календарь не найден", Toast.LENGTH_SHORT).show();
        }
    }
}
