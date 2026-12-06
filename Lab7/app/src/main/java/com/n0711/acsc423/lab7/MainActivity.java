package com.n0711.acsc423.lab7;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends FragmentActivity {
    static final String EXTRA_NAME = "name";
    static final String EXTRA_LATITUDE = "latitude";
    static final String EXTRA_LONGITUDE = "longitude";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        EditText name = findViewById(R.id.location_name);
        EditText latitude = findViewById(R.id.latitude);
        EditText longitude = findViewById(R.id.longitude);
        findViewById(R.id.go_to_map).setOnClickListener(v -> {
            String title = name.getText().toString().trim();
            if (title.isEmpty()) { name.setError("Enter a location name."); return; }
            double lat, lon;
            try { lat = Coordinates.parse(latitude.getText().toString(), 90); }
            catch (IllegalArgumentException e) { latitude.setError(e.getMessage()); return; }
            try { lon = Coordinates.parse(longitude.getText().toString(), 180); }
            catch (IllegalArgumentException e) { longitude.setError(e.getMessage()); return; }
            Intent intent = new Intent(this, MapsActivity.class);
            intent.putExtra(EXTRA_NAME, title);
            intent.putExtra(EXTRA_LATITUDE, lat);
            intent.putExtra(EXTRA_LONGITUDE, lon);
            startActivity(intent);
        });
    }
}
