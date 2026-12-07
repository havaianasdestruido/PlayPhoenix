package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfw extends zzcfz<zzcfw> {
    public zzd FM;
    public zzb FQ;
    public zza FR;
    public zzc FS;
    public String zzUz = "";
    public int FN = 0;
    public String FO = "";
    public String FP = "";

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        public String FT = "";

        public zza() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.FT;
            return (str == null || str.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(1, this.FT);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                String str = this.FT;
                if (str == null) {
                    if (zzaVar.FT != null) {
                        return false;
                    }
                } else if (!str.equals(zzaVar.FT)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzaVar.Gh == null || zzaVar.Gh.isEmpty() : this.Gh.equals(zzaVar.Gh);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (getClass().getName().hashCode() + 527) * 31;
            String str = this.FT;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode2 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.FT;
            if (str != null && !str.equals("")) {
                zzcfyVar.zzu(1, this.FT);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzaZ */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.FT = zzcfxVar.readString();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzcfz<zzb> {
        public String FU = "";

        public zzb() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.FU;
            return (str == null || str.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(1, this.FU);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zzb) {
                zzb zzbVar = (zzb) obj;
                String str = this.FU;
                if (str == null) {
                    if (zzbVar.FU != null) {
                        return false;
                    }
                } else if (!str.equals(zzbVar.FU)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzbVar.Gh == null || zzbVar.Gh.isEmpty() : this.Gh.equals(zzbVar.Gh);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (getClass().getName().hashCode() + 527) * 31;
            String str = this.FU;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode2 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.FU;
            if (str != null && !str.equals("")) {
                zzcfyVar.zzu(1, this.FU);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzba */
        public zzb mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.FU = zzcfxVar.readString();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzcfz<zzc> {
        public int[] FV = zzcgj.Gv;

        public zzc() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int[] iArr = this.FV;
            if (iArr == null || iArr.length <= 0) {
                return computeSerializedSize;
            }
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.FV;
                if (i >= iArr2.length) {
                    return computeSerializedSize + i2 + (iArr2.length * 1);
                }
                i2 += zzcfy.zzBC(iArr2[i]);
                i++;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zzc) {
                zzc zzcVar = (zzc) obj;
                if (zzcge.equals(this.FV, zzcVar.FV)) {
                    return (this.Gh == null || this.Gh.isEmpty()) ? zzcVar.Gh == null || zzcVar.Gh.isEmpty() : this.Gh.equals(zzcVar.Gh);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            return ((((getClass().getName().hashCode() + 527) * 31) + zzcge.hashCode(this.FV)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            int[] iArr = this.FV;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.FV;
                    if (i >= iArr2.length) {
                        break;
                    }
                    zzcfyVar.zzaa(1, iArr2[i]);
                    i++;
                }
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzbb */
        public zzc mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 8) {
                    int zzb = zzcgj.zzb(zzcfxVar, 8);
                    int[] iArr = this.FV;
                    int length = iArr == null ? 0 : iArr.length;
                    int i = zzb + length;
                    int[] iArr2 = new int[i];
                    if (length != 0) {
                        System.arraycopy(this.FV, 0, iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        iArr2[length] = zzcfxVar.zzamN();
                        zzcfxVar.zzamJ();
                        length++;
                    }
                    iArr2[length] = zzcfxVar.zzamN();
                    this.FV = iArr2;
                } else if (zzamJ == 10) {
                    int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                    int position = zzcfxVar.getPosition();
                    int i2 = 0;
                    while (zzcfxVar.zzamX() > 0) {
                        zzcfxVar.zzamN();
                        i2++;
                    }
                    zzcfxVar.zzBy(position);
                    int[] iArr3 = this.FV;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = i2 + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(this.FV, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        iArr4[length2] = zzcfxVar.zzamN();
                        length2++;
                    }
                    this.FV = iArr4;
                    zzcfxVar.zzBx(zzBw);
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzd extends zzcfz<zzd> {
        public int type = 0;
        public int FW = 0;
        public String zzba = "";

        public zzd() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.type;
            if (i != 0) {
                computeSerializedSize += zzcfy.zzac(1, i);
            }
            int i2 = this.FW;
            if (i2 != 0) {
                computeSerializedSize += zzcfy.zzac(2, i2);
            }
            String str = this.zzba;
            return (str == null || str.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(3, this.zzba);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zzd) {
                zzd zzdVar = (zzd) obj;
                if (this.type == zzdVar.type && this.FW == zzdVar.FW) {
                    String str = this.zzba;
                    if (str == null) {
                        if (zzdVar.zzba != null) {
                            return false;
                        }
                    } else if (!str.equals(zzdVar.zzba)) {
                        return false;
                    }
                    return (this.Gh == null || this.Gh.isEmpty()) ? zzdVar.Gh == null || zzdVar.Gh.isEmpty() : this.Gh.equals(zzdVar.Gh);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (((((getClass().getName().hashCode() + 527) * 31) + this.type) * 31) + this.FW) * 31;
            String str = this.zzba;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode2 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            int i = this.type;
            if (i != 0) {
                zzcfyVar.zzaa(1, i);
            }
            int i2 = this.FW;
            if (i2 != 0) {
                zzcfyVar.zzaa(2, i2);
            }
            String str = this.zzba;
            if (str != null && !str.equals("")) {
                zzcfyVar.zzu(3, this.zzba);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzbc */
        public zzd mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 8) {
                    int zzamN = zzcfxVar.zzamN();
                    if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3) {
                        this.type = zzamN;
                    }
                } else if (zzamJ == 16) {
                    this.FW = zzcfxVar.zzamN();
                } else if (zzamJ == 26) {
                    this.zzba = zzcfxVar.readString();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    public zzcfw() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        String str = this.zzUz;
        if (str != null && !str.equals("")) {
            computeSerializedSize += zzcfy.zzv(1, this.zzUz);
        }
        zzd zzdVar = this.FM;
        if (zzdVar != null) {
            computeSerializedSize += zzcfy.zzc(2, zzdVar);
        }
        int i = this.FN;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(3, i);
        }
        String str2 = this.FO;
        if (str2 != null && !str2.equals("")) {
            computeSerializedSize += zzcfy.zzv(4, this.FO);
        }
        String str3 = this.FP;
        if (str3 != null && !str3.equals("")) {
            computeSerializedSize += zzcfy.zzv(5, this.FP);
        }
        zzb zzbVar = this.FQ;
        if (zzbVar != null) {
            computeSerializedSize += zzcfy.zzc(6, zzbVar);
        }
        zza zzaVar = this.FR;
        if (zzaVar != null) {
            computeSerializedSize += zzcfy.zzc(7, zzaVar);
        }
        zzc zzcVar = this.FS;
        return zzcVar != null ? computeSerializedSize + zzcfy.zzc(8, zzcVar) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfw) {
            zzcfw zzcfwVar = (zzcfw) obj;
            String str = this.zzUz;
            if (str == null) {
                if (zzcfwVar.zzUz != null) {
                    return false;
                }
            } else if (!str.equals(zzcfwVar.zzUz)) {
                return false;
            }
            zzd zzdVar = this.FM;
            if (zzdVar == null) {
                if (zzcfwVar.FM != null) {
                    return false;
                }
            } else if (!zzdVar.equals(zzcfwVar.FM)) {
                return false;
            }
            if (this.FN != zzcfwVar.FN) {
                return false;
            }
            String str2 = this.FO;
            if (str2 == null) {
                if (zzcfwVar.FO != null) {
                    return false;
                }
            } else if (!str2.equals(zzcfwVar.FO)) {
                return false;
            }
            String str3 = this.FP;
            if (str3 == null) {
                if (zzcfwVar.FP != null) {
                    return false;
                }
            } else if (!str3.equals(zzcfwVar.FP)) {
                return false;
            }
            zzb zzbVar = this.FQ;
            if (zzbVar == null) {
                if (zzcfwVar.FQ != null) {
                    return false;
                }
            } else if (!zzbVar.equals(zzcfwVar.FQ)) {
                return false;
            }
            zza zzaVar = this.FR;
            if (zzaVar == null) {
                if (zzcfwVar.FR != null) {
                    return false;
                }
            } else if (!zzaVar.equals(zzcfwVar.FR)) {
                return false;
            }
            zzc zzcVar = this.FS;
            if (zzcVar == null) {
                if (zzcfwVar.FS != null) {
                    return false;
                }
            } else if (!zzcVar.equals(zzcfwVar.FS)) {
                return false;
            }
            return (this.Gh == null || this.Gh.isEmpty()) ? zzcfwVar.Gh == null || zzcfwVar.Gh.isEmpty() : this.Gh.equals(zzcfwVar.Gh);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.zzUz;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        zzd zzdVar = this.FM;
        int hashCode3 = (((hashCode2 + (zzdVar == null ? 0 : zzdVar.hashCode())) * 31) + this.FN) * 31;
        String str2 = this.FO;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.FP;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        zzb zzbVar = this.FQ;
        int hashCode6 = (hashCode5 + (zzbVar == null ? 0 : zzbVar.hashCode())) * 31;
        zza zzaVar = this.FR;
        int hashCode7 = (hashCode6 + (zzaVar == null ? 0 : zzaVar.hashCode())) * 31;
        zzc zzcVar = this.FS;
        int hashCode8 = (hashCode7 + (zzcVar == null ? 0 : zzcVar.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode8 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        String str = this.zzUz;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(1, this.zzUz);
        }
        zzd zzdVar = this.FM;
        if (zzdVar != null) {
            zzcfyVar.zza(2, zzdVar);
        }
        int i = this.FN;
        if (i != 0) {
            zzcfyVar.zzaa(3, i);
        }
        String str2 = this.FO;
        if (str2 != null && !str2.equals("")) {
            zzcfyVar.zzu(4, this.FO);
        }
        String str3 = this.FP;
        if (str3 != null && !str3.equals("")) {
            zzcfyVar.zzu(5, this.FP);
        }
        zzb zzbVar = this.FQ;
        if (zzbVar != null) {
            zzcfyVar.zza(6, zzbVar);
        }
        zza zzaVar = this.FR;
        if (zzaVar != null) {
            zzcfyVar.zza(7, zzaVar);
        }
        zzc zzcVar = this.FS;
        if (zzcVar != null) {
            zzcfyVar.zza(8, zzcVar);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaY */
    public zzcfw mergeFrom(zzcfx zzcfxVar) throws IOException {
        zzcgg zzcggVar = null;
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ != 10) {
                if (zzamJ == 18) {
                    if (this.FM == null) {
                        this.FM = new zzd();
                    }
                    zzcggVar = this.FM;
                } else if (zzamJ == 24) {
                    this.FN = zzcfxVar.zzamN();
                } else if (zzamJ == 34) {
                    this.FO = zzcfxVar.readString();
                } else if (zzamJ == 42) {
                    this.FP = zzcfxVar.readString();
                } else if (zzamJ == 50) {
                    if (this.FQ == null) {
                        this.FQ = new zzb();
                    }
                    zzcggVar = this.FQ;
                } else if (zzamJ == 58) {
                    if (this.FR == null) {
                        this.FR = new zza();
                    }
                    zzcggVar = this.FR;
                } else if (zzamJ == 66) {
                    if (this.FS == null) {
                        this.FS = new zzc();
                    }
                    zzcggVar = this.FS;
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
                zzcfxVar.zza(zzcggVar);
            } else {
                this.zzUz = zzcfxVar.readString();
            }
        }
    }
}
