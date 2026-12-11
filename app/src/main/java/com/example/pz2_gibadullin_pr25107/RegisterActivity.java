package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            Toast.makeText(this, "Регистрация (демо)", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, QuickInfoActivity.class));
        });
        findViewById(R.id.tvLogin).setOnClickListener(
                v -> startActivity(new Intent(this, LoginActivity.class)));
    }
}
