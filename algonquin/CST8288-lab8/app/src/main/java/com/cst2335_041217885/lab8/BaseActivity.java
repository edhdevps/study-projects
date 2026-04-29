package com.cst2335_041217885.lab8;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class BaseActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    // Drawer layout that wraps the entire screen
    protected DrawerLayout drawerLayout;

    // Toggle button (hamburger icon) that opens/closes the drawer
    protected ActionBarDrawerToggle drawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Child activities will call setContentView() with their own layout
    }

    // Called by child activities after setContentView() to initialize toolbar and drawer
    protected void setupToolbarAndDrawer() {

        // Find and set the toolbar as the app's action bar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Find the drawer layout and navigation view
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navView = findViewById(R.id.nav_view);

        // Connect the hamburger toggle to the drawer
        drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.nav_open,   // accessibility string when drawer opens
                R.string.nav_close   // accessibility string when drawer closes
        );

        // Add the toggle as a listener to the drawer
        drawerLayout.addDrawerListener(drawerToggle);

        // Sync the toggle state with the drawer
        drawerToggle.syncState();

        // Set this activity as the listener for navigation item clicks
        navView.setNavigationItemSelectedListener(this);
    }

    // Handles clicks on Navigation Drawer items
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.nav_home) {
            // Go to MainActivity only if not already there
            if (!(this instanceof MainActivity)) {
                startActivity(new Intent(this, MainActivity.class));
            }
        } else if (id == R.id.nav_dad_joke) {
            // Go to DadJokeActivity only if not already there
            if (!(this instanceof DadJokeActivity)) {
                startActivity(new Intent(this, DadJokeActivity.class));
            }
        } else if (id == R.id.nav_exit) {
            // Close all activities and exit the app
            finishAffinity();
        }

        // Close the drawer after item is selected
        drawerLayout.closeDrawers();
        return true;
    }
}