package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class zzau extends zzas {
    protected boolean zzpT;
    protected String zzpU;
    protected boolean zzpV;
    protected boolean zzpW;
    protected static final Object zzpR = new Object();
    private static final String TAG = zzau.class.getSimpleName();
    protected static volatile zzbd zzpy = null;
    static boolean zzpS = false;
    private static long startTime = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzau(Context context, String str) {
        super(context);
        this.zzpT = false;
        this.zzpV = false;
        this.zzpW = false;
        this.zzpU = str;
        this.zzpT = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzau(Context context, String str, boolean z) {
        super(context);
        this.zzpT = false;
        this.zzpV = false;
        this.zzpW = false;
        this.zzpU = str;
        this.zzpT = z;
    }

    static zzbe zza(zzbd zzbdVar, MotionEvent motionEvent, DisplayMetrics displayMetrics) throws zzba {
        Method zzb = zzbdVar.zzb(zzaz.zzaB(), zzaz.zzaC());
        if (zzb == null || motionEvent == null) {
            throw new zzba();
        }
        try {
            return new zzbe((String) zzb.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized void zza(Context context, boolean z) {
        synchronized (zzau.class) {
            if (!zzpS) {
                startTime = zzbf.zzba().longValue() / 1000;
                zzpy = zzb(context, z);
                zzpS = true;
            }
        }
    }

    private static void zza(zzbd zzbdVar) {
        List<Class> singletonList = Collections.singletonList(Context.class);
        zzbdVar.zza(zzaz.zzah(), zzaz.zzai(), singletonList);
        zzbdVar.zza(zzaz.zzar(), zzaz.zzas(), singletonList);
        zzbdVar.zza(zzaz.zzap(), zzaz.zzaq(), singletonList);
        zzbdVar.zza(zzaz.zzab(), zzaz.zzac(), singletonList);
        zzbdVar.zza(zzaz.zzal(), zzaz.zzam(), singletonList);
        zzbdVar.zza(zzaz.zzV(), zzaz.zzW(), singletonList);
        zzbdVar.zza(zzaz.zzaD(), zzaz.zzaE(), singletonList);
        zzbdVar.zza(zzaz.zzX(), zzaz.zzY(), singletonList);
        List<Class> asList = Arrays.asList(MotionEvent.class, DisplayMetrics.class);
        zzbdVar.zza(zzaz.zzaB(), zzaz.zzaC(), asList);
        zzbdVar.zza(zzaz.zzaz(), zzaz.zzaA(), asList);
        zzbdVar.zza(zzaz.zzaf(), zzaz.zzag(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzax(), zzaz.zzay(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzan(), zzaz.zzao(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzad(), zzaz.zzae(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzaj(), zzaz.zzak(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzav(), zzaz.zzaw(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzZ(), zzaz.zzaa(), Arrays.asList(Context.class, Boolean.TYPE));
        zzbdVar.zza(zzaz.zzat(), zzaz.zzau(), Arrays.asList(StackTraceElement[].class));
        zzbdVar.zza(zzaz.zzaF(), zzaz.zzaG(), Arrays.asList(View.class));
    }

    private void zza(zzbd zzbdVar, zzag.zza zzaVar) {
        Long l;
        try {
            zzbe zza = zza(zzbdVar, this.zzpE, this.zzpP);
            zzaVar.zzbm = zza.zzqH;
            zzaVar.zzbn = zza.zzqI;
            zzaVar.zzbo = zza.zzqJ;
            if (this.zzpO) {
                zzaVar.zzbA = zza.zzce;
                zzaVar.zzbB = zza.zzcc;
            }
            zzag.zza.C0042zza c0042zza = new zzag.zza.C0042zza();
            zzbe zza2 = zza(this.zzpE);
            c0042zza.zzbm = zza2.zzqH;
            c0042zza.zzbn = zza2.zzqI;
            c0042zza.zzch = zza2.zzqJ;
            if (this.zzpO) {
                c0042zza.zzcc = zza2.zzcc;
                c0042zza.zzce = zza2.zzce;
                c0042zza.zzcg = Integer.valueOf(zza2.zzqK.longValue() != 0 ? 1 : 0);
                if (this.zzpH > 0) {
                    if (this.zzpP != null) {
                        double d = this.zzpM;
                        double d2 = this.zzpH;
                        Double.isNaN(d);
                        Double.isNaN(d2);
                        l = Long.valueOf(Math.round(d / d2));
                    } else {
                        l = null;
                    }
                    c0042zza.zzcd = l;
                    double d3 = this.zzpL;
                    double d4 = this.zzpH;
                    Double.isNaN(d3);
                    Double.isNaN(d4);
                    c0042zza.zzcf = Long.valueOf(Math.round(d3 / d4));
                }
                c0042zza.zzcj = zza2.zzcj;
                c0042zza.zzci = zza2.zzci;
                c0042zza.zzck = Integer.valueOf(zza2.zzqN.longValue() != 0 ? 1 : 0);
                if (this.zzpK > 0) {
                    c0042zza.zzcl = Long.valueOf(this.zzpK);
                }
            }
            zzaVar.zzbR = c0042zza;
        } catch (zzba e) {
        }
        if (this.zzpG > 0) {
            zzaVar.zzbF = Long.valueOf(this.zzpG);
        }
        if (this.zzpH > 0) {
            zzaVar.zzbE = Long.valueOf(this.zzpH);
        }
        if (this.zzpI > 0) {
            zzaVar.zzbD = Long.valueOf(this.zzpI);
        }
        if (this.zzpJ > 0) {
            zzaVar.zzbG = Long.valueOf(this.zzpJ);
        }
        try {
            int size = this.zzpF.size() - 1;
            if (size > 0) {
                zzaVar.zzbS = new zzag.zza.C0042zza[size];
                for (int i = 0; i < size; i++) {
                    zzbe zza3 = zza(zzbdVar, this.zzpF.get(i), this.zzpP);
                    zzag.zza.C0042zza c0042zza2 = new zzag.zza.C0042zza();
                    c0042zza2.zzbm = zza3.zzqH;
                    c0042zza2.zzbn = zza3.zzqI;
                    zzaVar.zzbS[i] = c0042zza2;
                }
            }
        } catch (zzba e2) {
            zzaVar.zzbS = null;
        }
    }

    protected static zzbd zzb(Context context, boolean z) {
        if (zzpy == null) {
            synchronized (zzpR) {
                if (zzpy == null) {
                    zzbd zza = zzbd.zza(context, zzaz.getKey(), zzaz.zzU(), z);
                    zza(zza);
                    zzpy = zza;
                }
            }
        }
        return zzpy;
    }

    @Override // com.google.android.gms.internal.zzas
    protected long zza(StackTraceElement[] stackTraceElementArr) throws zzba {
        Method zzb = zzpy.zzb(zzaz.zzat(), zzaz.zzau());
        if (zzb == null || stackTraceElementArr == null) {
            throw new zzba();
        }
        try {
            return new zzbb((String) zzb.invoke(null, stackTraceElementArr)).zzqh.longValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    @Override // com.google.android.gms.internal.zzas
    protected zzag.zza zza(Context context, View view) {
        zzag.zza zzaVar = new zzag.zza();
        if (!TextUtils.isEmpty(this.zzpU)) {
            zzaVar.zzaZ = this.zzpU;
        }
        zzbd zzb = zzb(context, this.zzpT);
        zzb.zzaY();
        zzb(zzb, zzaVar, view);
        zzb.zzaZ();
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.zzas
    protected zzag.zza zza(Context context, zzae.zza zzaVar) {
        zzag.zza zzaVar2 = new zzag.zza();
        if (!TextUtils.isEmpty(this.zzpU)) {
            zzaVar2.zzaZ = this.zzpU;
        }
        zzbd zzb = zzb(context, this.zzpT);
        zzb.zzaY();
        zza(zzb, zzaVar2, zzaVar);
        zzb.zzaZ();
        return zzaVar2;
    }

    @Override // com.google.android.gms.internal.zzas
    protected zzbe zza(MotionEvent motionEvent) throws zzba {
        Method zzb = zzpy.zzb(zzaz.zzaz(), zzaz.zzaA());
        if (zzb == null || motionEvent == null) {
            throw new zzba();
        }
        try {
            return new zzbe((String) zzb.invoke(null, motionEvent, this.zzpP));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    protected List<Callable<Void>> zza(zzbd zzbdVar, zzag.zza zzaVar, View view) {
        ArrayList arrayList = new ArrayList();
        if (zzbdVar.zzaH() == null) {
            return arrayList;
        }
        int zzP = zzbdVar.zzP();
        arrayList.add(new zzbp(zzbdVar, zzaVar));
        arrayList.add(new zzbs(zzbdVar, zzaz.zzan(), zzaz.zzao(), zzaVar, zzP, 1));
        arrayList.add(new zzbn(zzbdVar, zzaz.zzaf(), zzaz.zzag(), zzaVar, startTime, zzP, 25));
        arrayList.add(new zzbm(zzbdVar, zzaz.zzad(), zzaz.zzae(), zzaVar, zzP, 44));
        arrayList.add(new zzbh(zzbdVar, zzaz.zzV(), zzaz.zzW(), zzaVar, zzP, 3));
        arrayList.add(new zzbq(zzbdVar, zzaz.zzaj(), zzaz.zzak(), zzaVar, zzP, 22));
        arrayList.add(new zzbl(zzbdVar, zzaz.zzab(), zzaz.zzac(), zzaVar, zzP, 5));
        arrayList.add(new zzbx(zzbdVar, zzaz.zzaD(), zzaz.zzaE(), zzaVar, zzP, 48));
        if (Flags.zzDY.get().booleanValue()) {
            arrayList.add(new zzbi(zzbdVar, zzaz.zzX(), zzaz.zzY(), zzaVar, zzP, 49));
        }
        arrayList.add(new zzbv(zzbdVar, zzaz.zzav(), zzaz.zzaw(), zzaVar, zzP, 51));
        arrayList.add(new zzbu(zzbdVar, zzaz.zzat(), zzaz.zzau(), zzaVar, zzP, 45, new Throwable().getStackTrace()));
        if (Flags.zzDZ.get().booleanValue()) {
            arrayList.add(new zzby(zzbdVar, zzaz.zzaF(), zzaz.zzaG(), zzaVar, zzP, 57, view));
        }
        return arrayList;
    }

    protected void zza(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        if (zzbdVar.zzaH() == null) {
            return;
        }
        zza(zzb(zzbdVar, zzaVar, zzaVar2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zza(List<Callable<Void>> list) {
        ExecutorService zzaH;
        if (zzpy == null || (zzaH = zzpy.zzaH()) == null || list.isEmpty()) {
            return;
        }
        try {
            zzaH.invokeAll(list, Flags.zzDV.get().longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Log.d(TAG, String.format("class methods got exception: %s", zzbf.zza(e)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<Callable<Void>> zzb(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        int zzP = zzbdVar.zzP();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzbk(zzbdVar, zzaz.zzZ(), zzaz.zzaa(), zzaVar, zzP, 27, zzaVar2));
        arrayList.add(new zzbn(zzbdVar, zzaz.zzaf(), zzaz.zzag(), zzaVar, startTime, zzP, 25));
        arrayList.add(new zzbs(zzbdVar, zzaz.zzan(), zzaz.zzao(), zzaVar, zzP, 1));
        arrayList.add(new zzbt(zzbdVar, zzaz.zzap(), zzaz.zzaq(), zzaVar, zzP, 31));
        arrayList.add(new zzbw(zzbdVar, zzaz.zzax(), zzaz.zzay(), zzaVar, zzP, 33));
        arrayList.add(new zzbj(zzbdVar, zzaz.zzar(), zzaz.zzas(), zzaVar, zzP, 29));
        arrayList.add(new zzbl(zzbdVar, zzaz.zzab(), zzaz.zzac(), zzaVar, zzP, 5));
        arrayList.add(new zzbr(zzbdVar, zzaz.zzal(), zzaz.zzam(), zzaVar, zzP, 12));
        arrayList.add(new zzbh(zzbdVar, zzaz.zzV(), zzaz.zzW(), zzaVar, zzP, 3));
        arrayList.add(new zzbm(zzbdVar, zzaz.zzad(), zzaz.zzae(), zzaVar, zzP, 44));
        arrayList.add(new zzbq(zzbdVar, zzaz.zzaj(), zzaz.zzak(), zzaVar, zzP, 22));
        arrayList.add(new zzbx(zzbdVar, zzaz.zzaD(), zzaz.zzaE(), zzaVar, zzP, 48));
        if (Flags.zzDX.get().booleanValue()) {
            arrayList.add(new zzbi(zzbdVar, zzaz.zzX(), zzaz.zzY(), zzaVar, zzP, 49));
        }
        arrayList.add(new zzbv(zzbdVar, zzaz.zzav(), zzaz.zzaw(), zzaVar, zzP, 51));
        return arrayList;
    }

    protected void zzb(zzbd zzbdVar, zzag.zza zzaVar, View view) {
        zza(zzbdVar, zzaVar);
        zza(zza(zzbdVar, zzaVar, view));
    }
}
