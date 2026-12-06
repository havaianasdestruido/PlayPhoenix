package com.google.android.gms.internal;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzag;
import com.google.android.gms.internal.zzay;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class zzbd {
    protected Context zzqm;
    protected Context zzqn;
    private ExecutorService zzqo;
    private DexClassLoader zzqp;
    private zzay zzqq;
    private byte[] zzqr;
    private zzaq zzqy;
    private static final String TAG = zzbd.class.getSimpleName();
    protected static final Object zzqx = new Object();
    protected static final Object zzqB = new Object();
    private static GoogleApiAvailabilityLight zzqD = null;
    private volatile AdvertisingIdClient zzqs = null;
    private volatile boolean zzpT = false;
    private Future zzqt = null;
    private volatile zzag.zza zzqu = null;
    private Future zzqv = null;
    private volatile boolean zzqw = false;
    private GoogleApiClient zzqz = null;
    protected boolean zzqA = false;
    protected boolean zzqC = false;
    protected boolean zzqE = false;
    private Map<Pair<String, String>, zzbz> zzqF = new HashMap();

    private zzbd(Context context) {
        this.zzqm = context;
        this.zzqn = context.getApplicationContext();
    }

    public static zzbd zza(Context context, String str, String str2, boolean z) {
        zzbd zzbdVar = new zzbd(context);
        try {
            zzbdVar.zzb(str, str2, z);
            return zzbdVar;
        } catch (zzba e) {
            return null;
        }
    }

    private File zza(String str, File file, String str2) throws zzay.zza, IOException {
        File file2 = new File(String.format("%s/%s.jar", file, str2));
        if (!file2.exists()) {
            byte[] zzc = this.zzqq.zzc(this.zzqr, str);
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(zzc, 0, zzc.length);
            fileOutputStream.close();
        }
        return file2;
    }

    private void zza(File file) {
        if (file.exists()) {
            file.delete();
        } else {
            Log.d(TAG, String.format("File %s not found. No need for deletion", file.getAbsolutePath()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce A[Catch: IOException -> 0x00d2, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x00d2, blocks: (B:25:0x0095, B:66:0x00ce), top: B:80:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x00d2 -> B:79:0x00d3). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zza(java.io.File r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzbd.zza(java.io.File, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaS() {
        try {
            if (this.zzqs != null || this.zzqn == null) {
                return;
            }
            AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(this.zzqn);
            advertisingIdClient.start();
            this.zzqs = advertisingIdClient;
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException e) {
            this.zzqs = null;
        }
    }

    private void zzaT() {
        if (Flags.zzEc.get().booleanValue()) {
            zzaU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaV() {
        if (this.zzqC) {
            try {
                this.zzqu = zzarg.zzr(this.zzqm, this.zzqm.getPackageName(), Integer.toString(this.zzqm.getPackageManager().getPackageInfo(this.zzqm.getPackageName(), 0).versionCode));
            } catch (Throwable th) {
            }
        }
    }

    private void zzaW() {
        this.zzqo.execute(new Runnable() { // from class: com.google.android.gms.internal.zzbd.3
            @Override // java.lang.Runnable
            public void run() {
                Flags.initialize(zzbd.this.zzqm);
            }
        });
        try {
            GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.getInstance();
            zzqD = googleApiAvailabilityLight;
            boolean z = true;
            this.zzqA = googleApiAvailabilityLight.getApkVersion(this.zzqm) > 0;
            if (zzqD.isGooglePlayServicesAvailable(this.zzqm) != 0) {
                z = false;
            }
            this.zzqC = z;
            if (this.zzqm.getApplicationContext() != null) {
                this.zzqz = new GoogleApiClient.Builder(this.zzqm).addApi(ClearcutLogger.API).build();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean zzb(java.io.File r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzbd.zzb(java.io.File, java.lang.String):boolean");
    }

    private boolean zzb(String str, String str2, boolean z) throws zzba {
        this.zzqo = Executors.newCachedThreadPool();
        zzc(z);
        zzaW();
        zzaT();
        if (zzbf.zzbb() && Flags.zzEa.get().booleanValue()) {
            throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
        }
        zzn(str);
        zzo(str2);
        this.zzqy = new zzaq(this);
        return true;
    }

    private void zzc(boolean z) {
        this.zzpT = z;
        if (z) {
            this.zzqt = this.zzqo.submit(new Runnable() { // from class: com.google.android.gms.internal.zzbd.1
                @Override // java.lang.Runnable
                public void run() {
                    zzbd.this.zzaS();
                }
            });
        }
    }

    private void zzn(String str) throws zzba {
        zzay zzayVar = new zzay(null);
        this.zzqq = zzayVar;
        try {
            this.zzqr = zzayVar.zzm(str);
        } catch (zzay.zza e) {
            throw new zzba(e);
        }
    }

    private boolean zzo(String str) throws zzba {
        try {
            File cacheDir = this.zzqm.getCacheDir();
            if (cacheDir == null && (cacheDir = this.zzqm.getDir("dex", 0)) == null) {
                throw new zzba();
            }
            String zzT = zzaz.zzT();
            File zza = zza(str, cacheDir, zzT);
            zzb(cacheDir, zzT);
            try {
                this.zzqp = new DexClassLoader(zza.getAbsolutePath(), cacheDir.getAbsolutePath(), null, this.zzqm.getClassLoader());
                zza(zza);
                zza(cacheDir, zzT);
                zzp(String.format("%s/%s.dex", cacheDir, zzT));
                return true;
            } catch (Throwable th) {
                zza(zza);
                zza(cacheDir, zzT);
                zzp(String.format("%s/%s.dex", cacheDir, zzT));
                throw th;
            }
        } catch (zzay.zza e) {
            throw new zzba(e);
        } catch (FileNotFoundException e2) {
            throw new zzba(e2);
        } catch (IOException e3) {
            throw new zzba(e3);
        } catch (NullPointerException e4) {
            throw new zzba(e4);
        }
    }

    private void zzp(String str) {
        zza(new File(str));
    }

    public Context getApplicationContext() {
        return this.zzqn;
    }

    public Context getContext() {
        return this.zzqm;
    }

    public int zzP() {
        zzaq zzaO = zzaO();
        return zzaO != null ? zzaO.zzP() : RecyclerView.UNDEFINED_DURATION;
    }

    public boolean zza(String str, String str2, List<Class> list) {
        if (this.zzqF.containsKey(new Pair(str, str2))) {
            return false;
        }
        this.zzqF.put(new Pair<>(str, str2), new zzbz(this, str, str2, list));
        return true;
    }

    public ExecutorService zzaH() {
        return this.zzqo;
    }

    public DexClassLoader zzaI() {
        return this.zzqp;
    }

    public zzay zzaJ() {
        return this.zzqq;
    }

    public byte[] zzaK() {
        return this.zzqr;
    }

    public GoogleApiClient zzaL() {
        return this.zzqz;
    }

    public boolean zzaM() {
        return this.zzqA;
    }

    public boolean zzaN() {
        return this.zzqE;
    }

    public zzaq zzaO() {
        return this.zzqy;
    }

    public boolean zzaP() {
        return this.zzqC;
    }

    public zzag.zza zzaQ() {
        return this.zzqu;
    }

    public Future zzaR() {
        return this.zzqv;
    }

    public void zzaU() {
        synchronized (zzqx) {
            if (!this.zzqw) {
                this.zzqv = this.zzqo.submit(new Runnable() { // from class: com.google.android.gms.internal.zzbd.2
                    @Override // java.lang.Runnable
                    public void run() {
                        zzbd.this.zzaV();
                        synchronized (zzbd.zzqx) {
                            zzbd.this.zzqw = false;
                        }
                    }
                });
                this.zzqw = true;
            }
        }
    }

    public AdvertisingIdClient zzaX() {
        if (this.zzpT) {
            if (this.zzqs != null) {
                return this.zzqs;
            }
            Future future = this.zzqt;
            if (future != null) {
                try {
                    future.get(2000L, TimeUnit.MILLISECONDS);
                    this.zzqt = null;
                } catch (InterruptedException e) {
                } catch (ExecutionException e2) {
                } catch (TimeoutException e3) {
                    this.zzqt.cancel(true);
                }
            }
            return this.zzqs;
        }
        return null;
    }

    public void zzaY() {
        try {
            synchronized (zzqB) {
                if (this.zzqE) {
                    return;
                }
                if (!this.zzqC || this.zzqz == null) {
                    this.zzqE = false;
                } else {
                    this.zzqz.connect();
                    this.zzqE = true;
                }
            }
        } catch (Throwable th) {
        }
    }

    public void zzaZ() {
        synchronized (zzqB) {
            if (this.zzqE && this.zzqz != null) {
                this.zzqz.disconnect();
                this.zzqE = false;
            }
        }
    }

    public Method zzb(String str, String str2) {
        zzbz zzbzVar = this.zzqF.get(new Pair(str, str2));
        if (zzbzVar == null) {
            return null;
        }
        return zzbzVar.zzbl();
    }
}
