package com.google.android.music.art;

import android.os.Handler;
import android.os.ParcelFileDescriptor;

/* loaded from: classes.dex */
interface ArtLoader {

    /* loaded from: classes.dex */
    public enum DownloadMode {
        NO_DOWNLOAD,
        START_DOWNLOAD_IF_MISSING,
        DOWNLOAD_AND_WAIT
    }

    /* loaded from: classes.dex */
    public interface Listener {
        void onFailed(String remoteArtUrl);

        void onSuccess(String remoteArtUrl, ParcelFileDescriptor pfd, int requestedSize);
    }

    void getArtFileDescriptorAsync(String remoteArtUrl, DownloadMode mode, int requestedSize, Listener listener, Handler listenerHandler);

    ParcelFileDescriptor getArtFileDescriptorSync(String remoteArtUrl, DownloadMode mode, int requestedSize) throws InterruptedException;
}
