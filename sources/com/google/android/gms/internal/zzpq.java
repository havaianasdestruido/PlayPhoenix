package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzn;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Callable;

@zzlz
/* loaded from: classes.dex */
public class zzpq {
    private static zzm zzXU;
    private static final Object zzXV = new Object();
    public static final zza<Void> zzXW = new zza<Void>() { // from class: com.google.android.gms.internal.zzpq.1
        @Override // com.google.android.gms.internal.zzpq.zza
        public /* bridge */ /* synthetic */ Void zzh(InputStream inputStream) {
            return null;
        }

        @Override // com.google.android.gms.internal.zzpq.zza
        public /* bridge */ /* synthetic */ Void zzjo() {
            return null;
        }
    };

    /* loaded from: classes.dex */
    public interface zza<T> {
        T zzh(InputStream inputStream);

        T zzjo();
    }

    /* loaded from: classes.dex */
    private static class zzb<T> extends zzl<InputStream> {
        private final zzpq.zza<T> zzYa;
        private final zzn.zzb<T> zzaF;

        public zzb(String str, final zzpq.zza<T> zzaVar, final zzn.zzb<T> zzbVar) {
            super(0, str, new zzn.zza() { // from class: com.google.android.gms.internal.zzpq.zzb.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.internal.zzn.zza
                public void zze(zzs zzsVar) {
                    zzbVar.zzb(zzaVar.zzjo());
                }
            });
            this.zzYa = zzaVar;
            this.zzaF = zzbVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzl
        public zzn<InputStream> zza(zzj zzjVar) {
            return zzn.zza(new ByteArrayInputStream(zzjVar.data), zzy.zzb(zzjVar));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzl
        /* renamed from: zzi */
        public void zza(final InputStream inputStream) {
            final zzqh zza = zzpi.zza(new Callable<T>() { // from class: com.google.android.gms.internal.zzpq.zzb.2
                @Override // java.util.concurrent.Callable
                public T call() {
                    return (T) zzb.this.zzYa.zzh(inputStream);
                }
            });
            zza.zzd(new Runnable() { // from class: com.google.android.gms.internal.zzpq.zzb.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzb.this.zzaF.zzb(zza.get());
                    } catch (Exception e) {
                        zzpf.e("Error occured while dispatching http response in getter.", e);
                        com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "HttpGetter.deliverResponse.1");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zzc<T> extends zzqe<T> implements zzn.zzb<T> {
        private zzc(zzpq zzpqVar) {
        }

        @Override // com.google.android.gms.internal.zzn.zzb
        public void zzb(T t) {
            super.zzi(t);
        }
    }

    public zzpq(Context context) {
        zzZ(context);
    }

    private static zzm zzZ(Context context) {
        zzm zzmVar;
        synchronized (zzXV) {
            if (zzXU == null) {
                zzXU = zzad.zza(context.getApplicationContext());
            }
            zzmVar = zzXU;
        }
        return zzmVar;
    }

    public zzqh<String> zza(int i, final String str, final Map<String, String> map, final byte[] bArr) {
        final zzc zzcVar = new zzc();
        zzXU.zze(new zzac(this, i, str, zzcVar, new zzn.zza(this) { // from class: com.google.android.gms.internal.zzpq.2
            @Override // com.google.android.gms.internal.zzn.zza
            public void zze(zzs zzsVar) {
                String str2 = str;
                String valueOf = String.valueOf(zzsVar.toString());
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(valueOf).length());
                sb.append("Failed to load URL: ");
                sb.append(str2);
                sb.append("\n");
                sb.append(valueOf);
                zzpf.w(sb.toString());
                zzcVar.zzb(null);
            }
        }) { // from class: com.google.android.gms.internal.zzpq.3
            @Override // com.google.android.gms.internal.zzl
            public Map<String, String> getHeaders() throws com.google.android.gms.internal.zza {
                Map<String, String> map2 = map;
                return map2 == null ? super.getHeaders() : map2;
            }

            @Override // com.google.android.gms.internal.zzl
            public byte[] zzm() throws com.google.android.gms.internal.zza {
                byte[] bArr2 = bArr;
                return bArr2 == null ? super.zzm() : bArr2;
            }
        });
        return zzcVar;
    }

    public <T> zzqh<T> zza(String str, zza<T> zzaVar) {
        zzc zzcVar = new zzc();
        zzXU.zze(new zzb(str, zzaVar, zzcVar));
        return zzcVar;
    }

    public zzqh<String> zzc(String str, Map<String, String> map) {
        return zza(0, str, map, null);
    }
}
