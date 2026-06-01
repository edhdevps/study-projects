package com.cst2335_041217885.lab4;


import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

// Custom adapter that connects our list of TodoItems to the ListView
public class TodoAdapter extends BaseAdapter {

    private Context context;
    private List<TodoItem> items;

    // Constructor receives the activity context and the data list
    public TodoAdapter(Context context, List<TodoItem> items) {
        this.context = context;
        this.items = items;
    }

    // Returns the total number of items — tells ListView how many rows to create
    @Override
    public int getCount() {
        return items.size();
    }

    // Returns the item object at the given position
    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    // Returns a unique ID for the item — we use the position since there's no database yet
    @Override
    public long getItemId(int position) {
        return position;
    }

    // Called by the ListView for each row — returns a View representing that row
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // Inflate the row layout if it doesn't already exist (reuse for performance)
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.todo_item_row, parent, false);
        }

        // Get the current todo item at this position
        TodoItem currentItem = items.get(position);

        // Find the TextView inside the row layout and set its text
        TextView todoText = convertView.findViewById(R.id.todoTextView);
        todoText.setText(currentItem.getText());

        // If the item is urgent: red background + white text; otherwise reset to defaults
        if (currentItem.isUrgent()) {
            convertView.setBackgroundColor(Color.RED);
            todoText.setTextColor(Color.WHITE);
        } else {
            convertView.setBackgroundColor(Color.TRANSPARENT);
            todoText.setTextColor(Color.BLACK);
        }

        return convertView;
    }
}