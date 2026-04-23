package com.aws.api;

/**
 * Proxy for AWSTranscribeAPI.
 *
 * PROXY PATTERN:
 * Controls access to AWSTranscribeAPI, exposing only the methods
 * required for the closed-captioning workflow.
 */
public class AWSTranscribeProxy {

    // Reference to the real AWS API object.
    private final AWSTranscribeAPI realApi;

    public AWSTranscribeProxy() {
        this.realApi = new AWSTranscribeAPI();
    }

    // --- Exposed methods (subset of the real API) ---

    public String clientCreate() {
        return realApi.clientCreate();
    }

    public String getStreamFromFile(String audioFileName) {
        return realApi.getStreamFromFile(audioFileName);
    }

    public void startStreamTranscription(String client, String stream) {
        realApi.startStreamTranscription(client, stream);
    }

    public String getResult() {
        return realApi.getResult();
    }

    public void clientClose(String client) {
        realApi.clientClose(client);
    }
}
