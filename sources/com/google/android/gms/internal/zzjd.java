package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzja;
import com.google.android.gms.internal.zzqk;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzjd {
    private final Context mContext;
    private zzpo<zzja> zzJA;
    private zzpo<zzja> zzJB;
    private zzd zzJC;
    private int zzJD;
    private final String zzJz;
    private final Object zzrU;
    private final zzqc zztM;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.gms.internal.zzjd$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ zzaw zzJE;
        final /* synthetic */ zzd zzJF;

        /* renamed from: com.google.android.gms.internal.zzjd$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class C01031 implements zzja.zza {
            final /* synthetic */ zzja zzJH;

            C01031(zzja zzjaVar) {
                this.zzJH = zzjaVar;
            }

            @Override // com.google.android.gms.internal.zzja.zza
            public void zzgW() {
                zzpj.zzXk.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.zzjd.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (zzjd.this.zzrU) {
                            if (AnonymousClass1.this.zzJF.getStatus() != -1 && AnonymousClass1.this.zzJF.getStatus() != 1) {
                                AnonymousClass1.this.zzJF.reject();
                                com.google.android.gms.ads.internal.zzw.zzcX().runOnUiThread(new Runnable() { // from class: com.google.android.gms.internal.zzjd.1.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C01031.this.zzJH.destroy();
                                    }
                                });
                                zzpf.v("Could not receive loaded message in a timely manner. Rejecting.");
                            }
                        }
                    }
                }, zza.zzJP);
            }
        }

        AnonymousClass1(zzaw zzawVar, zzd zzdVar) {
            this.zzJE = zzawVar;
            this.zzJF = zzdVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            zzjd zzjdVar = zzjd.this;
            final zzja zza = zzjdVar.zza(zzjdVar.mContext, zzjd.this.zztM, this.zzJE);
            zza.zza(new C01031(zza));
            zza.zza("/jsLoaded", new zzhy() { // from class: com.google.android.gms.internal.zzjd.1.2
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    synchronized (zzjd.this.zzrU) {
                        if (AnonymousClass1.this.zzJF.getStatus() != -1 && AnonymousClass1.this.zzJF.getStatus() != 1) {
                            zzjd.this.zzJD = 0;
                            zzjd.this.zzJA.zze(zza);
                            AnonymousClass1.this.zzJF.zzh(zza);
                            zzjd.this.zzJC = AnonymousClass1.this.zzJF;
                            zzpf.v("Successfully loaded JS Engine.");
                        }
                    }
                }
            });
            final zzpv zzpvVar = new zzpv();
            zzhy zzhyVar = new zzhy() { // from class: com.google.android.gms.internal.zzjd.1.3
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    synchronized (zzjd.this.zzrU) {
                        zzpf.i("JS Engine is requesting an update");
                        if (zzjd.this.zzJD == 0) {
                            zzpf.i("Starting reload.");
                            zzjd.this.zzJD = 2;
                            zzjd.this.zzb(AnonymousClass1.this.zzJE);
                        }
                        zza.zzb("/requestReload", (zzhy) zzpvVar.get());
                    }
                }
            };
            zzpvVar.set(zzhyVar);
            zza.zza("/requestReload", zzhyVar);
            if (zzjd.this.zzJz.endsWith(".js")) {
                zza.zzal(zzjd.this.zzJz);
            } else if (zzjd.this.zzJz.startsWith("<html>")) {
                zza.zzan(zzjd.this.zzJz);
            } else {
                zza.zzam(zzjd.this.zzJz);
            }
            zzpj.zzXk.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.zzjd.1.4
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (zzjd.this.zzrU) {
                        if (AnonymousClass1.this.zzJF.getStatus() != -1 && AnonymousClass1.this.zzJF.getStatus() != 1) {
                            AnonymousClass1.this.zzJF.reject();
                            com.google.android.gms.ads.internal.zzw.zzcX().runOnUiThread(new Runnable() { // from class: com.google.android.gms.internal.zzjd.1.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    zza.destroy();
                                }
                            });
                            zzpf.v("Could not receive loaded message in a timely manner. Rejecting.");
                        }
                    }
                }
            }, zza.zzJO);
        }
    }

    /* loaded from: classes.dex */
    static class zza {
        static int zzJO = 60000;
        static int zzJP = 10000;
    }

    /* loaded from: classes.dex */
    public static class zzb<T> implements zzpo<T> {
        @Override // com.google.android.gms.internal.zzpo
        public void zze(T t) {
        }
    }

    /* loaded from: classes.dex */
    public static class zzc extends zzql<zzje> {
        private final zzd zzJQ;
        private boolean zzJR;
        private final Object zzrU = new Object();

        public zzc(zzd zzdVar) {
            this.zzJQ = zzdVar;
        }

        public void release() {
            synchronized (this.zzrU) {
                if (this.zzJR) {
                    return;
                }
                this.zzJR = true;
                zza(new zzqk.zzc<zzje>(this) { // from class: com.google.android.gms.internal.zzjd.zzc.1
                    @Override // com.google.android.gms.internal.zzqk.zzc
                    /* renamed from: zzb */
                    public void zze(zzje zzjeVar) {
                        zzpf.v("Ending javascript session.");
                        ((zzjf) zzjeVar).zzhc();
                    }
                }, new zzqk.zzb());
                zza(new zzqk.zzc<zzje>() { // from class: com.google.android.gms.internal.zzjd.zzc.2
                    @Override // com.google.android.gms.internal.zzqk.zzc
                    /* renamed from: zzb */
                    public void zze(zzje zzjeVar) {
                        zzpf.v("Releasing engine reference.");
                        zzc.this.zzJQ.zzgZ();
                    }
                }, new zzqk.zza() { // from class: com.google.android.gms.internal.zzjd.zzc.3
                    @Override // com.google.android.gms.internal.zzqk.zza
                    public void run() {
                        zzc.this.zzJQ.zzgZ();
                    }
                });
            }
        }
    }

    /* loaded from: classes.dex */
    public static class zzd extends zzql<zzja> {
        private zzpo<zzja> zzJB;
        private final Object zzrU = new Object();
        private boolean zzJT = false;
        private int zzJU = 0;

        public zzd(zzpo<zzja> zzpoVar) {
            this.zzJB = zzpoVar;
        }

        public zzc zzgY() {
            final zzc zzcVar = new zzc(this);
            synchronized (this.zzrU) {
                zza(new zzqk.zzc<zzja>(this) { // from class: com.google.android.gms.internal.zzjd.zzd.1
                    @Override // com.google.android.gms.internal.zzqk.zzc
                    /* renamed from: zza */
                    public void zze(zzja zzjaVar) {
                        zzpf.v("Getting a new session for JS Engine.");
                        zzcVar.zzh(zzjaVar.zzgV());
                    }
                }, new zzqk.zza() { // from class: com.google.android.gms.internal.zzjd.zzd.2
                    @Override // com.google.android.gms.internal.zzqk.zza
                    public void run() {
                        zzpf.v("Rejecting reference for JS Engine.");
                        zzcVar.reject();
                    }
                });
                com.google.android.gms.common.internal.zzac.zzav(this.zzJU >= 0);
                this.zzJU++;
            }
            return zzcVar;
        }

        protected void zzgZ() {
            synchronized (this.zzrU) {
                com.google.android.gms.common.internal.zzac.zzav(this.zzJU >= 1);
                zzpf.v("Releasing 1 reference for JS Engine");
                this.zzJU--;
                zzhb();
            }
        }

        public void zzha() {
            synchronized (this.zzrU) {
                com.google.android.gms.common.internal.zzac.zzav(this.zzJU >= 0);
                zzpf.v("Releasing root reference. JS Engine will be destroyed once other references are released.");
                this.zzJT = true;
                zzhb();
            }
        }

        protected void zzhb() {
            synchronized (this.zzrU) {
                com.google.android.gms.common.internal.zzac.zzav(this.zzJU >= 0);
                if (this.zzJT && this.zzJU == 0) {
                    zzpf.v("No reference is left (including root). Cleaning up engine.");
                    zza(new zzqk.zzc<zzja>() { // from class: com.google.android.gms.internal.zzjd.zzd.3
                        @Override // com.google.android.gms.internal.zzqk.zzc
                        /* renamed from: zza */
                        public void zze(final zzja zzjaVar) {
                            com.google.android.gms.ads.internal.zzw.zzcX().runOnUiThread(new Runnable() { // from class: com.google.android.gms.internal.zzjd.zzd.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    zzd.this.zzJB.zze(zzjaVar);
                                    zzjaVar.destroy();
                                }
                            });
                        }
                    }, new zzqk.zzb());
                } else {
                    zzpf.v("There are still references to the engine. Not destroying.");
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class zze extends zzql<zzje> {
        private zzc zzJZ;

        public zze(zzc zzcVar) {
            this.zzJZ = zzcVar;
        }

        public void finalize() {
            this.zzJZ.release();
            this.zzJZ = null;
        }

        @Override // com.google.android.gms.internal.zzql
        public int getStatus() {
            return this.zzJZ.getStatus();
        }

        @Override // com.google.android.gms.internal.zzql
        public void reject() {
            this.zzJZ.reject();
        }

        @Override // com.google.android.gms.internal.zzql, com.google.android.gms.internal.zzqk
        public void zza(zzqk.zzc<zzje> zzcVar, zzqk.zza zzaVar) {
            this.zzJZ.zza(zzcVar, zzaVar);
        }

        @Override // com.google.android.gms.internal.zzql, com.google.android.gms.internal.zzqk
        /* renamed from: zzj */
        public void zzh(zzje zzjeVar) {
            this.zzJZ.zzh(zzjeVar);
        }
    }

    public zzjd(Context context, zzqc zzqcVar, String str) {
        this.zzrU = new Object();
        this.zzJD = 1;
        this.zzJz = str;
        this.mContext = context.getApplicationContext();
        this.zztM = zzqcVar;
        this.zzJA = new zzb();
        this.zzJB = new zzb();
    }

    public zzjd(Context context, zzqc zzqcVar, String str, zzpo<zzja> zzpoVar, zzpo<zzja> zzpoVar2) {
        this(context, zzqcVar, str);
        this.zzJA = zzpoVar;
        this.zzJB = zzpoVar2;
    }

    private zzd zza(zzaw zzawVar) {
        zzd zzdVar = new zzd(this.zzJB);
        com.google.android.gms.ads.internal.zzw.zzcX().runOnUiThread(new AnonymousClass1(zzawVar, zzdVar));
        return zzdVar;
    }

    protected zzja zza(Context context, zzqc zzqcVar, zzaw zzawVar) {
        return new zzjc(context, zzqcVar, zzawVar, null);
    }

    protected zzd zzb(zzaw zzawVar) {
        final zzd zza2 = zza(zzawVar);
        zza2.zza(new zzqk.zzc<zzja>() { // from class: com.google.android.gms.internal.zzjd.2
            @Override // com.google.android.gms.internal.zzqk.zzc
            /* renamed from: zza */
            public void zze(zzja zzjaVar) {
                synchronized (zzjd.this.zzrU) {
                    zzjd.this.zzJD = 0;
                    if (zzjd.this.zzJC != null && zza2 != zzjd.this.zzJC) {
                        zzpf.v("New JS engine is loaded, marking previous one as destroyable.");
                        zzjd.this.zzJC.zzha();
                    }
                    zzjd.this.zzJC = zza2;
                }
            }
        }, new zzqk.zza() { // from class: com.google.android.gms.internal.zzjd.3
            @Override // com.google.android.gms.internal.zzqk.zza
            public void run() {
                synchronized (zzjd.this.zzrU) {
                    zzjd.this.zzJD = 1;
                    zzpf.v("Failed loading new engine. Marking new engine destroyable.");
                    zza2.zzha();
                }
            }
        });
        return zza2;
    }

    public zzc zzc(zzaw zzawVar) {
        synchronized (this.zzrU) {
            if (this.zzJC != null && this.zzJC.getStatus() != -1) {
                if (this.zzJD == 0) {
                    return (zzjd.zzc) this.zzJC.zzgY();
                } else if (this.zzJD == 1) {
                    this.zzJD = 2;
                    zzb(zzawVar);
                    return (zzjd.zzc) this.zzJC.zzgY();
                } else if (this.zzJD == 2) {
                    return (zzjd.zzc) this.zzJC.zzgY();
                } else {
                    return (zzjd.zzc) this.zzJC.zzgY();
                }
            }
            this.zzJD = 2;
            zzd zzb2 = zzb(zzawVar);
            this.zzJC = zzb2;
            return (zzjd.zzc) zzb2.zzgY();
        }
    }

    public zzc zzgX() {
        return zzc((zzaw) null);
    }
}
