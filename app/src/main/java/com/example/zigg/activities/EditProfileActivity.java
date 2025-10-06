package com.example.zigg.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import com.example.zigg.R;
import com.example.zigg.utils.DatabaseHelper;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnSave;
    private ImageView imgLogo;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Инициализация View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnSave = findViewById(R.id.btnSave);
        imgLogo = findViewById(R.id.imgLogo);
        databaseHelper = new DatabaseHelper(this); // Инициализация базы данных

        // Обработчик нажатия на кнопку
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString();

                if (TextUtils.isEmpty(email)) {
                    etUsername.setError("Введите email");
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    etPassword.setError("Введите пароль");
                    return;
                }

                boolean isInserted = databaseHelper.insertUser(email, password);
                if (isInserted) {
                    Toast.makeText(EditProfileActivity.this, "Данные сохранены", Toast.LENGTH_SHORT).show();
                    etUsername.setText("");
                    etPassword.setText("");
                } else {
                    Toast.makeText(EditProfileActivity.this, "Ошибка при сохранении данных", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

} // закрываем класс EditProfileActivity
