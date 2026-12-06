package com.google.android.music.firebase.appindex;

import android.content.Intent;
import android.support.v4.app.JobIntentService;
import com.google.android.music.Factory;
import com.google.android.music.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class FirebaseJobService extends JobIntentService {
    AppIndex appIndex;
    private final AtomicBoolean syncRunning = new AtomicBoolean(false);

    @Override // android.support.v4.app.JobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        injectDependencies();
    }

    private void injectDependencies() {
        if (this.appIndex == null) {
            this.appIndex = Factory.getAppIndex(this);
        }
    }

    @Override // android.support.v4.app.JobIntentService
    protected void onHandleWork(Intent intent) {
        if ("com.google.firebase.appindexing.UPDATE_INDEX".equals(intent.getAction())) {
            if (!this.syncRunning.compareAndSet(false, true)) {
                Log.w("FirebaseJobService", "Full reindex already running.");
                return;
            }
            Log.d("FirebaseJobService", "Full index update.");
            try {
                this.appIndex.clear();
                this.appIndex.await();
                this.appIndex.indexAllTracks();
                this.appIndex.indexAllPlaylists();
                this.appIndex.await();
            } finally {
                this.syncRunning.set(false);
                Log.d("FirebaseJobService", "Full index finished.");
            }
        }
    }
}
