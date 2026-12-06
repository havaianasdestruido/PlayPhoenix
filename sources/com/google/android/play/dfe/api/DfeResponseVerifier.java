package com.google.android.play.dfe.api;

/* loaded from: classes2.dex */
public interface DfeResponseVerifier {

    /* loaded from: classes2.dex */
    public static class DfeResponseVerifierException extends Exception {
    }

    String getSignatureRequest() throws DfeResponseVerifierException;

    void verify(byte[] response, String responseSignature) throws DfeResponseVerifierException;
}
