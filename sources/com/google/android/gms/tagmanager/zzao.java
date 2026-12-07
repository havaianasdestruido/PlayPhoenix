package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
class zzao extends Thread implements zzan {
    private static zzao zzcuC;
    private volatile boolean mClosed;
    private final Context mContext;
    private volatile boolean zzNn;
    private final LinkedBlockingQueue<Runnable> zzcuB;
    private volatile zzap zzcuD;

    private zzao(Context context) {
        super("GAThread");
        this.zzcuB = new LinkedBlockingQueue<>();
        this.zzNn = false;
        this.mClosed = false;
        this.mContext = context != null ? context.getApplicationContext() : context;
        start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzao zzcj(Context context) {
        if (zzcuC == null) {
            zzcuC = new zzao(context);
        }
        return zzcuC;
    }

    private String zzh(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        ThrowableExtension.printStackTrace(th, printStream);
        printStream.flush();
        return new String(byteArrayOutputStream.toByteArray());
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    Runnable take = this.zzcuB.take();
                    if (!this.zzNn) {
                        take.run();
                    }
                } catch (InterruptedException e) {
                    Log.i(e.toString());
                }
            } catch (Throwable th) {
                String valueOf = String.valueOf(zzh(th));
                Log.e(valueOf.length() != 0 ? "Error on Google TagManager Thread: ".concat(valueOf) : new String("Error on Google TagManager Thread: "));
                Log.e("Google TagManager is shutting down.");
                this.zzNn = true;
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzan
    public void zzjP(String str) {
        zzp(str, System.currentTimeMillis());
    }

    void zzp(final String str, final long j) {
        zzs(new Runnable() { // from class: com.google.android.gms.tagmanager.zzao.1
            @Override // java.lang.Runnable
            public void run() {
                if (zzao.this.zzcuD == null) {
                    zzcq zzYt = zzcq.zzYt();
                    zzYt.zza(zzao.this.mContext, zzao.this);
                    zzao.this.zzcuD = zzYt.zzYw();
                }
                zzao.this.zzcuD.zzg(j, str);
            }
        });
    }

    @Override // com.google.android.gms.tagmanager.zzan
    public void zzs(Runnable runnable) {
        this.zzcuB.add(runnable);
    }
}
