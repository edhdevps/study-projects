package com.cst2335_041217885.starlib;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the fragment layout
        View view = inflater.inflate(R.layout.fragment_details, container, false);

        // Get the bundle passed when the fragment was created
        Bundle args = getArguments();

        if (args != null) {
            // Populate each TextView with data from the bundle
            ((TextView) view.findViewById(R.id.fill_name)).setText(args.getString("name"));
            ((TextView) view.findViewById(R.id.fill_birth_year)).setText(args.getString("birth_year"));
            ((TextView) view.findViewById(R.id.fill_height)).setText(args.getString("height"));
            ((TextView) view.findViewById(R.id.fill_mass)).setText(args.getString("mass"));
            ((TextView) view.findViewById(R.id.fill_gender)).setText(args.getString("gender"));
        }

        return view;
    }
}