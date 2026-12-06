package com.google.android.gms.wearable.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzw;
import com.google.android.gms.wearable.AmsApi;
import com.google.android.gms.wearable.AncsApi;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.NodeApi;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.internal.zzbw;
import com.google.android.gms.wearable.internal.zzcu;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public class zzcv extends com.google.android.gms.common.internal.zzl<zzbw> {
    private final zzbx<NodeApi.NodeListener> eA;
    private final zzbx<NodeApi.ConnectedNodesListener> eB;
    private final zzbx<CapabilityApi.CapabilityListener> eC;
    private final zzcx eD;
    private final zzbx<AncsApi.AncsListener> ev;
    private final zzbx<AmsApi.AmsListener> ew;
    private final zzbx<ChannelApi.ChannelListener> ex;
    private final zzbx<DataApi.DataListener> ey;
    private final zzbx<MessageApi.MessageListener> ez;
    private final ExecutorService zzbOA;

    public zzcv(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, com.google.android.gms.common.internal.zzg zzgVar) {
        this(context, looper, connectionCallbacks, onConnectionFailedListener, zzgVar, Executors.newCachedThreadPool(), zzcx.zzct(context));
    }

    zzcv(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, com.google.android.gms.common.internal.zzg zzgVar, ExecutorService executorService, zzcx zzcxVar) {
        super(context, looper, 14, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.ev = new zzbx<>();
        this.ew = new zzbx<>();
        this.ex = new zzbx<>();
        this.ey = new zzbx<>();
        this.ez = new zzbx<>();
        this.eA = new zzbx<>();
        this.eB = new zzbx<>();
        this.eC = new zzbx<>();
        this.zzbOA = (ExecutorService) com.google.android.gms.common.internal.zzac.zzC(executorService);
        this.eD = zzcxVar;
    }

    private FutureTask<Boolean> zza(final ParcelFileDescriptor parcelFileDescriptor, final byte[] bArr) {
        return new FutureTask<>(new Callable<Boolean>(this) { // from class: com.google.android.gms.wearable.internal.zzcv.1
            @Override // java.util.concurrent.Callable
            /* renamed from: zzci */
            public Boolean call() {
                if (Log.isLoggable("WearableClient", 3)) {
                    String valueOf = String.valueOf(parcelFileDescriptor);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                    sb.append("processAssets: writing data to FD : ");
                    sb.append(valueOf);
                    Log.d("WearableClient", sb.toString());
                }
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                try {
                    try {
                        autoCloseOutputStream.write(bArr);
                        autoCloseOutputStream.flush();
                        if (Log.isLoggable("WearableClient", 3)) {
                            String valueOf2 = String.valueOf(parcelFileDescriptor);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 27);
                            sb2.append("processAssets: wrote data: ");
                            sb2.append(valueOf2);
                            Log.d("WearableClient", sb2.toString());
                        }
                        try {
                            if (Log.isLoggable("WearableClient", 3)) {
                                String valueOf3 = String.valueOf(parcelFileDescriptor);
                                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 24);
                                sb3.append("processAssets: closing: ");
                                sb3.append(valueOf3);
                                Log.d("WearableClient", sb3.toString());
                            }
                            autoCloseOutputStream.close();
                        } catch (IOException e) {
                        }
                        return true;
                    } catch (IOException e2) {
                        String valueOf4 = String.valueOf(parcelFileDescriptor);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 36);
                        sb4.append("processAssets: writing data failed: ");
                        sb4.append(valueOf4);
                        Log.w("WearableClient", sb4.toString());
                        try {
                            if (Log.isLoggable("WearableClient", 3)) {
                                String valueOf5 = String.valueOf(parcelFileDescriptor);
                                StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 24);
                                sb5.append("processAssets: closing: ");
                                sb5.append(valueOf5);
                                Log.d("WearableClient", sb5.toString());
                            }
                            autoCloseOutputStream.close();
                        } catch (IOException e3) {
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    try {
                        if (Log.isLoggable("WearableClient", 3)) {
                            String valueOf6 = String.valueOf(parcelFileDescriptor);
                            StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf6).length() + 24);
                            sb6.append("processAssets: closing: ");
                            sb6.append(valueOf6);
                            Log.d("WearableClient", sb6.toString());
                        }
                        autoCloseOutputStream.close();
                    } catch (IOException e4) {
                    }
                    throw th;
                }
            }
        });
    }

    public static Intent zzcs(Context context) {
        Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
        return context.getPackageManager().resolveActivity(intent, 65536) != null ? intent : new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
    }

    public void zzI(zzyr.zzb<Status> zzbVar, String str) throws RemoteException {
        ((zzbw) zzzw()).zzf(new zzcu.zzc(zzbVar), str);
    }

    public void zzJ(zzyr.zzb<Channel.GetInputStreamResult> zzbVar, String str) throws RemoteException {
        zzac zzacVar = new zzac();
        ((zzbw) zzzw()).zza(new zzcu.zzh(zzbVar, zzacVar), zzacVar, str);
    }

    public void zzK(zzyr.zzb<Channel.GetOutputStreamResult> zzbVar, String str) throws RemoteException {
        zzac zzacVar = new zzac();
        ((zzbw) zzzw()).zzb(new zzcu.zzi(zzbVar, zzacVar), zzacVar, str);
    }

    public void zzR(zzyr.zzb<DataItemBuffer> zzbVar) throws RemoteException {
        ((zzbw) zzzw()).zzb(new zzcu.zzq(zzbVar));
    }

    public void zzS(zzyr.zzb<NodeApi.GetLocalNodeResult> zzbVar) throws RemoteException {
        ((zzbw) zzzw()).zzc(new zzcu.zzs(zzbVar));
    }

    public void zzT(zzyr.zzb<NodeApi.GetConnectedNodesResult> zzbVar) throws RemoteException {
        ((zzbw) zzzw()).zzd(new zzcu.zzo(zzbVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    public void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("onPostInitHandler: statusCode ");
            sb.append(i);
            Log.d("WearableClient", sb.toString());
        }
        if (i == 0) {
            this.ev.zzjz(iBinder);
            this.ew.zzjz(iBinder);
            this.ex.zzjz(iBinder);
            this.ey.zzjz(iBinder);
            this.ez.zzjz(iBinder);
            this.eA.zzjz(iBinder);
            this.eB.zzjz(iBinder);
            this.eC.zzjz(iBinder);
        }
        super.zza(i, iBinder, bundle, i2);
    }

    @Override // com.google.android.gms.common.internal.zzf, com.google.android.gms.common.api.Api.zze
    public void zza(zzf.InterfaceC0020zzf interfaceC0020zzf) {
        if (!zzwT()) {
            try {
                Bundle bundle = getContext().getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) {
                    int i2 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Android Wear out of date. Requires API version ");
                    sb.append(i2);
                    sb.append(" but found ");
                    sb.append(i);
                    Log.w("WearableClient", sb.toString());
                    zza(interfaceC0020zzf, 6, PendingIntent.getActivity(getContext(), 0, zzcs(getContext()), 0));
                    return;
                }
            } catch (PackageManager.NameNotFoundException e) {
                zza(interfaceC0020zzf, 16, (PendingIntent) null);
                return;
            }
        }
        super.zza(interfaceC0020zzf);
    }

    public void zza(zzyr.zzb<DataItemBuffer> zzbVar, Uri uri, int i) throws RemoteException {
        ((zzbw) zzzw()).zza(new zzcu.zzq(zzbVar), uri, i);
    }

    public void zza(zzyr.zzb<Status> zzbVar, ChannelApi.ChannelListener channelListener, zzzw<ChannelApi.ChannelListener> zzzwVar, String str, IntentFilter[] intentFilterArr) throws RemoteException {
        if (str == null) {
            this.ex.zza(this, zzbVar, channelListener, zzcw.zzg(zzzwVar, intentFilterArr));
            return;
        }
        this.ex.zza(this, zzbVar, new zzcp(str, channelListener), zzcw.zza(zzzwVar, str, intentFilterArr));
    }

    public void zza(zzyr.zzb<Status> zzbVar, MessageApi.MessageListener messageListener, zzzw<MessageApi.MessageListener> zzzwVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.ez.zza(this, zzbVar, messageListener, zzcw.zzd(zzzwVar, intentFilterArr));
    }

    public void zza(zzyr.zzb<DataApi.DataItemResult> zzbVar, PutDataRequest putDataRequest) throws RemoteException {
        for (Map.Entry<String, Asset> entry : putDataRequest.getAssets().entrySet()) {
            Asset value = entry.getValue();
            if (value.getData() == null && value.getDigest() == null && value.getFd() == null && value.getUri() == null) {
                String valueOf = String.valueOf(putDataRequest.getUri());
                String valueOf2 = String.valueOf(value);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33 + String.valueOf(valueOf2).length());
                sb.append("Put for ");
                sb.append(valueOf);
                sb.append(" contains invalid asset: ");
                sb.append(valueOf2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        PutDataRequest zzD = PutDataRequest.zzD(putDataRequest.getUri());
        zzD.setData(putDataRequest.getData());
        if (putDataRequest.isUrgent()) {
            zzD.setUrgent();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Asset> entry2 : putDataRequest.getAssets().entrySet()) {
            Asset value2 = entry2.getValue();
            if (value2.getData() != null) {
                try {
                    ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                    if (Log.isLoggable("WearableClient", 3)) {
                        String valueOf3 = String.valueOf(value2);
                        String valueOf4 = String.valueOf(createPipe[0]);
                        String valueOf5 = String.valueOf(createPipe[1]);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 61 + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length());
                        sb2.append("processAssets: replacing data with FD in asset: ");
                        sb2.append(valueOf3);
                        sb2.append(" read:");
                        sb2.append(valueOf4);
                        sb2.append(" write:");
                        sb2.append(valueOf5);
                        Log.d("WearableClient", sb2.toString());
                    }
                    zzD.putAsset(entry2.getKey(), Asset.createFromFd(createPipe[0]));
                    FutureTask<Boolean> zza = zza(createPipe[1], value2.getData());
                    arrayList.add(zza);
                    this.zzbOA.submit(zza);
                } catch (IOException e) {
                    String valueOf6 = String.valueOf(putDataRequest);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf6).length() + 60);
                    sb3.append("Unable to create ParcelFileDescriptor for asset in request: ");
                    sb3.append(valueOf6);
                    throw new IllegalStateException(sb3.toString(), e);
                }
            } else if (value2.getUri() != null) {
                try {
                    zzD.putAsset(entry2.getKey(), Asset.createFromFd(getContext().getContentResolver().openFileDescriptor(value2.getUri(), "r")));
                } catch (FileNotFoundException e2) {
                    new zzcu.zzv(zzbVar, arrayList).zza(new zzch(4005, null));
                    String valueOf7 = String.valueOf(value2.getUri());
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf7).length() + 28);
                    sb4.append("Couldn't resolve asset URI: ");
                    sb4.append(valueOf7);
                    Log.w("WearableClient", sb4.toString());
                    return;
                }
            } else {
                zzD.putAsset(entry2.getKey(), value2);
            }
        }
        ((zzbw) zzzw()).zza(new zzcu.zzv(zzbVar, arrayList), zzD);
    }

    public void zza(zzyr.zzb<MessageApi.SendMessageResult> zzbVar, String str, String str2, byte[] bArr) throws RemoteException {
        ((zzbw) zzzw()).zza(new zzcu.zzy(zzbVar), str, str2, bArr);
    }

    public void zzb(zzyr.zzb<DataApi.DeleteDataItemsResult> zzbVar, Uri uri, int i) throws RemoteException {
        ((zzbw) zzzw()).zzb(new zzcu.zze(zzbVar), uri, i);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    public void zzh(zzyr.zzb<ChannelApi.OpenChannelResult> zzbVar, String str, String str2) throws RemoteException {
        ((zzbw) zzzw()).zza(new zzcu.zzu(zzbVar), str, str2);
    }

    public void zzi(zzyr.zzb<CapabilityApi.GetCapabilityResult> zzbVar, String str, int i) throws RemoteException {
        ((zzbw) zzzw()).zza(new zzcu.zzg(zzbVar), str, i);
    }

    public void zzj(zzyr.zzb<Status> zzbVar, String str, int i) throws RemoteException {
        ((zzbw) zzzw()).zzb(new zzcu.zzd(zzbVar), str, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzjA */
    public zzbw zzh(IBinder iBinder) {
        return zzbw.zza.zzjy(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf, com.google.android.gms.common.api.Api.zze
    public boolean zzwT() {
        return !this.eD.zzlc("com.google.android.wearable.app.cn");
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzzo() {
        return this.eD.zzlc("com.google.android.wearable.app.cn") ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }
}
