package com.izzatinasuha.cathotellocator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private final String API_URL = "http://10.51.38.67/catHotelAPI/get_cat_hotels.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish()); // Go back to home

        // Initialize map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // News button
        FloatingActionButton btnNews = findViewById(R.id.btnNews);
        btnNews.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NewsActivity.class);
            startActivity(intent);
        });

        // About button
        FloatingActionButton btnAbout = findViewById(R.id.btnAbout);
        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // Center map on Petaling Jaya
        LatLng defaultLocation = new LatLng(3.1569, 101.7123);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 13));

        // Enable controls
        mMap.getUiSettings().setZoomControlsEnabled(true);
        mMap.getUiSettings().setCompassEnabled(true);

        // Custom map style
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);

        // Fetch cat hotels
        fetchCatHotels();
    }

    private void fetchCatHotels() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                API_URL,
                null,
                response -> {
                    try {
                        Toast.makeText(this, "✅ Loaded " + response.length() + " cat hotels",
                                Toast.LENGTH_SHORT).show();

                        for (int i = 0; i < response.length(); i++) {
                            JSONObject hotel = response.getJSONObject(i);

                            String name = hotel.getString("name");
                            String details = hotel.getString("details");
                            String services = hotel.getString("services");
                            String hours = hotel.getString("hours");
                            String phone = hotel.getString("phone");
                            double lat = hotel.getDouble("lat");
                            double lng = hotel.getDouble("lng");

                            String snippet = "📋 " + details + "\n" +
                                    "🎯 Services: " + services + "\n" +
                                    "🕐 Hours: " + hours + "\n" +
                                    "📞 Phone: " + phone;

                            mMap.addMarker(new MarkerOptions()
                                    .position(new LatLng(lat, lng))
                                    .title("🏨 " + name)
                                    .snippet(snippet)
                                    .icon(BitmapDescriptorFactory.defaultMarker(
                                            BitmapDescriptorFactory.HUE_ROSE)));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "❌ Error parsing data", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "❌ Connection Error: Check XAMPP",
                        Toast.LENGTH_LONG).show()
        );

        queue.add(request);
    }
}