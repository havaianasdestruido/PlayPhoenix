package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzw;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.internal.zzb;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class zzu extends com.google.android.gms.common.internal.safeparcel.zza implements Channel {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    private final String ct;
    private final String mPath;
    private final String zzakW;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zza implements Channel.GetInputStreamResult {
        private final Status zzaiT;
        private final InputStream zzatK;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(Status status, InputStream inputStream) {
            this.zzaiT = (Status) com.google.android.gms.common.internal.zzac.zzC(status);
            this.zzatK = inputStream;
        }

        @Override // com.google.android.gms.wearable.Channel.GetInputStreamResult
        public InputStream getInputStream() {
            return this.zzatK;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzaiT;
        }

        @Override // com.google.android.gms.common.api.Releasable
        public void release() {
            InputStream inputStream = this.zzatK;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zzb implements Channel.GetOutputStreamResult {
        private final Status zzaiT;
        private final OutputStream zzavR;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zzb(Status status, OutputStream outputStream) {
            this.zzaiT = (Status) com.google.android.gms.common.internal.zzac.zzC(status);
            this.zzavR = outputStream;
        }

        @Override // com.google.android.gms.wearable.Channel.GetOutputStreamResult
        public OutputStream getOutputStream() {
            return this.zzavR;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzaiT;
        }

        @Override // com.google.android.gms.common.api.Releasable
        public void release() {
            OutputStream outputStream = this.zzavR;
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public zzu(String str, String str2, String str3) {
        this.zzakW = (String) com.google.android.gms.common.internal.zzac.zzC(str);
        this.ct = (String) com.google.android.gms.common.internal.zzac.zzC(str2);
        this.mPath = (String) com.google.android.gms.common.internal.zzac.zzC(str3);
    }

    private static com.google.android.gms.wearable.internal.zzb.zza<ChannelApi.ChannelListener> zza(final String str, final IntentFilter[] intentFilterArr) {
        return new com.google.android.gms.wearable.internal.zzb.zza<ChannelApi.ChannelListener>() { // from class: com.google.android.gms.wearable.internal.zzu.7
            /* renamed from: zza  reason: avoid collision after fix types in other method */
            public void zza2(zzcv zzcvVar, zzyr.zzb<Status> zzbVar, ChannelApi.ChannelListener channelListener, zzzw<ChannelApi.ChannelListener> zzzwVar) throws RemoteException {
                zzcvVar.zza(zzbVar, channelListener, zzzwVar, str, intentFilterArr);
            }

            @Override // com.google.android.gms.wearable.internal.zzb.zza
            public /* bridge */ /* synthetic */ void zza(zzcv zzcvVar, zzyr.zzb zzbVar, ChannelApi.ChannelListener channelListener, zzzw<ChannelApi.ChannelListener> zzzwVar) throws RemoteException {
                zza2(zzcvVar, (zzyr.zzb<Status>) zzbVar, channelListener, zzzwVar);
            }
        };
    }

    @Override // com.google.android.gms.wearable.Channel
    public PendingResult<Status> addListener(GoogleApiClient googleApiClient, ChannelApi.ChannelListener channelListener) {
        return com.google.android.gms.wearable.internal.zzb.zza(googleApiClient, zza(this.zzakW, new IntentFilter[]{zzct.zzlb("com.google.android.gms.wearable.CHANNEL_EVENT")}), channelListener);
    }

    @Override // com.google.android.gms.wearable.Channel
    public PendingResult<Status> close(GoogleApiClient googleApiClient) {
        return googleApiClient.zza((GoogleApiClient) new zzm<Status>(googleApiClient) { // from class: com.google.android.gms.wearable.internal.zzu.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzcv zzcvVar) throws RemoteException {
                zzcvVar.zzI(this, zzu.this.zzakW);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzd */
            public Status zzb(Status status) {
                return status;
            }
        });
    }

    @Override // com.google.android.gms.wearable.Channel
    public PendingResult<Status> close(GoogleApiClient googleApiClient, final int i) {
        return googleApiClient.zza((GoogleApiClient) new zzm<Status>(googleApiClient) { // from class: com.google.android.gms.wearable.internal.zzu.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzcv zzcvVar) throws RemoteException {
                zzcvVar.zzj(this, zzu.this.zzakW, i);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzd */
            public Status zzb(Status status) {
                return status;
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzu) {
            zzu zzuVar = (zzu) obj;
            return this.zzakW.equals(zzuVar.zzakW) && com.google.android.gms.common.internal.zzaa.equal(zzuVar.ct, this.ct) && com.google.android.gms.common.internal.zzaa.equal(zzuVar.mPath, this.mPath);
        }
        return false;
    }

    @Override // com.google.android.gms.wearable.Channel
    public PendingResult<Channel.GetInputStreamResult> getInputStream(GoogleApiClient googleApiClient) {
        return googleApiClient.zza((GoogleApiClient) new zzm<Channel.GetInputStreamResult>(googleApiClient) { // from class: com.google.android.gms.wearable.internal.zzu.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzcv zzcvVar) throws RemoteException {
                zzcvVar.zzJ(this, zzu.this.zzakW);
            }

            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzft */
            public Channel.GetInputStreamResult zzb(Status status) {
                return new zza(status, null);
            }
        });
    }

    @Override // com.google.android.gms.wearable.Channel
    public String getNodeId() {
        return this.ct;
    }

    @Override // com.google.android.gms.wearable.Channel
    public PendingResult<Channel.GetOutputStreamResult> getOutputStream(GoogleApiClient googleApiClient) {
        return googleApiClient.zza((GoogleApiClient) new zzm<Channel.GetOutputStreamResult>(googleApiClient) { // from class: com.google.android.gms.wearable.internal.zzu.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzcv zzcvVar) throws RemoteException {
                zzcvVar.zzK(this, zzu.this.zzakW);
            }

            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzfu */
            public Channel.GetOutputStreamResult zzb(Status status) {
                return new zzb(status, null);
            }
        });
    }

    @Override // com.google.android.gms.wearable.Channel
    public String getPath() {
        return this.mPath;
    }

    public String getToken() {
        return this.zzakW;
    }

    public int hashCode() {
        return this.zzakW.hashCode();
    }

    public String toString() {
        String str = this.zzakW;
        String str2 = this.ct;
        String str3 = this.mPath;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("ChannelImpl{, token='");
        sb.append(str);
        sb.append("'");
        sb.append(", nodeId='");
        sb.append(str2);
        sb.append("'");
        sb.append(", path='");
        sb.append(str3);
        sb.append("'");
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzv.zza(this, parcel, i);
    }
}
