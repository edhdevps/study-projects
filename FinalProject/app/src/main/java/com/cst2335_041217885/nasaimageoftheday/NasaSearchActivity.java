package com.cst2335_041217885.nasaimageoftheday;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bumptech.glide.Glide;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;

/**
 * NasaSearchActivity allows the user to select a date and retrieve
 * the NASA Astronomy Picture of the Day (APOD) for that date.
 * Results can be saved to the local SQLite database as favourites.
 * Uses AsyncTask for background HTTP requests to the NASA API.
 */
public class NasaSearchActivity extends AppCompatActivity {

    /** Tag for logging */
    private static final String TAG = "NasaSearchActivity";

    /** NASA APOD API endpoint with API key */
    private static final String NASA_API_URL =
            "https://api.nasa.gov/planetary/apod?api_key=DgPLcIlnmN0Cwrzcg3e9NraFaYLIDI68Ysc6Zh3d&date=";

    /** Navigation drawer */
    private DrawerLayout drawerLayout;

    /** Date input field — opens DatePicker on click */
    private EditText editDate;

    /** Progress bar shown during API request */
    private ProgressBar progressBar;

    /** ImageView to display the NASA image */
    private ImageView imageNasa;

    /** TextViews for image metadata */
    private TextView textTitle, textDate, textUrl, textHdUrl;

    /** Labels shown alongside metadata */
    private TextView labelTitle, labelDate, labelUrl;

    /** Save button shown after a successful search */
    private Button buttonSave;

    /** Currently loaded NasaImage object */
    private NasaImage currentImage;

    /** Database helper */
    private NasaImageDatabaseHelper dbHelper;

    /** Selected date string in format YYYY-MM-DD */
    private String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nasa_search);

        // Initialize database helper
        dbHelper = new NasaImageDatabaseHelper(this);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.nasa_search_title)
                    + " — " + getString(R.string.app_version));
        }

        // Set up navigation drawer
        drawerLayout = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_search, R.string.nav_search
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawers();
            int id = item.getItemId();
            if (id == R.id.nav_search) {
                // Already here
            } else if (id == R.id.nav_favourites) {
                startActivity(new Intent(this, FavouritesActivity.class));
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
            }
            return true;
        });

        // Bind views
        editDate   = findViewById(R.id.edit_date);
        progressBar = findViewById(R.id.progress_bar);
        imageNasa  = findViewById(R.id.image_nasa);
        textTitle  = findViewById(R.id.text_title);
        textDate   = findViewById(R.id.text_date);
        textUrl    = findViewById(R.id.text_url);
        textHdUrl  = findViewById(R.id.text_hdurl);
        labelTitle = findViewById(R.id.label_title);
        labelDate  = findViewById(R.id.label_date);
        labelUrl   = findViewById(R.id.label_url);
        buttonSave = findViewById(R.id.button_save);

        // Open DatePickerDialog when the EditText is clicked
        editDate.setOnClickListener(v -> showDatePicker());

        // Search button triggers AsyncTask
        Button buttonSearch = findViewById(R.id.button_search);
        buttonSearch.setOnClickListener(v -> {
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, getString(R.string.select_date), Toast.LENGTH_SHORT).show();
            } else {
                new FetchNasaImageTask().execute(NASA_API_URL + selectedDate);
            }
        });

        // Save button stores current image to database
        buttonSave.setOnClickListener(v -> saveCurrentImage());
    }

    /**
     * Shows a DatePickerDialog and sets the selected date on the EditText.
     */
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year  = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day   = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Format date as YYYY-MM-DD
                    selectedDate = String.format("%04d-%02d-%02d",
                            selectedYear, selectedMonth + 1, selectedDay);
                    editDate.setText(selectedDate);
                }, year, month, day);

        // NASA APOD starts from June 16, 1995
        Calendar minDate = Calendar.getInstance();
        minDate.set(1995, 5, 16);
        datePicker.getDatePicker().setMinDate(minDate.getTimeInMillis());
        datePicker.getDatePicker().setMaxDate(calendar.getTimeInMillis());
        datePicker.show();
    }

    /**
     * Saves the currently displayed image to the SQLite database.
     * Shows a Toast and Snackbar to confirm the action.
     */
    private void saveCurrentImage() {
        if (currentImage == null) return;

        if (dbHelper.imageExistsForDate(currentImage.getDate())) {
            Toast.makeText(this, R.string.toast_already_saved, Toast.LENGTH_SHORT).show();
            return;
        }

        long rowId = dbHelper.insertImage(currentImage);
        if (rowId != -1) {
            currentImage.setId(rowId);
            Toast.makeText(this, R.string.toast_saved, Toast.LENGTH_SHORT).show();
            Snackbar.make(findViewById(android.R.id.content),
                    R.string.snackbar_save_success, Snackbar.LENGTH_LONG).show();
        }
    }

    /**
     * Opens a URL in the device's built-in web browser.
     *
     * @param url The URL string to open
     */
    private void openInBrowser(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

    /**
     * Updates all UI elements with data from the fetched NasaImage.
     *
     * @param image The NasaImage object returned by the AsyncTask
     */
    private void displayImage(NasaImage image) {
        currentImage = image;

        // Show all hidden views
        imageNasa.setVisibility(View.VISIBLE);
        labelTitle.setVisibility(View.VISIBLE);
        textTitle.setVisibility(View.VISIBLE);
        labelDate.setVisibility(View.VISIBLE);
        textDate.setVisibility(View.VISIBLE);
        labelUrl.setVisibility(View.VISIBLE);
        textUrl.setVisibility(View.VISIBLE);
        textHdUrl.setVisibility(View.VISIBLE);
        buttonSave.setVisibility(View.VISIBLE);

        // Populate text fields
        textTitle.setText(image.getTitle());
        textDate.setText(image.getDate());
        textUrl.setText(image.getUrl());

        // Load image using Glide
        Glide.with(this).load(image.getUrl()).into(imageNasa);

        // Make URL clickable
        textUrl.setOnClickListener(v -> openInBrowser(image.getUrl()));
        textHdUrl.setOnClickListener(v -> openInBrowser(image.getHdUrl()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.help_search_title)
                    .setMessage(R.string.help_search_message)
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * AsyncTask that fetches NASA APOD data from the API on a background thread.
     * Updates the ProgressBar on the UI thread and displays results when done.
     */
    private class FetchNasaImageTask extends AsyncTask<String, Integer, NasaImage> {

        @Override
        protected void onPreExecute() {
            // Show progress bar and hide previous results
            progressBar.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);
            imageNasa.setVisibility(View.GONE);
            buttonSave.setVisibility(View.GONE);
        }

        @Override
        protected NasaImage doInBackground(String... params) {
            try {
                publishProgress(10);

                // Open HTTP connection to NASA API
                URL url = new URL(params[0]);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                publishProgress(40);

                // Read response body
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                publishProgress(70);

                // Parse JSON response
                JSONObject json = new JSONObject(response.toString());
                String title = json.optString("title", "");
                String date  = json.optString("date", selectedDate);
                String imgUrl   = json.optString("url", "");
                String hdUrl = json.optString("hdurl", imgUrl);

                publishProgress(100);

                return new NasaImage(title, date, imgUrl, hdUrl);

            } catch (Exception e) {
                return null;
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            progressBar.setProgress(values[0]);
        }

        @Override
        protected void onPostExecute(NasaImage image) {
            progressBar.setVisibility(View.GONE);
            if (image != null) {
                displayImage(image);
            } else {
                Toast.makeText(NasaSearchActivity.this,
                        "Failed to load image. Please try again.", Toast.LENGTH_LONG).show();
            }
        }
    }
}