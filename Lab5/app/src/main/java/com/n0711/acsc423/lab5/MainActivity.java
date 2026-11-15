package com.n0711.acsc423.lab5;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;

public class MainActivity extends Activity {
    private EditText name;
    private EditText email;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        name = findViewById(R.id.etName);
        email = findViewById(R.id.etEmail);
        preferences = getSharedPreferences("mypref", MODE_PRIVATE);
        if (state == null) retrieve();

        findViewById(R.id.save).setOnClickListener(v -> preferences.edit()
                .putString("nameKey", name.getText().toString())
                .putString("emailKey", email.getText().toString())
                .apply());
        findViewById(R.id.retrieve).setOnClickListener(v -> retrieve());
        findViewById(R.id.clear).setOnClickListener(v -> {
            name.setText("");
            email.setText("");
        });
    }

    private void retrieve() {
        name.setText(preferences.getString("nameKey", ""));
        email.setText(preferences.getString("emailKey", ""));
    }
}
