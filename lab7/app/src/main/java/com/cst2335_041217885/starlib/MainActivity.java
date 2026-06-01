package com.cst2335_041217885.starlib;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Stores all character data fetched from the API
    private ArrayList<JSONObject> characters = new ArrayList<>();

    // Adapter that connects the data to the ListView
    private CharacterAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.characterList);

        // Create and attach the adapter to the ListView
        adapter = new CharacterAdapter();
        listView.setAdapter(adapter);

        // Start fetching data from the Star Wars API in background
        new FetchCharactersTask().execute();

        // Set click listener — detects phone vs tablet by looking for fragmentContainer
        listView.setOnItemClickListener((parent, view, position, id) -> {

            JSONObject character = characters.get(position);

            try {
                // Pack character data into a Bundle to send to the Fragment
                Bundle bundle = new Bundle();
                bundle.putString("name",       character.getString("name"));
                bundle.putString("birth_year", character.getString("birth_year"));
                bundle.putString("height",     character.getString("height"));
                bundle.putString("mass",       character.getString("mass"));
                bundle.putString("gender",     character.getString("gender"));

                // Check if we are on a tablet (fragmentContainer only exists in layout-sw720dp)
                View fragmentContainer = findViewById(R.id.fragmentContainer);

                if (fragmentContainer == null) {
                    // PHONE: open EmptyActivity and let it host the fragment
                    Intent intent = new Intent(MainActivity.this, EmptyActivity.class);
                    intent.putExtras(bundle);
                    startActivity(intent);
                } else {
                    // TABLET: show the fragment directly beside the ListView
                    DetailsFragment fragment = new DetailsFragment();
                    fragment.setArguments(bundle);

                    FragmentManager manager = getSupportFragmentManager();
                    manager.beginTransaction()
                            .replace(R.id.fragmentContainer, fragment)
                            .commit();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // -------------------------------------------------------------------------
    // AsyncTask — runs the network call on a background thread
    // -------------------------------------------------------------------------
    private class FetchCharactersTask extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            // This runs OFF the UI thread — network calls must be here
            StringBuilder result = new StringBuilder();
            try {
                URL url = new URL("https://swapi.info/api/people");                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                reader.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
            return result.toString();
        }

        @Override
        protected void onPostExecute(String responseText) {
            // This runs BACK on the UI thread — safe to update the UI here
            try {
                JSONArray results = new JSONArray(responseText);
                for (int i = 0; i < results.length(); i++) {
                    characters.add(results.getJSONObject(i));
                }

                // Tell the adapter the data changed so it refreshes the ListView
                adapter.notifyDataSetChanged();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // -------------------------------------------------------------------------
    // BaseAdapter — tells the ListView how to display each character
    // -------------------------------------------------------------------------
    private class CharacterAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return characters.size();
        }

        @Override
        public Object getItem(int position) {
            return characters.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // Reuse existing views for performance
            TextView textView;
            if (convertView == null) {
                textView = new TextView(MainActivity.this);
                textView.setTextSize(18);
                textView.setPadding(16, 16, 16, 16);
            } else {
                textView = (TextView) convertView;
            }

            try {
                textView.setText(characters.get(position).getString("name"));
            } catch (Exception e) {
                e.printStackTrace();
            }

            return textView;
        }
    }
}