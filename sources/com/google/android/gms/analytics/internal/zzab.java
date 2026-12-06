package com.google.android.gms.analytics.internal;

import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class zzab {
    private final Map<String, String> zzFE;
    private final List<zzo> zzaeZ;
    private final long zzafa;
    private final long zzafb;
    private final int zzafc;
    private final boolean zzafd;
    private final String zzafe;

    public zzab(zzc zzcVar, Map<String, String> map, long j, boolean z) {
        this(zzcVar, map, j, z, 0L, 0, null);
    }

    public zzab(zzc zzcVar, Map<String, String> map, long j, boolean z, long j2, int i) {
        this(zzcVar, map, j, z, j2, i, null);
    }

    public zzab(zzc zzcVar, Map<String, String> map, long j, boolean z, long j2, int i, List<zzo> list) {
        String zza;
        String zza2;
        com.google.android.gms.common.internal.zzac.zzC(zzcVar);
        com.google.android.gms.common.internal.zzac.zzC(map);
        this.zzafb = j;
        this.zzafd = z;
        this.zzafa = j2;
        this.zzafc = i;
        this.zzaeZ = list != null ? list : Collections.emptyList();
        this.zzafe = zzs(list);
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (zzm(entry.getKey()) && (zza2 = zza(zzcVar, entry.getKey())) != null) {
                hashMap.put(zza2, zzb(zzcVar, entry.getValue()));
            }
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            if (!zzm(entry2.getKey()) && (zza = zza(zzcVar, entry2.getKey())) != null) {
                hashMap.put(zza, zzb(zzcVar, entry2.getValue()));
            }
        }
        if (!TextUtils.isEmpty(this.zzafe)) {
            zzao.zzc(hashMap, "_v", this.zzafe);
            if (this.zzafe.equals("ma4.0.0") || this.zzafe.equals("ma4.0.1")) {
                hashMap.remove("adid");
            }
        }
        this.zzFE = Collections.unmodifiableMap(hashMap);
    }

    public static zzab zza(zzc zzcVar, zzab zzabVar, Map<String, String> map) {
        return new zzab(zzcVar, map, zzabVar.zzpp(), zzabVar.zzpr(), zzabVar.zzpo(), zzabVar.zzpn(), zzabVar.zzpq());
    }

    private static String zza(zzc zzcVar, Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        if (obj2.startsWith("&")) {
            obj2 = obj2.substring(1);
        }
        int length = obj2.length();
        if (length > 256) {
            obj2 = obj2.substring(0, 256);
            zzcVar.zzc("Hit param name is too long and will be trimmed", Integer.valueOf(length), obj2);
        }
        if (TextUtils.isEmpty(obj2)) {
            return null;
        }
        return obj2;
    }

    private static String zzb(zzc zzcVar, Object obj) {
        String obj2 = obj == null ? "" : obj.toString();
        int length = obj2.length();
        if (length > 8192) {
            String substring = obj2.substring(0, FragmentTransaction.TRANSIT_EXIT_MASK);
            zzcVar.zzc("Hit param value is too long and will be trimmed", Integer.valueOf(length), substring);
            return substring;
        }
        return obj2;
    }

    private static boolean zzm(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj.toString().startsWith("&");
    }

    private String zzs(String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdc(str);
        com.google.android.gms.common.internal.zzac.zzb(!str.startsWith("&"), "Short param name required");
        String str3 = this.zzFE.get(str);
        return str3 != null ? str3 : str2;
    }

    private static String zzs(List<zzo> list) {
        String str;
        if (list != null) {
            for (zzo zzoVar : list) {
                if ("appendVersion".equals(zzoVar.getId())) {
                    str = zzoVar.getValue();
                    break;
                }
            }
        }
        str = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ht=");
        stringBuffer.append(this.zzafb);
        if (this.zzafa != 0) {
            stringBuffer.append(", dbId=");
            stringBuffer.append(this.zzafa);
        }
        if (this.zzafc != 0) {
            stringBuffer.append(", appUID=");
            stringBuffer.append(this.zzafc);
        }
        ArrayList<String> arrayList = new ArrayList(this.zzFE.keySet());
        Collections.sort(arrayList);
        for (String str : arrayList) {
            stringBuffer.append(", ");
            stringBuffer.append(str);
            stringBuffer.append("=");
            stringBuffer.append(this.zzFE.get(str));
        }
        return stringBuffer.toString();
    }

    public Map<String, String> zzfN() {
        return this.zzFE;
    }

    public int zzpn() {
        return this.zzafc;
    }

    public long zzpo() {
        return this.zzafa;
    }

    public long zzpp() {
        return this.zzafb;
    }

    public List<zzo> zzpq() {
        return this.zzaeZ;
    }

    public boolean zzpr() {
        return this.zzafd;
    }

    public long zzps() {
        return zzao.zzbH(zzs("_s", "0"));
    }

    public String zzpt() {
        return zzs("_m", "");
    }
}
