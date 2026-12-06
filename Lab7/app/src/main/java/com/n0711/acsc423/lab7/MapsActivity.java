package com.n0711.acsc423.lab7;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private Marker selection;
    private TextView status;
    private Button mapType, search;
    private EditText query;
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private Future<?> pending;
    private int requestId;
    private LatLng original;
    private String originalTitle;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_maps);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        originalTitle = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        double lat = getIntent().getDoubleExtra(MainActivity.EXTRA_LATITUDE, Double.NaN);
        double lon = getIntent().getDoubleExtra(MainActivity.EXTRA_LONGITUDE, Double.NaN);
        if (originalTitle == null || !Double.isFinite(lat) || !Double.isFinite(lon)
                || Math.abs(lat) > 90 || Math.abs(lon) > 180) {
            Toast.makeText(this, "Invalid location", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        original = new LatLng(lat, lon);
        status = findViewById(R.id.status);
        mapType = findViewById(R.id.map_type);
        search = findViewById(R.id.search);
        query = findViewById(R.id.address_query);
        findViewById(R.id.back).setOnClickListener(v -> finish());
        mapType.setOnClickListener(v -> {
            boolean satellite = mMap.getMapType() != GoogleMap.MAP_TYPE_SATELLITE;
            mMap.setMapType(satellite ? GoogleMap.MAP_TYPE_SATELLITE : GoogleMap.MAP_TYPE_NORMAL);
            mapType.setText(satellite ? "Normal map" : "Satellite");
        });
        search.setOnClickListener(v -> forwardGeocode());
        SupportMapFragment fragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (fragment != null) fragment.getMapAsync(this);
    }

    @Override public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);
        Marker marker = mMap.addMarker(new MarkerOptions().position(original).title(originalTitle));
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(original, 15f));
        if (marker != null) marker.showInfoWindow();
        status.setText(originalTitle + " — " + coordinates(original));
        mapType.setEnabled(true);
        search.setEnabled(true);
        mMap.setOnMapClickListener(this::reverseGeocode);
    }

    private static String coordinates(LatLng point) {
        return String.format(Locale.US, "%.6f, %.6f", point.latitude, point.longitude);
    }

    private void select(LatLng point, String title, boolean zoom) {
        if (selection != null) selection.remove();
        selection = mMap.addMarker(new MarkerOptions().position(point).title(title));
        mMap.moveCamera(zoom ? CameraUpdateFactory.newLatLngZoom(point, 15f)
                : CameraUpdateFactory.newLatLng(point));
        if (selection != null) selection.showInfoWindow();
    }

    private int beginRequest() {
        if (pending != null) pending.cancel(true);
        return ++requestId;
    }

    // Geocoder's blocking methods support the minimum SDK; run them off the UI thread.
    @SuppressWarnings("deprecation")
    private void reverseGeocode(LatLng point) {
        int id = beginRequest();
        select(point, coordinates(point), false);
        status.setText(coordinates(point) + " — looking up address…");
        pending = worker.submit(() -> {
            String result = "Address unavailable";
            try {
                if (Geocoder.isPresent()) {
                    List<Address> addresses = new Geocoder(this, Locale.getDefault())
                            .getFromLocation(point.latitude, point.longitude, 1);
                    if (addresses != null && !addresses.isEmpty()) {
                        String line = addresses.get(0).getAddressLine(0);
                        if (line != null && !line.isEmpty()) result = line;
                    }
                }
            } catch (Exception e) { result = "Address lookup failed"; }
            String address = result;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed() || id != requestId) return;
                status.setText(coordinates(point) + " — " + address);
                if (selection != null) { selection.setTitle(address); selection.showInfoWindow(); }
                Toast.makeText(this, address, Toast.LENGTH_SHORT).show();
            });
        });
    }

    @SuppressWarnings("deprecation")
    private void forwardGeocode() {
        String name = query.getText().toString().trim();
        if (name.isEmpty()) { query.setError("Enter an address."); return; }
        int id = beginRequest();
        status.setText("Searching…");
        pending = worker.submit(() -> {
            Address found = null;
            String error = "No matching address";
            try {
                if (Geocoder.isPresent()) {
                    List<Address> results = new Geocoder(this, Locale.getDefault()).getFromLocationName(name, 5);
                    if (results != null && !results.isEmpty()) found = results.get(0);
                } else error = "Geocoder unavailable on this device";
            } catch (Exception e) { error = "Address lookup failed"; }
            Address address = found;
            String failure = error;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed() || id != requestId) return;
                if (address == null || !address.hasLatitude() || !address.hasLongitude()) {
                    status.setText(failure);
                    return;
                }
                LatLng point = new LatLng(address.getLatitude(), address.getLongitude());
                select(point, name, true);
                status.setText(name + " — " + coordinates(point));
            });
        });
    }

    @Override protected void onDestroy() {
        ++requestId;
        if (pending != null) pending.cancel(true);
        worker.shutdownNow();
        super.onDestroy();
    }
}
