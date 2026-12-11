package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Splash2Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash2);
        findViewById(R.id.btnContinue).setOnClickListener(
                v -> startActivity(new Intent(this, LoginActivity.class)));
    }
}
