package com.cst2335_041217885.nasaimageoftheday;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * AboutFragment displays the application information inside the AboutActivity.
 * Using a Fragment here satisfies the project requirement of having at least
 * one Fragment in the graphical interface.
 */
public class AboutFragment extends Fragment {

    /**
     * Required empty constructor for Fragment instantiation.
     */
    public AboutFragment() {}

    /**
     * Inflates the fragment layout.
     *
     * @param inflater           LayoutInflater to inflate views
     * @param container          Parent ViewGroup
     * @param savedInstanceState Saved state bundle
     * @return The inflated View for this fragment
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_about, container, false);
    }
}