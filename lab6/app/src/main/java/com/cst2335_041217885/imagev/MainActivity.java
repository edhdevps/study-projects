package com.cst2335_041217885.imagev;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Gets references to the UI elements defined in activity_main.xml
        ImageView catImageView = findViewById(R.id.catImageView);
        ProgressBar progressBar = findViewById(R.id.progressBar);

        // Starts the AsyncTask passing the API URL as parameter
        new CatImages(catImageView, progressBar).execute("https://cataas.com/cat?json=true");
    }

    @SuppressWarnings("deprecation")
    private class CatImages extends AsyncTask<String, Integer, String> {

        // Stores the current cat image to be displayed
        private Bitmap currentCatBitmap;

        //References to UI elements received via constructor
        private final ImageView imageView;
        private final ProgressBar progressBar;

        public CatImages(ImageView imageView, ProgressBar progressBar) {
            this.imageView = imageView;
            this.progressBar = progressBar;
        }

        @Override
        protected String doInBackground(String... urls) {
            String apiUrl = urls[0];

            //Infinite loop - keeps cycling cat images
            while (true) {
                try {
                    //Step 1: Get a random cat image
                    URL url = new URL(apiUrl);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("GET");

                    //Step2: Read the response
                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder jsonBuilder = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        jsonBuilder.append(line);
                    }
                    reader.close();
                    android.util.Log.d("CatImages", "JSON: " + jsonBuilder.toString());

                    //Step 3: Parse the JSON to get the id and URL
                    JSONObject json = new JSONObject(jsonBuilder.toString());
                    String catId = json.getString("id");
                    String catUrl = json.getString("url");

                    //Step 4: Check if image already exists locally
                    File catFile = new File(getFilesDir(), catId + ".jpg");

                    if (catFile.exists()) {
                        //Loads from local storage
                        currentCatBitmap = BitmapFactory.decodeFile(catFile.getAbsolutePath());
                    } else {
                        //Downloads from the internet
                        URL imageUrl = new URL(catUrl);
                        HttpURLConnection imageConnection = (HttpURLConnection) imageUrl.openConnection();
                        InputStream inputStream = imageConnection.getInputStream();

                        // Decodes and saves the image to local storage
                        currentCatBitmap = BitmapFactory.decodeStream(inputStream);
                        FileOutputStream fileOutput = new FileOutputStream(catFile);
                        currentCatBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutput);
                        fileOutput.close();
                        inputStream.close();
                    }

                    // Step 5 — Progress bar loop (gives user time to see the image)
                    for (int i = 0; i < 100; i++) {
                        try {
                            publishProgress(i);
                            Thread.sleep(30); // 30ms x 100 = 3 seconds per image
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override
        protected void onProgressUpdate(Integer... args) {
            int progress = args[0];

            // Updates the progress bar
            progressBar.setProgress(progress);

            // When progress resets to 0, a new image is ready
            if (progress == 0 && currentCatBitmap != null) {
                imageView.setImageBitmap(currentCatBitmap);
            }
        }
    }
}

