package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes.dex */
public class zzyu implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public final Api<?> zzaHI;
    private final boolean zzaLY;
    private zzyv zzaLZ;

    public zzyu(Api<?> api, boolean z) {
        this.zzaHI = api;
        this.zzaLY = z;
    }

    private void zzxx() {
        com.google.android.gms.common.internal.zzac.zzb(this.zzaLZ, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle bundle) {
        zzxx();
        this.zzaLZ.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult) {
        zzxx();
        this.zzaLZ.zza(connectionResult, this.zzaHI, this.zzaLY);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        zzxx();
        this.zzaLZ.onConnectionSuspended(i);
    }

    public void zza(zzyv zzyvVar) {
        this.zzaLZ = zzyvVar;
    }
}
