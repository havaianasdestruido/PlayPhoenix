package com.google.android.music.download.artwork;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.android.music.Factory;
import com.google.android.music.download.artwork.ArtDownloader;
import com.google.android.music.lifecycle.LifecycleLoggedService;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.WeakReferenceHandler;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ArtDownloadService extends LifecycleLoggedService {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private ArtDownloader mArtDownloader;
    private final Messenger mIncomingMessenger = new Messenger(new IncomingMessengerHandler(this));
    private final List<Messenger> mClients = Collections.synchronizedList(new ArrayList());
    private final ArtDownloader.OnArtDownloadedListener mListener = new ArtDownloader.OnArtDownloadedListener() { // from class: com.google.android.music.download.artwork.ArtDownloadService.1
        @Override // com.google.android.music.download.artwork.ArtDownloader.OnArtDownloadedListener
        public void onArtDownloaded(String remoteUrl, int fulfilledSize) {
            ArtDownloadService.this.notifyClients(remoteUrl, 2, fulfilledSize);
        }

        @Override // com.google.android.music.download.artwork.ArtDownloader.OnArtDownloadedListener
        public void onArtDownloadFailed(String remoteUrl, int fulfilledSize) {
            ArtDownloadService.this.notifyClients(remoteUrl, 4, fulfilledSize);
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mIncomingMessenger.getBinder();
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        ArtDownloader artDownloader = Factory.getArtDownloader(this);
        this.mArtDownloader = artDownloader;
        artDownloader.registerListener(this.mListener);
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mClients.clear();
        this.mArtDownloader.unregisterListener(this.mListener);
        this.mArtDownloader = null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        throw new UnsupportedOperationException();
    }

    /* loaded from: classes.dex */
    private static class IncomingMessengerHandler extends WeakReferenceHandler<ArtDownloadService> {
        IncomingMessengerHandler(ArtDownloadService service) {
            super(service);
        }

        @Override // com.google.android.music.utils.WeakReferenceHandler
        public void handleMessage(Message msg, ArtDownloadService service) {
            int i = msg.what;
            if (i == 0) {
                service.mClients.add(msg.replyTo);
            } else if (i == 1) {
                service.mClients.remove(msg.replyTo);
            } else {
                int i2 = msg.what;
                String valueOf = String.valueOf(msg.obj);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("got what=");
                sb.append(i2);
                sb.append(" ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyClients(String remoteLocation, int msgWhat, int fulfilledSize) {
        ArrayList arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putString("remoteUrl", remoteLocation);
        bundle.putInt("requestedSize", fulfilledSize);
        synchronized (this.mClients) {
            if (LOGV) {
                Log.v("ArtDownloadService", String.format("sending notifyClients with what=%d to %d clients", Integer.valueOf(msgWhat), Integer.valueOf(this.mClients.size())));
            }
            for (Messenger messenger : this.mClients) {
                try {
                    messenger.send(Message.obtain(null, msgWhat, bundle));
                } catch (RemoteException e) {
                    arrayList.add(messenger);
                }
            }
            this.mClients.removeAll(arrayList);
        }
    }

    @Override // android.app.Service
    protected void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        super.dump(fd, writer, args);
        writer.println("ArtDownloadService:");
        this.mArtDownloader.dump(writer);
    }
}
