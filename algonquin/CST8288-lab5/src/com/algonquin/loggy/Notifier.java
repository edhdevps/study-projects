package com.algonquin.loggy;

/**
 * Concrete Observer — simulates an external Event Logging System.
 *
 * OBSERVER PATTERN:
 * Notifier is notified automatically by Recording (the Subject)
 * whenever a transcript is assigned. This simulates sending events
 * to an Analytics or Live Monitoring system via console output.
 */
public class Notifier implements CCObserver {

    @Override
    public void onRecordingUpdated(Recording recording) {
        // Prints a notification with details from the updated recording.
        System.out.println("[NOTIFIER EVENT] Recording updated:"
                + " | File: "        + recording.getFileName()
                + " | Size: "        + recording.getFileSize() + " bytes"
                + " | Transcript: "  + recording.getCcFileMock());
    }
}
