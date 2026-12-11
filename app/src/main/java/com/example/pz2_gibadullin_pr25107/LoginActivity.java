package com.example.pz2_gibadullin_pr25107;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        findViewById(R.id.btnBack).setOnClickListener(
                v -> startActivity(new Intent(this, Splash2Activity.class)));
        findViewById(R.id.btnLogin).setOnClickListener(
                v -> startActivity(new Intent(this, QuickInfoActivity.class)));
        findViewById(R.id.tvRegister).setOnClickListener(
                v -> startActivity(new Intent(this, RegisterActivity.class)));

        ImageButton eye = findViewById(R.id.btnShowPassword);
        EditText password = findViewById(R.id.etPassword);
        eye.setOnClickListener(v -> {
            passwordVisible = !passwordVisible;
            password.setInputType(passwordVisible
                    ? android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    : android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            password.setSelection(password.getText().length());
        });
    }
}
