package com.google.android.gms.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public abstract class zzas implements zzar {
    protected MotionEvent zzpE;
    protected LinkedList<MotionEvent> zzpF = new LinkedList<>();
    protected long zzpG = 0;
    protected long zzpH = 0;
    protected long zzpI = 0;
    protected long zzpJ = 0;
    protected long zzpK = 0;
    protected long zzpL = 0;
    protected long zzpM = 0;
    private boolean zzpN = false;
    protected boolean zzpO = false;
    protected DisplayMetrics zzpP;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzas(Context context) {
        try {
            zzao.zzN();
            this.zzpP = context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f A[Catch: all -> 0x0036, UnsupportedEncodingException -> 0x0039, NoSuchAlgorithmException -> 0x003b, TRY_ENTER, TryCatch #3 {UnsupportedEncodingException -> 0x0039, NoSuchAlgorithmException -> 0x003b, all -> 0x0036, blocks: (B:11:0x000f, B:14:0x001c, B:17:0x0023, B:21:0x002b, B:22:0x0030, B:12:0x0016), top: B:34:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[Catch: all -> 0x0036, UnsupportedEncodingException -> 0x0039, NoSuchAlgorithmException -> 0x003b, TryCatch #3 {UnsupportedEncodingException -> 0x0039, NoSuchAlgorithmException -> 0x003b, all -> 0x0036, blocks: (B:11:0x000f, B:14:0x001c, B:17:0x0023, B:21:0x002b, B:22:0x0030, B:12:0x0016), top: B:34:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String zza(android.content.Context r2, java.lang.String r3, boolean r4, android.view.View r5, byte[] r6) {
        /*
            r1 = this;
            if (r6 == 0) goto Lb
            int r0 = r6.length
            if (r0 <= 0) goto Lb
            com.google.android.gms.internal.zzae$zza r6 = com.google.android.gms.internal.zzae.zza.zzc(r6)     // Catch: com.google.android.gms.internal.zzcgf -> La
            goto Lc
        La:
            r6 = move-exception
        Lb:
            r6 = 0
        Lc:
            r0 = 1
            if (r4 == 0) goto L16
            com.google.android.gms.internal.zzag$zza r2 = r1.zza(r2, r5)     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            r1.zzpN = r0     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            goto L1a
        L16:
            com.google.android.gms.internal.zzag$zza r2 = r1.zza(r2, r6)     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
        L1a:
            if (r2 == 0) goto L30
            int r5 = r2.zzano()     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            if (r5 != 0) goto L23
            goto L30
        L23:
            boolean r4 = zzb(r4)     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            if (r4 != 0) goto L2a
            goto L2b
        L2a:
            r0 = 0
        L2b:
            java.lang.String r2 = com.google.android.gms.internal.zzao.zza(r2, r3, r0)     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            goto L41
        L30:
            r2 = 5
            java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch: java.lang.Throwable -> L36 java.io.UnsupportedEncodingException -> L39 java.security.NoSuchAlgorithmException -> L3b
            goto L41
        L36:
            r2 = move-exception
            r2 = 3
            goto L3d
        L39:
            r2 = move-exception
            goto L3c
        L3b:
            r2 = move-exception
        L3c:
            r2 = 7
        L3d:
            java.lang.String r2 = java.lang.Integer.toString(r2)
        L41:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzas.zza(android.content.Context, java.lang.String, boolean, android.view.View, byte[]):java.lang.String");
    }

    private static boolean zza(zzbe zzbeVar) {
        return (zzbeVar == null || zzbeVar.zzce == null || zzbeVar.zzqL == null) ? false : true;
    }

    private boolean zzb(zzbe zzbeVar) {
        return (this.zzpP == null || zzbeVar == null || zzbeVar.zzcc == null || zzbeVar.zzqM == null) ? false : true;
    }

    private static boolean zzb(boolean z) {
        if (Flags.zzDW.get().booleanValue()) {
            return Flags.zzEc.get().booleanValue() && z;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.zzar
    public void addTouchEvent(MotionEvent motionEvent) {
        if (this.zzpN) {
            this.zzpJ = 0L;
            this.zzpI = 0L;
            this.zzpH = 0L;
            this.zzpG = 0L;
            this.zzpK = 0L;
            this.zzpM = 0L;
            this.zzpL = 0L;
            Iterator<MotionEvent> it = this.zzpF.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            this.zzpF.clear();
            this.zzpE = null;
            this.zzpN = false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            try {
                if (action == 1) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    this.zzpE = obtain;
                    this.zzpF.add(obtain);
                    if (this.zzpF.size() > 6) {
                        this.zzpF.remove().recycle();
                    }
                    this.zzpI++;
                    this.zzpK = zza(new Throwable().getStackTrace());
                } else if (action == 2) {
                    this.zzpH += motionEvent.getHistorySize() + 1;
                    zzbe zza = zza(motionEvent);
                    if (zza(zza)) {
                        this.zzpL += zza.zzce.longValue() + zza.zzqL.longValue();
                    }
                    if (zzb(zza)) {
                        this.zzpM += zza.zzcc.longValue() + zza.zzqM.longValue();
                    }
                } else if (action == 3) {
                    this.zzpJ++;
                }
            } catch (zzba e) {
            }
        } else {
            this.zzpG++;
        }
        this.zzpO = true;
    }

    protected abstract long zza(StackTraceElement[] stackTraceElementArr) throws zzba;

    protected abstract zzag.zza zza(Context context, View view);

    protected abstract zzag.zza zza(Context context, zzae.zza zzaVar);

    protected abstract zzbe zza(MotionEvent motionEvent) throws zzba;

    @Override // com.google.android.gms.internal.zzar
    public String zza(Context context, String str, View view) {
        return zza(context, str, true, view, null);
    }

    public String zza(Context context, byte[] bArr) {
        if (zzbf.zzbb() && Flags.zzEb.get().booleanValue()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zza(context, null, false, null, bArr);
    }

    @Override // com.google.android.gms.internal.zzar
    public void zza(int i, int i2, int i3) {
        MotionEvent motionEvent;
        MotionEvent motionEvent2 = this.zzpE;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        DisplayMetrics displayMetrics = this.zzpP;
        if (displayMetrics != null) {
            motionEvent = MotionEvent.obtain(0L, i3, 1, i * displayMetrics.density, this.zzpP.density * i2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        } else {
            motionEvent = null;
        }
        this.zzpE = motionEvent;
        this.zzpO = false;
    }

    @Override // com.google.android.gms.internal.zzar
    public String zzb(Context context) {
        if (zzbf.zzbb() && Flags.zzEb.get().booleanValue()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zza(context, null, false, null, null);
    }

    public String zzb(Context context, String str) {
        return zza(context, str, (View) null);
    }
}
