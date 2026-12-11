package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class QuickInfoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quick_info);
        NavHelper.wire(this, R.id.nav_home);

        findViewById(R.id.btnAddDevice).setOnClickListener(
                v -> startActivity(new Intent(this, NotificationActivity.class)));
        findViewById(R.id.tvDetach).setOnClickListener(
                v -> startActivity(new Intent(this, Notification2Activity.class)));
    }
}
