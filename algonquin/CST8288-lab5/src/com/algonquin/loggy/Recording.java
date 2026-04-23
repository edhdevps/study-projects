package com.algonquin.loggy;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents a media recording in the Loggy system.
 *
 * OBSERVER PATTERN — Observable Subject:
 * Recording maintains a list of observers (CCObserver).
 * When setCcFileMock() is called (i.e. the transcript is ready),
 * it notifies all registered observers automatically.
 */
public class Recording {

    private UUID uuid;
    private String fileName;
    private Long fileSize;
    private String mediaFileMock;
    private String ccFileMock;

    // Observer pattern: list of observers watching this recording.
    private final List<CCObserver> observers = new ArrayList<>();

    // ---------------------------------------------------------------
    // Observer pattern methods
    // ---------------------------------------------------------------

    /** Registers an observer to be notified on updates. */
    public void addObserver(CCObserver observer) {
        observers.add(observer);
    }

    /** Removes a previously registered observer. */
    public void removeObserver(CCObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers that this recording was updated.
     * Called internally whenever the transcript is set.
     */
    private void notifyObservers() {
        for (CCObserver observer : observers) {
            observer.onRecordingUpdated(this);
        }
    }

    // ---------------------------------------------------------------
    // Getters and Setters
    // ---------------------------------------------------------------

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getMediaFileMock() {
        return mediaFileMock;
    }

    public void setMediaFileMock(String mediaFileMock) {
        this.mediaFileMock = mediaFileMock;
    }

    public String getCcFileMock() {
        return ccFileMock;
    }

    /**
     * Sets the transcript result and notifies all observers.
     * The notification is the trigger defined by the Observer pattern.
     */
    public void setCcFileMock(String ccFileMock) {
        this.ccFileMock = ccFileMock;
        // Trigger: notify all observers when the transcript is ready.
        notifyObservers();
    }

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------

    public Recording(UUID uuid, String fileName, Long fileSize) {
        super();
        this.uuid          = uuid;
        this.fileName      = fileName;
        this.fileSize      = fileSize;
        this.mediaFileMock = fileName;
    }
}
