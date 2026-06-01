package com.cst2335_041217885.nasaimageoftheday;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

/**
 * MainActivity serves as the entry point of the application.
 * It hosts the Toolbar and NavigationDrawer used to navigate
 * between NasaSearchActivity, FavouritesActivity, and AboutActivity.
 * Uses SharedPreferences to remember the last activity visited.
 */
public class MainActivity extends AppCompatActivity {

    /** Tag for logging */
    private static final String TAG = "MainActivity";

    /** SharedPreferences file name */
    private static final String PREFS_NAME = "NasaAppPrefs";

    /** Key for storing last visited activity */
    private static final String KEY_LAST_ACTIVITY = "last_activity";

    /** Navigation drawer layout */
    private DrawerLayout drawerLayout;

    /** Toggle button for opening/closing the drawer */
    private ActionBarDrawerToggle drawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.app_name) + " — " + getString(R.string.app_version));
        }

        // Set up navigation drawer
        drawerLayout = findViewById(R.id.drawer_layout);
        drawerToggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_search, R.string.nav_search
        );
        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        // Set up navigation item clicks
        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawers();
            int id = item.getItemId();
            if (id == R.id.nav_search) {
                saveLastActivity("NasaSearchActivity");
                startActivity(new Intent(this, NasaSearchActivity.class));
            } else if (id == R.id.nav_favourites) {
                saveLastActivity("FavouritesActivity");
                startActivity(new Intent(this, FavouritesActivity.class));
            } else if (id == R.id.nav_about) {
                saveLastActivity("AboutActivity");
                startActivity(new Intent(this, AboutActivity.class));
            }
            return true;
        });

        // Load last visited activity from SharedPreferences
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String lastActivity = prefs.getString(KEY_LAST_ACTIVITY, "");
        TextView textWelcome = findViewById(R.id.text_welcome);
        if (!lastActivity.isEmpty()) {
            textWelcome.setText(getString(R.string.welcome_message) + "\n\nLast visited: " + lastActivity);
        }
    }

    /**
     * Inflates the toolbar menu with the help icon.
     */
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    /**
     * Handles toolbar menu item clicks.
     * Shows an AlertDialog when the help icon is pressed.
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            showHelpDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Displays an AlertDialog with instructions for using the app.
     */
    private void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help_about_title)
                .setMessage(R.string.help_about_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    /**
     * Saves the name of the last visited activity to SharedPreferences.
     *
     * @param activityName Name of the activity to save
     */
    private void saveLastActivity(String activityName) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        prefs.edit().putString(KEY_LAST_ACTIVITY, activityName).apply();
    }
}