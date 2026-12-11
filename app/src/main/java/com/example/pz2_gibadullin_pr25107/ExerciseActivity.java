package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ExerciseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise);
        NavHelper.wire(this, R.id.nav_profile);

        findViewById(R.id.btnStop).setOnClickListener(
                v -> startActivity(new Intent(this, Notification2Activity.class)));

        Button pause = findViewById(R.id.btnPause);
        pause.setOnClickListener(v -> pause.setText(
                pause.getText().toString().equals(getString(R.string.pause))
                        ? R.string.yes : R.string.pause));
    }
}
