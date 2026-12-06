package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public abstract class zzgd {
    @zzlz
    public static final zzgd zzFw = new zzgd() { // from class: com.google.android.gms.internal.zzgd.1
        @Override // com.google.android.gms.internal.zzgd
        public String zzg(String str, String str2) {
            return str2;
        }
    };
    @zzlz
    public static final zzgd zzFx = new zzgd() { // from class: com.google.android.gms.internal.zzgd.2
        @Override // com.google.android.gms.internal.zzgd
        public String zzg(String str, String str2) {
            return str != null ? str : str2;
        }
    };
    @zzlz
    public static final zzgd zzFy = new zzgd() { // from class: com.google.android.gms.internal.zzgd.3
        private String zzV(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            int i = 0;
            int length = str.length();
            while (i < str.length() && str.charAt(i) == ',') {
                i++;
            }
            while (length > 0 && str.charAt(length - 1) == ',') {
                length--;
            }
            return (i == 0 && length == str.length()) ? str : str.substring(i, length);
        }

        @Override // com.google.android.gms.internal.zzgd
        public String zzg(String str, String str2) {
            String zzV = zzV(str);
            String zzV2 = zzV(str2);
            if (TextUtils.isEmpty(zzV)) {
                return zzV2;
            }
            if (TextUtils.isEmpty(zzV2)) {
                return zzV;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(zzV).length() + 1 + String.valueOf(zzV2).length());
            sb.append(zzV);
            sb.append(",");
            sb.append(zzV2);
            return sb.toString();
        }
    };

    public final void zza(Map<String, String> map, String str, String str2) {
        map.put(str, zzg(map.get(str), str2));
    }

    public abstract String zzg(String str, String str2);
}
