package com.google.android.gms.clearcut.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzaca;
import com.google.android.gms.internal.zzbtf;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class zzi implements ClearcutLogger.LogSampler {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    static Boolean zzaJH = null;
    final zza zzaJI;

    /* loaded from: classes.dex */
    static class zza {
        final ContentResolver mContentResolver;

        zza(Context context) {
            if (context == null || !zzaL(context)) {
                this.mContentResolver = null;
                return;
            }
            ContentResolver contentResolver = context.getContentResolver();
            this.mContentResolver = contentResolver;
            zzbtf.zzb(contentResolver, "gms:playlog:service:sampling_");
        }

        private static boolean zzaL(Context context) {
            if (zzi.zzaJH == null) {
                zzi.zzaJH = Boolean.valueOf(zzaca.zzbp(context).checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
            }
            return zzi.zzaJH.booleanValue();
        }

        String zzcH(String str) {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                return null;
            }
            String valueOf = String.valueOf("gms:playlog:service:sampling_");
            String valueOf2 = String.valueOf(str);
            return zzbtf.zza(contentResolver, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), (String) null);
        }

        long zzwJ() {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                return 0L;
            }
            return zzbtf.getLong(contentResolver, "android_id", 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zzb {
        public final String zzaJJ;
        public final long zzaJK;
        public final long zzaJL;

        public zzb(String str, long j, long j2) {
            this.zzaJJ = str;
            this.zzaJK = j;
            this.zzaJL = j2;
        }
    }

    public zzi() {
        this(new zza(null));
    }

    public zzi(Context context) {
        this(new zza(context));
    }

    zzi(zza zzaVar) {
        this.zzaJI = (zza) zzac.zzC(zzaVar);
    }

    static long zzM(long j) {
        return zzd.zzp(ByteBuffer.allocate(8).putLong(j).array());
    }

    static boolean zza(long j, long j2, long j3) {
        if (j2 >= 0 && j3 >= 0) {
            return j3 > 0 && zzk.zzf(j, j3) < j2;
        }
        StringBuilder sb = new StringBuilder(72);
        sb.append("negative values not supported: ");
        sb.append(j2);
        sb.append("/");
        sb.append(j3);
        throw new IllegalArgumentException(sb.toString());
    }

    static zzb zzcG(String str) {
        String str2;
        int i;
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(44);
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            i = indexOf + 1;
            str2 = substring;
        } else {
            str2 = "";
            i = 0;
        }
        int indexOf2 = str.indexOf(47, i);
        if (indexOf2 <= 0) {
            String valueOf = String.valueOf(str);
            Log.e("LogSamplerImpl", valueOf.length() != 0 ? "Failed to parse the rule: ".concat(valueOf) : new String("Failed to parse the rule: "));
            return null;
        }
        try {
            long parseLong = Long.parseLong(str.substring(i, indexOf2));
            long parseLong2 = Long.parseLong(str.substring(indexOf2 + 1));
            if (parseLong < 0 || parseLong2 < 0) {
                StringBuilder sb = new StringBuilder(72);
                sb.append("negative values not supported: ");
                sb.append(parseLong);
                sb.append("/");
                sb.append(parseLong2);
                Log.e("LogSamplerImpl", sb.toString());
                return null;
            }
            return new zzb(str2, parseLong, parseLong2);
        } catch (NumberFormatException e) {
            String valueOf2 = String.valueOf(str);
            Log.e("LogSamplerImpl", valueOf2.length() != 0 ? "parseLong() failed while parsing: ".concat(valueOf2) : new String("parseLong() failed while parsing: "), e);
            return null;
        }
    }

    static long zzd(String str, long j) {
        if (str == null || str.isEmpty()) {
            return zzM(j);
        }
        byte[] bytes = str.getBytes(UTF_8);
        ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 8);
        allocate.put(bytes);
        allocate.putLong(j);
        return zzd.zzp(allocate.array());
    }

    @Override // com.google.android.gms.clearcut.ClearcutLogger.LogSampler
    public boolean shouldLog(String str, int i) {
        if (str == null || str.isEmpty()) {
            str = i >= 0 ? String.valueOf(i) : null;
        }
        if (str == null) {
            return true;
        }
        long zzwJ = this.zzaJI.zzwJ();
        zzb zzcG = zzcG(this.zzaJI.zzcH(str));
        if (zzcG == null) {
            return true;
        }
        return zza(zzd(zzcG.zzaJJ, zzwJ), zzcG.zzaJK, zzcG.zzaJL);
    }
}
