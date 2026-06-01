package com.cst2335_041217885.lab4;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // UI components
    private ListView todoListView;
    private EditText todoEditText;
    private Switch urgentSwitch;
    private Button addButton;

    // Data list and adapter
    private List<TodoItem> todoItems;
    private TodoAdapter todoAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables to the XML layout elements by their IDs
        todoListView = findViewById(R.id.todoListView);
        todoEditText = findViewById(R.id.todoEditText);
        urgentSwitch = findViewById(R.id.urgentSwitch);
        addButton = findViewById(R.id.addButton);

        // Initialize the empty list and connect it to the adapter
        todoItems = new ArrayList<>();
        todoAdapter = new TodoAdapter(this, todoItems);
        todoListView.setAdapter(todoAdapter);

        // Add button: creates a new TodoItem and refreshes the list
        addButton.setOnClickListener(view -> {
            String inputText = todoEditText.getText().toString().trim();

            // Do nothing if the EditText is empty
            if (inputText.isEmpty()) {
                Toast.makeText(this, getString(R.string.toast_empty_input), Toast.LENGTH_SHORT).show();
                return;
            }

            boolean isUrgent = urgentSwitch.isChecked();

            // Add the new item to the list
            todoItems.add(new TodoItem(inputText, isUrgent));

            // Clear the EditText after adding
            todoEditText.setText("");

            // Reset the switch back to off
            urgentSwitch.setChecked(false);

            // Tell the adapter that the data changed so it redraws the ListView
            todoAdapter.notifyDataSetChanged();
        });

        // Long click: show an AlertDialog asking if the user wants to delete the selected item
        todoListView.setOnItemLongClickListener((parent, view, position, id) -> {

            // Build the confirmation dialog
            new AlertDialog.Builder(this)
                    .setTitle(getString(R.string.dialog_title))
                    .setMessage(getString(R.string.dialog_message) + position)

                    // Positive button: delete the item at the clicked position
                    .setPositiveButton(getString(R.string.dialog_yes), (dialog, which) -> {
                        todoItems.remove(position);
                        todoAdapter.notifyDataSetChanged();
                    })

                    // Negative button: dismiss without doing anything
                    .setNegativeButton(getString(R.string.dialog_no), (dialog, which) -> dialog.dismiss())

                    .show();

            // Return true to indicate we handled the long click
            return true;
        });
    }
}