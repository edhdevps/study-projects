package com.algonquin.loggy;

import com.aws.api.AWSTranscribeProxy;
import com.google.api.GoogleSpeech2TextProxy;

/**
 * Runnable worker that handles the closed-captioning process for a Recording.
 *
 * Changes in this lab:
 * - Local methods now use the PROXIES instead of the raw APIs directly. (Proxy pattern)
 * - Two adapter methods trigger CC via the common ClosedCaptioningAdapter interface. (Adapter pattern)
 */
public class CCWorker implements Runnable {

    private final Recording recording;

    public CCWorker(Recording recording) {
        this.recording = recording;
    }

    @Override
    public void run() {
        System.out.println(
                Thread.currentThread().getName()
                + " (Start closed captioning) recording = "
                + recording.getFileName());

        // Trigger CC using the local methods (now using Proxies internally).
        triggerGoogleClosedCaptioning();
        triggerAWSClosedCaptioning();

        // Trigger CC using the adapter methods (Adapter pattern).
        triggerClosedCaptioningViaAdapter(new CCGoogleAdapter());
        triggerClosedCaptioningViaAdapter(new CCAWSAdapter());

        System.out.println(Thread.currentThread().getName() + " (End closed captioning)");
    }

    // ---------------------------------------------------------------
    // LOCAL METHODS — now use PROXIES instead of raw APIs (Proxy pattern)
    // ---------------------------------------------------------------

    private void triggerGoogleClosedCaptioning() {
        String rawFile  = recording.getMediaFileMock();
        Long fileSize   = recording.getFileSize();

        // Using the Proxy, not GoogleSpeech2TextAPI directly.
        GoogleSpeech2TextProxy proxy = new GoogleSpeech2TextProxy();
        String ccFile = "";

        System.out.println("Closed captioning " + rawFile + " will take " + fileSize + " milliseconds...");
        try {
            Thread.sleep(fileSize);

            String speechClient = proxy.instantiateClient();
            String audioBytes   = proxy.fileToMemory(rawFile);
            String config       = proxy.buildSyncRecognizeRequestConfig();
            String audio        = proxy.buildSyncRecognizeRequestAudio();
            proxy.performSpeechRecognition(config, audio);
            ccFile              = proxy.getFirstTranscriptAlternative();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        recording.setCcFileMock(ccFile);
        System.out.println(ccFile + " processed using GoogleSpeech2TextProxy (local method)");
    }

    private void triggerAWSClosedCaptioning() {
        String rawFile  = recording.getMediaFileMock();
        Long fileSize   = recording.getFileSize();

        // Using the Proxy, not AWSTranscribeAPI directly.
        AWSTranscribeProxy proxy = new AWSTranscribeProxy();
        String ccFile = "";

        System.out.println("Closed captioning " + rawFile + " will take " + fileSize + " milliseconds...");
        try {
            Thread.sleep(fileSize);

            String client = proxy.clientCreate();
            String stream = proxy.getStreamFromFile(rawFile);
            proxy.startStreamTranscription(client, stream);
            ccFile        = proxy.getResult();
            proxy.clientClose(client);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        recording.setCcFileMock(ccFile);
        System.out.println(ccFile + " processed using AWSTranscribeProxy (local method)");
    }

    // ---------------------------------------------------------------
    // ADAPTER METHOD — uses the common ClosedCaptioningAdapter interface
    // ---------------------------------------------------------------

    /**
     * Triggers closed captioning via the adapter interface.
     * CCWorker does not know whether it is calling Google or AWS —
     * it only calls transcribe(). That is the power of the Adapter pattern.
     */
    private void triggerClosedCaptioningViaAdapter(ClosedCaptioningAdapter adapter) {
        try {
            String transcript = adapter.transcribe(
                    recording.getMediaFileMock(),
                    recording.getFileSize());
            recording.setCcFileMock(transcript);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
