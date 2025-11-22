package com.project.sharpyourvoice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_search) {
                Toast.makeText(this, "Search Clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_thread) {
                Toast.makeText(this, "Thread Clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_playlist) {
                Toast.makeText(this, "Playlist Clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_add_playlist) {
                Toast.makeText(this, "Add Playlist Clicked", Toast.LENGTH_SHORT).show();

                return true;
            }
            return false;
        });
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }
}
