package com.algonquin.loggy;

import com.aws.api.AWSTranscribeProxy;

/**
 * Adapter for the AWS Transcribe service.
 *
 * ADAPTER PATTERN:
 * Adapts AWSTranscribeProxy to the ClosedCaptioningAdapter interface.
 * The internal workflow (client create, stream, transcribe, close)
 * is hidden behind the single transcribe() method.
 */
public class CCAWSAdapter implements ClosedCaptioningAdapter {

    // Uses the proxy, not the raw API directly.
    private final AWSTranscribeProxy proxy;

    public CCAWSAdapter() {
        this.proxy = new AWSTranscribeProxy();
    }

    @Override
    public String transcribe(String fileName, Long fileSize) throws InterruptedException {
        System.out.println("Closed captioning " + fileName + " will take " + fileSize + " milliseconds... [AWS]");
        // Simulate the delay.
        Thread.sleep(fileSize);

        // Internally uses the multi-step AWS API workflow.
        String client    = proxy.clientCreate();
        String stream    = proxy.getStreamFromFile(fileName);
        proxy.startStreamTranscription(client, stream);
        String transcript = proxy.getResult();
        proxy.clientClose(client);

        System.out.println(transcript + " processed using CCAWSAdapter");
        return transcript;
    }
}
