package com.google.android.gms.internal;

import com.google.android.gms.internal.zzdk;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

@zzlz
/* loaded from: classes.dex */
public class zzdp {
    private final int zzyH;
    private final zzdj zzyJ;
    private String zzyR;
    private String zzyS;
    private final boolean zzyT = false;
    private final int zzyU;
    private final int zzyV;

    /* loaded from: classes.dex */
    public class zza implements Comparator<zzdi> {
        public zza(zzdp zzdpVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: zza */
        public int compare(zzdi zzdiVar, zzdi zzdiVar2) {
            if (zzdiVar.zzez() < zzdiVar2.zzez()) {
                return -1;
            }
            if (zzdiVar.zzez() > zzdiVar2.zzez()) {
                return 1;
            }
            if (zzdiVar.zzey() < zzdiVar2.zzey()) {
                return -1;
            }
            if (zzdiVar.zzey() > zzdiVar2.zzey()) {
                return 1;
            }
            float zzeB = (zzdiVar.zzeB() - zzdiVar.zzez()) * (zzdiVar.zzeA() - zzdiVar.zzey());
            float zzeB2 = (zzdiVar2.zzeB() - zzdiVar2.zzez()) * (zzdiVar2.zzeA() - zzdiVar2.zzey());
            if (zzeB > zzeB2) {
                return -1;
            }
            return zzeB < zzeB2 ? 1 : 0;
        }
    }

    public zzdp(int i, int i2, int i3) {
        this.zzyH = i;
        if (i2 > 64 || i2 < 0) {
            this.zzyU = 64;
        } else {
            this.zzyU = i2;
        }
        if (i3 < 1) {
            this.zzyV = 1;
        } else {
            this.zzyV = i3;
        }
        this.zzyJ = new zzdo(this.zzyU);
    }

    String zza(String str, char c) {
        StringBuilder sb = new StringBuilder(str);
        int i = 1;
        boolean z = false;
        while (true) {
            int i2 = i + 2;
            if (i2 > sb.length()) {
                break;
            }
            if (sb.charAt(i) == '\'') {
                if (sb.charAt(i - 1) != c) {
                    int i3 = i + 1;
                    if ((sb.charAt(i3) == 's' || sb.charAt(i3) == 'S') && (i2 == sb.length() || sb.charAt(i2) == c)) {
                        sb.insert(i, c);
                        i = i2;
                        z = true;
                    }
                }
                sb.setCharAt(i, c);
                z = true;
            }
            i++;
        }
        if (z) {
            return sb.toString();
        }
        return null;
    }

    public String zza(ArrayList<String> arrayList, ArrayList<zzdi> arrayList2) {
        Collections.sort(arrayList2, new zza(this));
        HashSet<String> hashSet = new HashSet<>();
        for (int i = 0; i < arrayList2.size() && zza(Normalizer.normalize(arrayList.get(arrayList2.get(i).zzeC()), Normalizer.Form.NFKC).toLowerCase(Locale.US), hashSet); i++) {
        }
        zzdk.zza zzaVar = new zzdk.zza();
        this.zzyR = "";
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                zzaVar.write(this.zzyJ.zzE(it.next()));
            } catch (IOException e) {
                zzpf.e("Error while writing hash to byteStream", e);
            }
        }
        return zzaVar.toString();
    }

    boolean zza(String str, HashSet<String> hashSet) {
        boolean z;
        String zza2;
        String[] split = str.split("\n");
        if (split.length == 0) {
            return true;
        }
        for (String str2 : split) {
            if (str2.indexOf("'") != -1 && (zza2 = zza(str2, ' ')) != null) {
                this.zzyS = zza2;
                str2 = zza2;
            }
            String[] zzd = zzdl.zzd(str2, true);
            if (zzd.length >= this.zzyV) {
                for (int i = 0; i < zzd.length; i++) {
                    String str3 = "";
                    int i2 = 0;
                    while (true) {
                        if (i2 >= this.zzyV) {
                            z = true;
                            break;
                        }
                        int i3 = i + i2;
                        if (i3 >= zzd.length) {
                            z = false;
                            break;
                        }
                        if (i2 > 0) {
                            str3 = String.valueOf(str3).concat(" ");
                        }
                        String valueOf = String.valueOf(str3);
                        String valueOf2 = String.valueOf(zzd[i3]);
                        str3 = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                        i2++;
                    }
                    if (!z) {
                        break;
                    }
                    hashSet.add(str3);
                    if (hashSet.size() >= this.zzyH) {
                        return false;
                    }
                }
                if (hashSet.size() >= this.zzyH) {
                    return false;
                }
            }
        }
        return true;
    }
}
