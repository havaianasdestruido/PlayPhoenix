package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcet extends zzcfz<zzcet> {
    public int DQ = 0;
    public long DR = 0;
    public int[] DS = zzcgj.Gv;

    public zzcet() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.DQ;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        long j = this.DR;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(2, j);
        }
        int[] iArr = this.DS;
        if (iArr == null || iArr.length <= 0) {
            return computeSerializedSize;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.DS;
            if (i2 >= iArr2.length) {
                return computeSerializedSize + i3 + (iArr2.length * 1);
            }
            i3 += zzcfy.zzBC(iArr2[i2]);
            i2++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcet) {
            zzcet zzcetVar = (zzcet) obj;
            if (this.DQ == zzcetVar.DQ && this.DR == zzcetVar.DR && zzcge.equals(this.DS, zzcetVar.DS)) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcetVar.Gh == null || zzcetVar.Gh.isEmpty() : this.Gh.equals(zzcetVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + zzcge.hashCode(this.DS)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        long j = this.DR;
        if (j != 0) {
            zzcfyVar.zzf(2, j);
        }
        int[] iArr = this.DS;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.DS;
                if (i2 >= iArr2.length) {
                    break;
                }
                zzcfyVar.zzaa(3, iArr2[i2]);
                i2++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzao */
    public zzcet mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3) {
                    this.DQ = zzamN;
                }
            } else if (zzamJ == 16) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                int zzb = zzcgj.zzb(zzcfxVar, 24);
                int[] iArr = new int[zzb];
                int i = 0;
                for (int i2 = 0; i2 < zzb; i2++) {
                    if (i2 != 0) {
                        zzcfxVar.zzamJ();
                    }
                    int zzamN2 = zzcfxVar.zzamN();
                    if (zzamN2 != -1000) {
                        switch (zzamN2) {
                        }
                    }
                    iArr[i] = zzamN2;
                    i++;
                }
                if (i != 0) {
                    int[] iArr2 = this.DS;
                    int length = iArr2 == null ? 0 : iArr2.length;
                    if (length == 0 && i == zzb) {
                        this.DS = iArr;
                    } else {
                        int[] iArr3 = new int[length + i];
                        if (length != 0) {
                            System.arraycopy(this.DS, 0, iArr3, 0, length);
                        }
                        System.arraycopy(iArr, 0, iArr3, length, i);
                        this.DS = iArr3;
                    }
                }
            } else if (zzamJ == 26) {
                int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                int position = zzcfxVar.getPosition();
                int i3 = 0;
                while (zzcfxVar.zzamX() > 0) {
                    int zzamN3 = zzcfxVar.zzamN();
                    if (zzamN3 != -1000) {
                        switch (zzamN3) {
                        }
                    }
                    i3++;
                }
                if (i3 != 0) {
                    zzcfxVar.zzBy(position);
                    int[] iArr4 = this.DS;
                    int length2 = iArr4 == null ? 0 : iArr4.length;
                    int[] iArr5 = new int[i3 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.DS, 0, iArr5, 0, length2);
                    }
                    while (zzcfxVar.zzamX() > 0) {
                        int zzamN4 = zzcfxVar.zzamN();
                        if (zzamN4 != -1000) {
                            switch (zzamN4) {
                            }
                        }
                        iArr5[length2] = zzamN4;
                        length2++;
                    }
                    this.DS = iArr5;
                }
                zzcfxVar.zzBx(zzBw);
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
