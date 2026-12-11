package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        findViewById(R.id.btnContinue).setOnClickListener(
                v -> startActivity(new Intent(this, LoginActivity.class)));
    }
}
