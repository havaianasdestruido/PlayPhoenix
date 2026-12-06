package com.google.android.exoplayer.extractor;

import java.io.IOException;

/* loaded from: classes.dex */
public interface ExtractorInput {
    void advancePeekPosition(int length) throws IOException, InterruptedException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] target, int offset, int length) throws IOException, InterruptedException;

    boolean peekFully(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException, InterruptedException;

    int read(byte[] target, int offset, int length) throws IOException, InterruptedException;

    void readFully(byte[] target, int offset, int length) throws IOException, InterruptedException;

    boolean readFully(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException, InterruptedException;

    void resetPeekPosition();

    int skip(int length) throws IOException, InterruptedException;

    void skipFully(int length) throws IOException, InterruptedException;
}
