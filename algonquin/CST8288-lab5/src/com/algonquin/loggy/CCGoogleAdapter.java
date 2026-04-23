package com.algonquin.loggy;

import com.google.api.GoogleSpeech2TextProxy;

/**
 * Adapter for the Google Speech-to-Text service.
 *
 * ADAPTER PATTERN:
 * Adapts GoogleSpeech2TextProxy to the ClosedCaptioningAdapter interface.
 * CCWorker only calls transcribe() — it does not need to know the
 * internal steps required by the Google API.
 */
public class CCGoogleAdapter implements ClosedCaptioningAdapter {

    // The proxy (not the real API) is used here — Proxy + Adapter working together.
    private final GoogleSpeech2TextProxy proxy;

    public CCGoogleAdapter() {
        this.proxy = new GoogleSpeech2TextProxy();
    }

    @Override
    public String transcribe(String fileName, Long fileSize) throws InterruptedException {
        System.out.println("Closed captioning " + fileName + " will take " + fileSize + " milliseconds... [Google]");
        // Simulate the delay.
        Thread.sleep(fileSize);

        // Internally uses the multi-step Google API workflow.
        String speechClient = proxy.instantiateClient();
        String audioBytes   = proxy.fileToMemory(fileName);
        String config       = proxy.buildSyncRecognizeRequestConfig();
        String audio        = proxy.buildSyncRecognizeRequestAudio();
        proxy.performSpeechRecognition(config, audio);
        String transcript   = proxy.getFirstTranscriptAlternative();

        System.out.println(transcript + " processed using CCGoogleAdapter");
        return transcript;
    }
}
