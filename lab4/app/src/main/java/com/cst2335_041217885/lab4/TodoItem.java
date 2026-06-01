package com.cst2335_041217885.lab4;


// Model class that holds the data for a single to-do item
public class TodoItem {

    private String text;     // The description of the task
    private boolean urgent;  // Whether this task is marked as urgent

    // Constructor: called when creating a new TodoItem
    public TodoItem(String text, boolean urgent) {
        this.text = text;
        this.urgent = urgent;
    }

    // Returns the task description
    public String getText() {
        return text;
    }

    // Returns true if the task is urgent
    public boolean isUrgent() {
        return urgent;
    }
}