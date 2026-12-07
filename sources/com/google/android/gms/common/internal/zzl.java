package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.common.internal.zzm;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzl<T extends IInterface> extends zzf<T> implements Api.zze, zzm.zza {
    private final com.google.android.gms.common.internal.zzg zzaMp;
    private final Account zzagc;
    private final Set<Scope> zzamH;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzl(Context context, Looper looper, int i, com.google.android.gms.common.internal.zzg zzgVar) {
        this(context, looper, zzn.zzbb(context), GoogleApiAvailability.getInstance(), i, zzgVar, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzl(Context context, Looper looper, int i, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, zzn.zzbb(context), GoogleApiAvailability.getInstance(), i, zzgVar, (GoogleApiClient.ConnectionCallbacks) zzac.zzC(connectionCallbacks), (GoogleApiClient.OnConnectionFailedListener) zzac.zzC(onConnectionFailedListener));
    }

    protected zzl(Context context, Looper looper, zzn zznVar, GoogleApiAvailability googleApiAvailability, int i, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, zznVar, googleApiAvailability, i, wrapConnectionCallbacks(connectionCallbacks), wrapConnectionFailedListener(onConnectionFailedListener), zzgVar.zzzJ());
        this.zzaMp = zzgVar;
        this.zzagc = zzgVar.getAccount();
        this.zzamH = zzb(zzgVar.zzzG());
    }

    private static zzf.zzb wrapConnectionCallbacks(final GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        if (connectionCallbacks == null) {
            return null;
        }
        return new zzf.zzb() { // from class: com.google.android.gms.common.internal.zzl.1
            @Override // com.google.android.gms.common.internal.zzf.zzb
            public void onConnected(Bundle bundle) {
                connectionCallbacks.onConnected(bundle);
            }

            @Override // com.google.android.gms.common.internal.zzf.zzb
            public void onConnectionSuspended(int i) {
                connectionCallbacks.onConnectionSuspended(i);
            }
        };
    }

    private static zzf.zzc wrapConnectionFailedListener(final GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        if (onConnectionFailedListener == null) {
            return null;
        }
        return new zzf.zzc() { // from class: com.google.android.gms.common.internal.zzl.2
            @Override // com.google.android.gms.common.internal.zzf.zzc
            public void onConnectionFailed(ConnectionResult connectionResult) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        };
    }

    private Set<Scope> zzb(Set<Scope> set) {
        Set<Scope> zzc = zzc(set);
        for (Scope scope : zzc) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return zzc;
    }

    @Override // com.google.android.gms.common.internal.zzf
    public final Account getAccount() {
        return this.zzagc;
    }

    protected Set<Scope> zzc(Set<Scope> set) {
        return set;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final com.google.android.gms.common.internal.zzg zzzQ() {
        return this.zzaMp;
    }

    @Override // com.google.android.gms.common.internal.zzf
    public com.google.android.gms.common.zzc[] zzzt() {
        return new com.google.android.gms.common.zzc[0];
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected final Set<Scope> zzzy() {
        return this.zzamH;
    }
}
