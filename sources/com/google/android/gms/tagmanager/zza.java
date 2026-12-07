package com.google.android.gms.tagmanager;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.content.Context;
import android.os.Process;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* loaded from: classes.dex */
public class zza {
    private static Object zzcsQ = new Object();
    private static zza zzcsR;
    private volatile boolean mClosed;
    private final Context mContext;
    private final Thread zzWP;
    private volatile AdvertisingIdClient.Info zzadk;
    private volatile long zzcsK;
    private volatile long zzcsL;
    private volatile long zzcsM;
    private volatile long zzcsN;
    private final Object zzcsO;
    private InterfaceC0155zza zzcsP;
    private final Clock zzvi;

    /* renamed from: com.google.android.gms.tagmanager.zza$zza  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0155zza {
        AdvertisingIdClient.Info zzXg();
    }

    private zza(Context context) {
        this(context, null, com.google.android.gms.common.util.zzh.zzAM());
    }

    public zza(Context context, InterfaceC0155zza interfaceC0155zza, Clock clock) {
        this.zzcsK = 900000L;
        this.zzcsL = 30000L;
        this.mClosed = false;
        this.zzcsO = new Object();
        this.zzcsP = new InterfaceC0155zza() { // from class: com.google.android.gms.tagmanager.zza.1
            @Override // com.google.android.gms.tagmanager.zza.InterfaceC0155zza
            public AdvertisingIdClient.Info zzXg() {
                GooglePlayServicesRepairableException e = null;
                String str;
                try {
                    return AdvertisingIdClient.getAdvertisingIdInfo(zza.this.mContext);
                } catch (GooglePlayServicesNotAvailableException e_caught) {
                    e_caught = e_caught;
                    str = "GooglePlayServicesNotAvailableException getting Advertising Id Info";
                    Log.w(str, e_caught);
                    return null;
                } catch (GooglePlayServicesRepairableException e2) {
                    str = "GooglePlayServicesRepairableException getting Advertising Id Info";
                    Log.w(str, e2);
                    return null;
                } catch (IOException e3) {
                    str = "IOException getting Ad Id Info";
                    Log.w(str, e3);
                    return null;
                } catch (IllegalStateException e4) {
                    str = "IllegalStateException getting Advertising Id Info";
                    Log.w(str, e4);
                    return null;
                } catch (Exception e5) {
                    str = "Unknown exception. Could not get the Advertising Id Info.";
                    Log.w(str, e5);
                    return null;
                }
            }
        };
        this.zzvi = clock;
        this.mContext = context != null ? context.getApplicationContext() : context;
        if (interfaceC0155zza != null) {
            this.zzcsP = interfaceC0155zza;
        }
        this.zzcsM = this.zzvi.currentTimeMillis();
        this.zzWP = new Thread(new Runnable() { // from class: com.google.android.gms.tagmanager.zza.2
            @Override // java.lang.Runnable
            public void run() {
                zza.this.zzXf();
            }
        });
    }

    private void zzXc() {
        synchronized (this) {
            try {
                zzXd();
                wait(500L);
            } catch (InterruptedException e) {
            }
        }
    }

    private void zzXd() {
        if (this.zzvi.currentTimeMillis() - this.zzcsM > this.zzcsL) {
            synchronized (this.zzcsO) {
                this.zzcsO.notify();
            }
            this.zzcsM = this.zzvi.currentTimeMillis();
        }
    }

    private void zzXe() {
        if (this.zzvi.currentTimeMillis() - this.zzcsN > 3600000) {
            this.zzadk = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzXf() {
        Process.setThreadPriority(10);
        while (true) {
            AdvertisingIdClient.Info zzXg = this.zzcsP.zzXg();
            if (zzXg != null) {
                this.zzadk = zzXg;
                this.zzcsN = this.zzvi.currentTimeMillis();
                Log.i("Obtained fresh AdvertisingId info from GmsCore.");
            }
            synchronized (this) {
                notifyAll();
            }
            try {
                synchronized (this.zzcsO) {
                    this.zzcsO.wait(this.zzcsK);
                }
            } catch (InterruptedException e) {
                Log.i("sleep interrupted in AdvertiserDataPoller thread; continuing");
            }
        }
    }

    public static zza zzcb(Context context) {
        if (zzcsR == null) {
            synchronized (zzcsQ) {
                if (zzcsR == null) {
                    zza zzaVar = new zza(context);
                    zzcsR = zzaVar;
                    zzaVar.start();
                }
            }
        }
        return zzcsR;
    }

    public String getAdvertiserId() {
        if (this.zzadk == null) {
            zzXc();
        } else {
            zzXd();
        }
        zzXe();
        if (this.zzadk == null) {
            return null;
        }
        return this.zzadk.getId();
    }

    public boolean isLimitAdTrackingEnabled() {
        if (this.zzadk == null) {
            zzXc();
        } else {
            zzXd();
        }
        zzXe();
        if (this.zzadk == null) {
            return true;
        }
        return this.zzadk.isLimitAdTrackingEnabled();
    }

    public void start() {
        this.zzWP.start();
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
