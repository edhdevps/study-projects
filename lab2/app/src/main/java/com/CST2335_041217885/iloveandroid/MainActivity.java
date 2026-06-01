package com.CST2335_041217885.iloveandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the layout defined in activity_main_linear.xml as the user interface
        setContentView(R.layout.activity_main_linear);

        // 1. Initialization: Get references to UI components defined in XML using the R class
        TextView tvTitle = findViewById(R.id.tv_title);
        EditText etInput = findViewById(R.id.et_input);
        Button btnPressMe = findViewById(R.id.btn_press_me);
        CheckBox cbCheck = findViewById(R.id.cb_check);

        // 2. Button Event: Set a listener to update the TextView and show a Toast message
        btnPressMe.setOnClickListener(click -> {
            // Get text from EditText and update the TextView
            String inputText = etInput.getText().toString();
            tvTitle.setText(inputText);

            // Retrieve the translated toast message from strings.xml
            String toastMsg = getResources().getString(R.string.toast_message);
            Toast.makeText(this, toastMsg, Toast.LENGTH_SHORT).show();
        });

        // 3. Checkbox Event: Set a listener to show a Snackbar with an Undo action
        cbCheck.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Determine status string based on the checkbox state
            String status = isChecked ? getResources().getString(R.string.on_text) : getResources().getString(R.string.off_text);
            String snackMsg = getResources().getString(R.string.snack_text) + status;

            // Create and display a Snackbar with an "Undo" action
            Snackbar snackbar = Snackbar.make(buttonView, snackMsg, Snackbar.LENGTH_LONG);
            snackbar.setAction(getResources().getString(R.string.undo), v -> {
                // Revert the checkbox state
                cbCheck.setChecked(!isChecked);
            });
            snackbar.show();
        });
    }
}