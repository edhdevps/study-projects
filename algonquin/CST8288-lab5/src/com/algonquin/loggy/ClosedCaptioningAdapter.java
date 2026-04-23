package com.algonquin.loggy;

/**
 * Target interface for the Adapter pattern.
 *
 * ADAPTER PATTERN:
 * Both CCGoogleAdapter and CCAWSAdapter implement this interface,
 * which means CCWorker can call the SAME method (transcribe) regardless
 * of which service (Google or AWS) is being used under the hood.
 *
 * This decouples CCWorker from the specific API implementations.
 */
public interface ClosedCaptioningAdapter {

    /**
     * Triggers the closed-captioning process for the given audio file.
     *
     * @param fileName  the name of the audio/video file to transcribe
     * @param fileSize  used to simulate processing delay (milliseconds)
     * @return          the resulting transcript string
     * @throws InterruptedException if the simulated delay is interrupted
     */
    String transcribe(String fileName, Long fileSize) throws InterruptedException;
}
