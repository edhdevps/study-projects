package com.cst2335_041217885.starlib;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class EmptyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empty);

        // Get the bundle sent from MainActivity via the Intent
        Bundle bundle = getIntent().getExtras();

        // Create the fragment and pass the bundle as arguments
        DetailsFragment fragment = new DetailsFragment();
        fragment.setArguments(bundle);

        // Use FragmentManager to place the fragment inside the FrameLayout
        FragmentManager manager = getSupportFragmentManager();
        manager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}