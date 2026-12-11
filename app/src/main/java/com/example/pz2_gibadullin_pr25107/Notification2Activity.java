package com.example.pz2_gibadullin_pr25107;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Notification2Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification2);
        findViewById(R.id.btnYes).setOnClickListener(v -> finish());
        findViewById(R.id.btnNo).setOnClickListener(v -> finish());
    }
}
