package com.google.api;

/**
 * Proxy for GoogleSpeech2TextAPI.
 *
 * PROXY PATTERN:
 * This proxy controls access to the real GoogleSpeech2TextAPI object.
 * It exposes ONLY the methods that the application actually needs,
 * hiding all other methods from the rest of the system.
 *
 * The real API has extra methods (getResultList, recognitionAudio,
 * setRecognitionConfigParameters) that we do NOT want to expose.
 */
public class GoogleSpeech2TextProxy {

    // Reference to the real (heavyweight) API object — only created when needed.
    private final GoogleSpeech2TextAPI realApi;

    public GoogleSpeech2TextProxy() {
        // The proxy creates the real object internally.
        this.realApi = new GoogleSpeech2TextAPI();
    }

    // --- Exposed methods (subset of the real API) ---

    public String instantiateClient() {
        return realApi.instantiateClient();
    }

    public String fileToMemory(String fileName) {
        return realApi.fileToMemory(fileName);
    }

    public String buildSyncRecognizeRequestConfig() {
        return realApi.buildSyncRecognizeRequestConfig();
    }

    public String buildSyncRecognizeRequestAudio() {
        return realApi.buildSyncRecognizeRequestAudio();
    }

    public void performSpeechRecognition(String config, String audio) {
        realApi.performSpeechRecognition(config, audio);
    }

    public String getFirstTranscriptAlternative() {
        return realApi.getFirstTranscriptAlternative();
    }
}
