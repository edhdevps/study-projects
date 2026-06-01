package com.cst2335_041217885.nasaimageoftheday;

/**
 * Model class representing a NASA Image of the Day entry.
 * Stores the data retrieved from the NASA APOD API and saved to the database.
 */
public class NasaImage {

    /** Database row ID */
    private long id;

    /** Title of the NASA image */
    private String title;

    /** Date of the image in format YYYY-MM-DD */
    private String date;

    /** Standard resolution image URL */
    private String url;

    /** High definition image URL */
    private String hdUrl;

    /**
     * Constructor for creating a NasaImage object.
     *
     * @param title  Title of the image
     * @param date   Date of the image
     * @param url    Standard URL of the image
     * @param hdUrl  HD URL of the image
     */
    public NasaImage(String title, String date, String url, String hdUrl) {
        this.title = title;
        this.date = date;
        this.url = url;
        this.hdUrl = hdUrl;
    }

    /** @return database row ID */
    public long getId() { return id; }

    /** @param id database row ID to set */
    public void setId(long id) { this.id = id; }

    /** @return title of the image */
    public String getTitle() { return title; }

    /** @return date of the image */
    public String getDate() { return date; }

    /** @return standard resolution URL */
    public String getUrl() { return url; }

    /** @return high definition URL */
    public String getHdUrl() { return hdUrl; }

    /**
     * Returns a string representation used by the ListView adapter.
     *
     * @return title of the image
     */
    @Override
    public String toString() { return title; }
}