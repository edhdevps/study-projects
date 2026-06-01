package com.cst2335_041217885.nasaimageoftheday;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

/**
 * FavouritesActivity displays a ListView of NASA images saved by the user.
 * Tapping an item shows its details in an AlertDialog.
 * Long pressing an item prompts the user to delete it from the database.
 */
public class FavouritesActivity extends AppCompatActivity {

    /** Tag for logging */
    private static final String TAG = "FavouritesActivity";

    /** Navigation drawer */
    private DrawerLayout drawerLayout;

    /** ListView showing saved images */
    private ListView listFavourites;

    /** Message shown when the list is empty */
    private TextView textEmpty;

    /** Database helper */
    private NasaImageDatabaseHelper dbHelper;

    /** List of saved NasaImage objects */
    private List<NasaImage> imageList;

    /** Adapter for the ListView */
    private ArrayAdapter<NasaImage> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourites);

        // Initialize database helper
        dbHelper = new NasaImageDatabaseHelper(this);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.favourites_title)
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
                startActivity(new Intent(this, NasaSearchActivity.class));
            } else if (id == R.id.nav_favourites) {
                // Already here
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
            }
            return true;
        });

        // Bind views
        listFavourites = findViewById(R.id.list_favourites);
        textEmpty = findViewById(R.id.text_empty);

        // Load data and set up adapter
        loadFavourites();

        // Tap item — show details dialog
        listFavourites.setOnItemClickListener((parent, view, position, id) -> {
            NasaImage image = imageList.get(position);
            showDetailsDialog(image);
        });

        // Long press item — confirm deletion
        listFavourites.setOnItemLongClickListener((parent, view, position, id) -> {
            NasaImage image = imageList.get(position);
            showDeleteDialog(image, position);
            return true;
        });
    }

    /**
     * Loads all saved images from the database and updates the ListView.
     * Shows an empty state message if there are no saved images.
     */
    private void loadFavourites() {
        imageList = dbHelper.getAllImages();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_2,
                android.R.id.text1,
                imageList) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                NasaImage image = imageList.get(position);
                ((TextView) view.findViewById(android.R.id.text1)).setText(image.getTitle());
                ((TextView) view.findViewById(android.R.id.text2)).setText(image.getDate());
                return view;
            }
        };
        listFavourites.setAdapter(adapter);

        // Toggle empty state visibility
        if (imageList.isEmpty()) {
            textEmpty.setVisibility(View.VISIBLE);
            listFavourites.setVisibility(View.GONE);
        } else {
            textEmpty.setVisibility(View.GONE);
            listFavourites.setVisibility(View.VISIBLE);
        }
    }

    /**
     * Shows an AlertDialog with full details of the selected image.
     * Includes a clickable link to open the HD image in the browser.
     *
     * @param image The NasaImage to display
     */
    private void showDetailsDialog(NasaImage image) {
        String message = getString(R.string.image_title_label) + " " + image.getTitle() + "\n\n"
                + getString(R.string.image_date_label) + " " + image.getDate() + "\n\n"
                + getString(R.string.image_url_label) + " " + image.getUrl();

        new AlertDialog.Builder(this)
                .setTitle(image.getTitle())
                .setMessage(message)
                .setPositiveButton(R.string.image_hdurl_label, (dialog, which) -> {
                    // Open HD URL in browser
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(image.getHdUrl()));
                    startActivity(intent);
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    /**
     * Shows a confirmation dialog before deleting an image from the database.
     *
     * @param image    The NasaImage to delete
     * @param position The position in the list
     */
    private void showDeleteDialog(NasaImage image, int position) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_delete_title)
                .setMessage(R.string.dialog_delete_message)
                .setPositiveButton(R.string.dialog_yes, (dialog, which) -> {
                    dbHelper.deleteImage(image.getId());
                    imageList.remove(position);
                    adapter.notifyDataSetChanged();
                    Snackbar.make(findViewById(android.R.id.content),
                            R.string.snackbar_deleted, Snackbar.LENGTH_LONG).show();
                    // Refresh empty state
                    if (imageList.isEmpty()) {
                        textEmpty.setVisibility(View.VISIBLE);
                        listFavourites.setVisibility(View.GONE);
                    }
                })
                .setNegativeButton(R.string.dialog_no, null)
                .show();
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
                    .setTitle(R.string.help_favourites_title)
                    .setMessage(R.string.help_favourites_message)
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}