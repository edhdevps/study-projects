package com.algonquin.loggy;

/**
 * Observer interface for the Observer pattern.
 *
 * OBSERVER PATTERN:
 * Any class that wants to be notified when a Recording is updated
 * must implement this interface.
 */
public interface CCObserver {

    /**
     * Called by the Observable (Recording) when a transcript is set.
     *
     * @param recording the Recording object that was updated
     */
    void onRecordingUpdated(Recording recording);
}
