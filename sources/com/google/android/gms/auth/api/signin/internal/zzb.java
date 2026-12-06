package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.support.v4.content.AsyncTaskLoader;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzaah;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class zzb extends AsyncTaskLoader<Void> implements zzaah {
    private Semaphore zzamL;
    private Set<GoogleApiClient> zzamM;

    public zzb(Context context, Set<GoogleApiClient> set) {
        super(context);
        this.zzamL = new Semaphore(0);
        this.zzamM = set;
    }

    @Override // android.support.v4.content.Loader
    protected void onStartLoading() {
        this.zzamL.drainPermits();
        forceLoad();
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    /* renamed from: zzqN */
    public Void loadInBackground() {
        int i = 0;
        for (GoogleApiClient googleApiClient : this.zzamM) {
            if (googleApiClient.zza(this)) {
                i++;
            }
        }
        try {
            this.zzamL.tryAcquire(i, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzaah
    public void zzqO() {
        this.zzamL.release();
    }
}
