package com.n0711.acsc423.lab5;

import static org.junit.Assert.*;
import android.widget.EditText;
import androidx.test.core.app.ActivityScenario;
import org.junit.Test;

public class MainActivityTest {
    @Test
    public void savedFieldsSurviveClearAndRelaunch() {
        try (ActivityScenario<MainActivity> screen = ActivityScenario.launch(MainActivity.class)) {
            screen.onActivity(activity -> {
                EditText name = activity.findViewById(R.id.etName);
                EditText email = activity.findViewById(R.id.etEmail);
                name.setText("Alex");
                email.setText("alex@example.org");
                activity.findViewById(R.id.save).performClick();
                activity.findViewById(R.id.clear).performClick();
                assertEquals("", name.getText().toString());
                assertEquals("", email.getText().toString());
                activity.findViewById(R.id.retrieve).performClick();
                assertEquals("Alex", name.getText().toString());
                assertEquals("alex@example.org", email.getText().toString());
                activity.findViewById(R.id.clear).performClick();
            });

        }
        try (ActivityScenario<MainActivity> screen = ActivityScenario.launch(MainActivity.class)) {
            screen.onActivity(activity -> {
                EditText name = activity.findViewById(R.id.etName);
                EditText email = activity.findViewById(R.id.etEmail);
                assertEquals("Alex", name.getText().toString());
                assertEquals("alex@example.org", email.getText().toString());
            });
        }
    }
}
