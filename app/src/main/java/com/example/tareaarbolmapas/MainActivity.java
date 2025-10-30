package com.example.tareaarbolmapas;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.*;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.78629,-63.18117);

        myMap.moveCamera(CameraUpdateFactory.newLatLng(santaCruz));
        MarkerOptions options = new MarkerOptions().position(santaCruz).title("Santa curz Puej");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(options);

        // david
        MarkerOptions m1 = new MarkerOptions()
                .position(new LatLng(40.34635587330632, -3.7140744116724567))
                .title("david");
        m1.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(m1);

        // sergio/yo
        MarkerOptions m2 = new MarkerOptions()
                .position(new LatLng(-17.758984, -63.194824))
                .title("sergio/yo");
        m2.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(m2);

        // tia marisol/gonzalo
        MarkerOptions m3 = new MarkerOptions()
                .position(new LatLng(-17.759799, -63.194958))
                .title("tia marisol/gonzalo");
        m3.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(m3);

        // tia karina
        MarkerOptions m4 = new MarkerOptions()
                .position(new LatLng(-17.8061468, -63.1534716))
                .title("tia karina");
        m4.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(m4);

        // abuela santa cruz
        MarkerOptions m5 = new MarkerOptions()
                .position(new LatLng(-17.7885929, -63.1676867))
                .title("abuela elvira");
        m5.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(m5);

        // abuela la paz
        MarkerOptions m6 = new MarkerOptions()
                .position(new LatLng(-16.532639977780082, -68.08052547347297))
                .title("abuela conchi");
        m6.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(m6);
    }


}