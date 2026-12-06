package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;

/* loaded from: classes.dex */
public final class zzq implements ChannelApi {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zza implements ChannelApi.OpenChannelResult {
        private final Channel dq;
        private final Status zzaiT;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(Status status, Channel channel) {
            this.zzaiT = (Status) com.google.android.gms.common.internal.zzac.zzC(status);
            this.dq = channel;
        }

        @Override // com.google.android.gms.wearable.ChannelApi.OpenChannelResult
        public Channel getChannel() {
            return this.dq;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzaiT;
        }
    }

    @Override // com.google.android.gms.wearable.ChannelApi
    public PendingResult<ChannelApi.OpenChannelResult> openChannel(GoogleApiClient googleApiClient, final String str, final String str2) {
        com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "client is null");
        com.google.android.gms.common.internal.zzac.zzb(str, "nodeId is null");
        com.google.android.gms.common.internal.zzac.zzb(str2, "path is null");
        return googleApiClient.zza((GoogleApiClient) new zzm<ChannelApi.OpenChannelResult>(this, googleApiClient) { // from class: com.google.android.gms.wearable.internal.zzq.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzcv zzcvVar) throws RemoteException {
                zzcvVar.zzh(this, str, str2);
            }

            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzfs */
            public ChannelApi.OpenChannelResult zzb(Status status) {
                return new zza(status, null);
            }
        });
    }
}
