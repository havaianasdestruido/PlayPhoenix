package com.google.android.music.download.keepon;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.IDownloadProgressListener;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.keepon.IKeeponCallbackManager;
import com.google.android.music.log.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class KeeponCallbackManagerImpl extends IKeeponCallbackManager.Stub {
    final RemoteCallbackList<IDownloadProgressListener> mProgressListeners = new RemoteCallbackList<>();
    private final KeeponSchedulingService mService;

    public KeeponCallbackManagerImpl(KeeponSchedulingService service) {
        this.mService = service;
    }

    @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
    public boolean addDownloadProgressListener(ContentIdentifier songId, IDownloadProgressListener listener) throws RemoteException {
        if (listener != null) {
            return this.mProgressListeners.register(listener);
        }
        return false;
    }

    @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
    public void removeDownloadProgressListener(IDownloadProgressListener listener) throws RemoteException {
        if (listener != null) {
            this.mProgressListeners.unregister(listener);
        }
    }

    public void notifyListeners(TrackDownloadProgress progress) {
        int beginBroadcast = this.mProgressListeners.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            try {
                try {
                    this.mProgressListeners.getBroadcastItem(i).onDownloadProgress(progress);
                } catch (RemoteException e) {
                    Log.e("KeeponCallback", "Failed to call the download progress", e);
                }
            } finally {
                this.mProgressListeners.finishBroadcast();
            }
        }
    }

    @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
    public void startDownloads(boolean userInitiated) {
        this.mService.startDownloadsInternal(userInitiated);
    }
}
