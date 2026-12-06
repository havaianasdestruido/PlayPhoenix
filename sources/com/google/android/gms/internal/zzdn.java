package com.google.android.gms.internal;

import java.util.PriorityQueue;

@zzlz
/* loaded from: classes.dex */
public class zzdn {

    /* loaded from: classes.dex */
    public static class zza {
        final long value;
        final String zzyN;
        final int zzyO;

        zza(long j, String str, int i) {
            this.value = j;
            this.zzyN = str;
            this.zzyO = i;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return zzaVar.value == this.value && zzaVar.zzyO == this.zzyO;
        }

        public int hashCode() {
            return (int) this.value;
        }
    }

    static long zza(int i, int i2, long j, long j2, long j3) {
        return ((((((j + 1073807359) - ((j2 * ((i + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * j3) % 1073807359) + ((i2 + 2147483647L) % 1073807359)) % 1073807359;
    }

    static String zza(String[] strArr, int i, int i2) {
        int i3 = i2 + i;
        if (strArr.length < i3) {
            zzpf.e("Unable to construct shingle");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i4 = i3 - 1;
            if (i >= i4) {
                stringBuffer.append(strArr[i4]);
                return stringBuffer.toString();
            }
            stringBuffer.append(strArr[i]);
            stringBuffer.append(' ');
            i++;
        }
    }

    static void zza(int i, long j, String str, int i2, PriorityQueue<zza> priorityQueue) {
        zza zzaVar = new zza(j, str, i2);
        if ((priorityQueue.size() != i || (priorityQueue.peek().zzyO <= zzaVar.zzyO && priorityQueue.peek().value <= zzaVar.value)) && !priorityQueue.contains(zzaVar)) {
            priorityQueue.add(zzaVar);
            if (priorityQueue.size() > i) {
                priorityQueue.poll();
            }
        }
    }

    public static void zza(String[] strArr, int i, int i2, PriorityQueue<zza> priorityQueue) {
        if (strArr.length < i2) {
            zza(i, zzb(strArr, 0, strArr.length), zza(strArr, 0, strArr.length), strArr.length, priorityQueue);
            return;
        }
        long zzb = zzb(strArr, 0, i2);
        zza(i, zzb, zza(strArr, 0, i2), i2, priorityQueue);
        long zzc = zzc(16785407L, i2 - 1);
        long j = zzb;
        int i3 = 1;
        while (i3 < (strArr.length - i2) + 1) {
            long zza2 = zza(zzdl.zzG(strArr[i3 - 1]), zzdl.zzG(strArr[(i3 + i2) - 1]), j, zzc, 16785407L);
            zza(i, zza2, zza(strArr, i3, i2), strArr.length, priorityQueue);
            i3++;
            j = zza2;
        }
    }

    private static long zzb(String[] strArr, int i, int i2) {
        long zzG = (zzdl.zzG(strArr[i]) + 2147483647L) % 1073807359;
        for (int i3 = i + 1; i3 < i + i2; i3++) {
            zzG = (((zzG * 16785407) % 1073807359) + ((zzdl.zzG(strArr[i3]) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return zzG;
    }

    static long zzc(long j, int i) {
        if (i == 0) {
            return 1L;
        }
        if (i == 1) {
            return j;
        }
        return (i % 2 == 0 ? zzc((j * j) % 1073807359, i / 2) : j * (zzc((j * j) % 1073807359, i / 2) % 1073807359)) % 1073807359;
    }
}
