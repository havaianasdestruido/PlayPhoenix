package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzct;
import com.google.android.music.cloudclient.TrackJson;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class AdvertisingIdClient {
    private final Context mContext;
    com.google.android.gms.common.zza zzsl;
    zzct zzsm;
    boolean zzsn;
    Object zzso;
    zza zzsp;
    final long zzsq;

    /* loaded from: classes.dex */
    public static final class Info {
        private final String zzsw;
        private final boolean zzsx;

        public Info(String str, boolean z) {
            this.zzsw = str;
            this.zzsx = z;
        }

        public String getId() {
            return this.zzsw;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.zzsx;
        }

        public String toString() {
            String str = this.zzsw;
            boolean z = this.zzsx;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zza extends Thread {
        private WeakReference<AdvertisingIdClient> zzss;
        private long zzst;
        CountDownLatch zzsu = new CountDownLatch(1);
        boolean zzsv = false;

        public zza(AdvertisingIdClient advertisingIdClient, long j) {
            this.zzss = new WeakReference<>(advertisingIdClient);
            this.zzst = j;
            start();
        }

        private void disconnect() {
            AdvertisingIdClient advertisingIdClient = this.zzss.get();
            if (advertisingIdClient != null) {
                advertisingIdClient.finish();
                this.zzsv = true;
            }
        }

        public void cancel() {
            this.zzsu.countDown();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.zzsu.await(this.zzst, TimeUnit.MILLISECONDS)) {
                    return;
                }
                disconnect();
            } catch (InterruptedException e) {
                disconnect();
            }
        }

        public boolean zzbH() {
            return this.zzsv;
        }
    }

    public AdvertisingIdClient(Context context) {
        this(context, 30000L, false);
    }

    public AdvertisingIdClient(Context context, long j, boolean z) {
        Context applicationContext;
        this.zzso = new Object();
        zzac.zzC(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.mContext = context;
        this.zzsn = false;
        this.zzsq = j;
    }

    public static Info getAdvertisingIdInfo(Context context) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        boolean z;
        AdvertisingIdClient advertisingIdClient;
        float f = 0.0f;
        try {
            Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            if (remoteContext != null) {
                SharedPreferences sharedPreferences = remoteContext.getSharedPreferences("google_ads_flags", 1);
                z = sharedPreferences.getBoolean("gads:ad_id_app_context:enabled", false);
                try {
                    f = sharedPreferences.getFloat("gads:ad_id_app_context:ping_ratio", 0.0f);
                } catch (Exception e) {
                    e = e;
                    Log.w("AdvertisingIdClient", "Error while reading from SharedPreferences ", e);
                    advertisingIdClient = new AdvertisingIdClient(context, -1L, z);
                    advertisingIdClient.zze(false);
                    Info info = advertisingIdClient.getInfo();
                    advertisingIdClient.zza(info, z, f, null);
                    return info;
                }
            } else {
                z = false;
            }
        } catch (Exception e2) {
            /* JADX unused: e = e2; */
            z = false;
        }
        advertisingIdClient = new AdvertisingIdClient(context, -1L, z);
        try {
            advertisingIdClient.zze(false);
            Info info2 = advertisingIdClient.getInfo();
            advertisingIdClient.zza(info2, z, f, null);
            return info2;
        } catch (Throwable th) {
            try {
                advertisingIdClient.zza(null, z, f, th);
                return null;
            } finally {
                advertisingIdClient.finish();
            }
        }
    }

    static zzct zza(Context context, com.google.android.gms.common.zza zzaVar) throws IOException {
        try {
            return zzct.zza.zzf(zzaVar.zza(10000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.ads.identifier.AdvertisingIdClient$1] */
    private void zza(Info info, boolean z, float f, Throwable th) {
        if (Math.random() > f) {
            return;
        }
        final String uri = zza(info, z, th).toString();
        new Thread() { // from class: com.google.android.gms.ads.identifier.AdvertisingIdClient.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                new com.google.android.gms.ads.identifier.zza().zzt(uri);
            }
        }.start();
    }

    private void zzbG() {
        synchronized (this.zzso) {
            if (this.zzsp != null) {
                this.zzsp.cancel();
                try {
                    this.zzsp.join();
                } catch (InterruptedException e) {
                }
            }
            if (this.zzsq > 0) {
                this.zzsp = new zza(this, this.zzsq);
            }
        }
    }

    static com.google.android.gms.common.zza zzf(Context context) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int isGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context);
            if (isGooglePlayServicesAvailable == 0 || isGooglePlayServicesAvailable == 2) {
                com.google.android.gms.common.zza zzaVar = new com.google.android.gms.common.zza();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    if (com.google.android.gms.common.stats.zza.zzAu().zza(context, intent, zzaVar, 1)) {
                        return zzaVar;
                    }
                    throw new IOException("Connection failure");
                } catch (Throwable th) {
                    throw new IOException(th);
                }
            }
            throw new IOException("Google Play services not available");
        } catch (PackageManager.NameNotFoundException e) {
            throw new GooglePlayServicesNotAvailableException(9);
        }
    }

    protected void finalize() throws Throwable {
        finish();
        super.finalize();
    }

    public void finish() {
        String str;
        String str2;
        zzac.zzcV("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.mContext == null || this.zzsl == null) {
                return;
            }
            Throwable e = null;
            try {
                if (this.zzsn) {
                    com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, this.zzsl);
                }
            } catch (IllegalArgumentException e) {
                e = e;
                str = "AdvertisingIdClient";
                str2 = "AdvertisingIdClient unbindService failed.";
                Log.i(str, str2, e);
                this.zzsn = false;
                this.zzsm = null;
                this.zzsl = null;
            } catch (Throwable th) {
                e = th;
                str = "AdvertisingIdClient";
                str2 = "AdvertisingIdClient unbindService failed.";
                Log.i(str, str2, e);
                this.zzsn = false;
                this.zzsm = null;
                this.zzsl = null;
            }
            this.zzsn = false;
            this.zzsm = null;
            this.zzsl = null;
        }
    }

    public Info getInfo() throws IOException {
        Info info;
        zzac.zzcV("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.zzsn) {
                synchronized (this.zzso) {
                    if (this.zzsp == null || !this.zzsp.zzbH()) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    zze(false);
                    if (!this.zzsn) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            zzac.zzC(this.zzsl);
            zzac.zzC(this.zzsm);
            try {
                info = new Info(this.zzsm.getId(), this.zzsm.zzf(true));
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        zzbG();
        return info;
    }

    public void start() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        zze(true);
    }

    Uri zza(Info info, boolean z, Throwable th) {
        Bundle bundle = new Bundle();
        String str = TrackJson.MEDIA_TYPE_TRACK;
        bundle.putString("app_context", z ? TrackJson.MEDIA_TYPE_TRACK : "0");
        if (info != null) {
            if (!info.isLimitAdTrackingEnabled()) {
                str = "0";
            }
            bundle.putString("limit_ad_tracking", str);
        }
        if (info != null && info.getId() != null) {
            bundle.putString("ad_id_size", Integer.toString(info.getId().length()));
        }
        if (th != null) {
            bundle.putString("error", th.getClass().getName());
        }
        Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str2 : bundle.keySet()) {
            buildUpon.appendQueryParameter(str2, bundle.getString(str2));
        }
        return buildUpon.build();
    }

    protected void zze(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        zzac.zzcV("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.zzsn) {
                finish();
            }
            com.google.android.gms.common.zza zzf = zzf(this.mContext);
            this.zzsl = zzf;
            this.zzsm = zza(this.mContext, zzf);
            this.zzsn = true;
            if (z) {
                zzbG();
            }
        }
    }
}
