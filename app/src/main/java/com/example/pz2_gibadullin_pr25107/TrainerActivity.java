package com.example.pz2_gibadullin_pr25107;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TrainerActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trainer);
        NavHelper.wire(this, R.id.nav_workouts);

        int[] rows = {R.id.rowSchedule, R.id.rowPlan, R.id.rowProgress, R.id.rowAsk};
        String[] labels = {"Управление расписанием", "План тренировок", "Контроль прогресса", "Задать вопрос тренеру"};
        for (int i = 0; i < rows.length; i++) {
            final String label = labels[i];
            findViewById(rows[i]).setOnClickListener(v ->
                    Toast.makeText(this, label, Toast.LENGTH_SHORT).show());
        }
    }
}
