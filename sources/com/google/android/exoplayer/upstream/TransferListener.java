package com.google.android.exoplayer.upstream;

/* loaded from: classes.dex */
public interface TransferListener {
    void onBytesTransferred(int bytesTransferred);

    void onTransferEnd();

    void onTransferStart();
}
