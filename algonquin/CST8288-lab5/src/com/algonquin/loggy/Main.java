package com.algonquin.loggy;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

/**
 * Entry point for the Loggy application.
 *
 * Changes in this lab:
 * - Each Recording gets a Notifier registered as an observer. (Observer pattern)
 *   The Notifier will be called automatically when the transcript is set.
 */
public class Main {

    public static void main(String[] args) {

        int maxmockups = 1; // Number of mock recordings to generate.

        List<Recording> recordings = new LinkedList<Recording>();

        // Create mock-up recordings and attach a Notifier to each one.
        for (int i = 0; i < maxmockups; i++) {
            String fileName = "recording-" + i + ".mp4";
            Long fileSize   = (long) (Math.random() * (1024L - 1L));

            Recording recording = new Recording(UUID.randomUUID(), fileName, fileSize);

            // Observer pattern: register a Notifier on each recording.
            // From now on, every call to recording.setCcFileMock() will
            // automatically trigger Notifier.onRecordingUpdated().
            recording.addObserver(new Notifier());

            recordings.add(recording);
        }

        // Enqueue recordings for closed captioning.
        CCSpooler spooler = new CCSpooler();
        recordings.forEach(spooler::enqueue);
        spooler.shutdown();
    }
}
