package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class zzv {
    protected static final Comparator<byte[]> zzau = new Comparator<byte[]>() { // from class: com.google.android.gms.internal.zzv.1
        @Override // java.util.Comparator
        /* renamed from: zza */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };
    private List<byte[]> zzaq = new LinkedList();
    private List<byte[]> zzar = new ArrayList(64);
    private int zzas = 0;
    private final int zzat;

    public zzv(int i) {
        this.zzat = i;
    }

    private synchronized void zzt() {
        while (this.zzas > this.zzat) {
            byte[] remove = this.zzaq.remove(0);
            this.zzar.remove(remove);
            this.zzas -= remove.length;
        }
    }

    public synchronized void zza(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.zzat) {
                this.zzaq.add(bArr);
                int binarySearch = Collections.binarySearch(this.zzar, bArr, zzau);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.zzar.add(binarySearch, bArr);
                this.zzas += bArr.length;
                zzt();
            }
        }
    }

    public synchronized byte[] zzb(int i) {
        for (int i2 = 0; i2 < this.zzar.size(); i2++) {
            byte[] bArr = this.zzar.get(i2);
            if (bArr.length >= i) {
                this.zzas -= bArr.length;
                this.zzar.remove(i2);
                this.zzaq.remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }
}
