package com.google.android.gms.analytics.internal;

import android.util.Log;
import java.util.Map;

/* loaded from: classes.dex */
public class zzaf extends zzd {
    private static String zzafl = "3";
    private static String zzafm = "01VDIWEA?";
    private static zzaf zzafn;

    public zzaf(zzf zzfVar) {
        super(zzfVar);
    }

    public static zzaf zzpv() {
        return zzafn;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        synchronized (zzaf.class) {
            zzafn = this;
        }
    }

    public void zza(int i, String str, Object obj, Object obj2, Object obj3) {
        String str2 = G.loggingTag.get();
        if (Log.isLoggable(str2, i)) {
            Log.println(i, str2, zzc(str, obj, obj2, obj3));
        }
        if (i >= 5) {
            zzb(i, str, obj, obj2, obj3);
        }
    }

    public void zza(zzab zzabVar, String str) {
        if (str == null) {
            str = "no reason provided";
        }
        String zzabVar2 = zzabVar != null ? zzabVar.toString() : "no hit data";
        String valueOf = String.valueOf(str);
        zzd(valueOf.length() != 0 ? "Discarding hit. ".concat(valueOf) : new String("Discarding hit. "), zzabVar2);
    }

    public synchronized void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        com.google.android.gms.common.internal.zzac.zzC(str);
        if (i < 0) {
            i = 0;
        }
        if (i >= zzafm.length()) {
            i = zzafm.length() - 1;
        }
        char c = zzns().zzov() ? 'C' : 'c';
        String str2 = zzafl;
        char charAt = zzafm.charAt(i);
        String str3 = zze.VERSION;
        String valueOf = String.valueOf(zzc(str, zzn(obj), zzn(obj2), zzn(obj3)));
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 3 + String.valueOf(str3).length() + String.valueOf(valueOf).length());
        sb.append(str2);
        sb.append(charAt);
        sb.append(c);
        sb.append(str3);
        sb.append(":");
        sb.append(valueOf);
        String sb2 = sb.toString();
        if (sb2.length() > 1024) {
            sb2 = sb2.substring(0, 1024);
        }
        zzai zznF = zznp().zznF();
        if (zznF != null) {
            zznF.zzpH().zzbE(sb2);
        }
    }

    public void zzg(Map<String, String> map, String str) {
        String str2;
        if (str == null) {
            str = "no reason provided";
        }
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
            }
            str2 = sb.toString();
        } else {
            str2 = "no hit data";
        }
        String valueOf = String.valueOf(str);
        zzd(valueOf.length() != 0 ? "Discarding hit. ".concat(valueOf) : new String("Discarding hit. "), str2);
    }

    protected String zzn(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            obj = new Long(((Integer) obj).intValue());
        }
        if (!(obj instanceof Long)) {
            return obj instanceof Boolean ? String.valueOf(obj) : obj instanceof Throwable ? obj.getClass().getCanonicalName() : "-";
        }
        Long l = (Long) obj;
        int i = (Math.abs(l.longValue()) > 100L ? 1 : (Math.abs(l.longValue()) == 100L ? 0 : -1));
        String valueOf = String.valueOf(obj);
        if (i < 0) {
            return valueOf;
        }
        String str = valueOf.charAt(0) != '-' ? "" : "-";
        String valueOf2 = String.valueOf(Math.abs(l.longValue()));
        return str + Math.round(Math.pow(10.0d, valueOf2.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, valueOf2.length()) - 1.0d);
    }
}
