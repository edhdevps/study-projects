package com.cst2335_041217885.nasaimageoftheday;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/**
 * Database helper class for managing NASA image favourites.
 * Handles creation, upgrade, insert, query and delete operations
 * on the local SQLite database.
 */
public class NasaImageDatabaseHelper extends SQLiteOpenHelper {

    /** Database file name */
    private static final String DATABASE_NAME = "nasa_images.db";

    /** Database version — increment when schema changes */
    private static final int DATABASE_VERSION = 1;

    /** Table name */
    public static final String TABLE_NAME = "favourites";

    /** Column names */
    public static final String COLUMN_ID    = "_id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_DATE  = "date";
    public static final String COLUMN_URL   = "url";
    public static final String COLUMN_HDURL = "hdurl";

    /** SQL statement to create the favourites table */
    private static final String SQL_CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID    + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_TITLE + " TEXT NOT NULL, " +
                    COLUMN_DATE  + " TEXT NOT NULL, " +
                    COLUMN_URL   + " TEXT NOT NULL, " +
                    COLUMN_HDURL + " TEXT NOT NULL" +
                    ")";

    /**
     * Constructor.
     *
     * @param context Application context
     */
    public NasaImageDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create the table when the database is first created
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop and recreate on upgrade
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    /**
     * Inserts a new NasaImage into the favourites table.
     *
     * @param image The NasaImage object to save
     * @return The row ID of the newly inserted row, or -1 on error
     */
    public long insertImage(NasaImage image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, image.getTitle());
        values.put(COLUMN_DATE,  image.getDate());
        values.put(COLUMN_URL,   image.getUrl());
        values.put(COLUMN_HDURL, image.getHdUrl());
        return db.insert(TABLE_NAME, null, values);
    }

    /**
     * Retrieves all saved images from the favourites table.
     *
     * @return List of NasaImage objects ordered by date descending
     */
    public List<NasaImage> getAllImages() {
        List<NasaImage> images = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_NAME,
                null, null, null, null, null,
                COLUMN_DATE + " DESC"
        );
        if (cursor != null && cursor.moveToFirst()) {
            do {
                NasaImage image = new NasaImage(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_URL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HDURL))
                );
                image.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                images.add(image);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return images;
    }

    /**
     * Checks if an image for a given date already exists in the database.
     *
     * @param date The date string to check
     * @return true if the date already exists, false otherwise
     */
    public boolean imageExistsForDate(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_NAME,
                new String[]{COLUMN_ID},
                COLUMN_DATE + " = ?",
                new String[]{date},
                null, null, null
        );
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    /**
     * Deletes an image from the favourites table by its row ID.
     *
     * @param id The row ID of the image to delete
     * @return Number of rows affected
     */
    public int deleteImage(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
}