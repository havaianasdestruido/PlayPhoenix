package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcew extends zzcfz<zzcew> {
    public static final zzcga<zzcew, zzcew> Eb = zzcga.zza(11, zzcew.class, 855033290L);
    private static final zzcew[] Ec = new zzcew[0];
    public String Ed;
    public zzcez Ee;
    public int Ef;
    public int Eg;
    public int Eh;
    public zzcfo Ei;
    public zzcex Ej;
    public String[] Ek;
    public zzcfd El;

    public zzcew() {
        zzamC();
    }

    public static zzcew zzao(byte[] bArr) throws zzcgf {
        return (zzcew) zzcgg.zza(new zzcew(), bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        String str = this.Ed;
        if (str != null && !str.equals("")) {
            computeSerializedSize += zzcfy.zzv(1, this.Ed);
        }
        zzcez zzcezVar = this.Ee;
        if (zzcezVar != null) {
            computeSerializedSize += zzcfy.zzc(2, zzcezVar);
        }
        int i = this.Ef;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(4, i);
        }
        int i2 = this.Eg;
        if (i2 != 0) {
            computeSerializedSize += zzcfy.zzac(5, i2);
        }
        int i3 = this.Eh;
        if (i3 != 0) {
            computeSerializedSize += zzcfy.zzac(6, i3);
        }
        zzcfo zzcfoVar = this.Ei;
        if (zzcfoVar != null) {
            computeSerializedSize += zzcfy.zzc(7, zzcfoVar);
        }
        zzcex zzcexVar = this.Ej;
        if (zzcexVar != null) {
            computeSerializedSize += zzcfy.zzc(8, zzcexVar);
        }
        String[] strArr = this.Ek;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                String[] strArr2 = this.Ek;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i4];
                if (str2 != null) {
                    i6++;
                    i5 += zzcfy.zzmU(str2);
                }
                i4++;
            }
            computeSerializedSize = computeSerializedSize + i5 + (i6 * 1);
        }
        zzcfd zzcfdVar = this.El;
        return zzcfdVar != null ? computeSerializedSize + zzcfy.zzc(10, zzcfdVar) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcew) {
            zzcew zzcewVar = (zzcew) obj;
            String str = this.Ed;
            if (str == null) {
                if (zzcewVar.Ed != null) {
                    return false;
                }
            } else if (!str.equals(zzcewVar.Ed)) {
                return false;
            }
            zzcez zzcezVar = this.Ee;
            if (zzcezVar == null) {
                if (zzcewVar.Ee != null) {
                    return false;
                }
            } else if (!zzcezVar.equals(zzcewVar.Ee)) {
                return false;
            }
            if (this.Ef == zzcewVar.Ef && this.Eg == zzcewVar.Eg && this.Eh == zzcewVar.Eh) {
                zzcfo zzcfoVar = this.Ei;
                if (zzcfoVar == null) {
                    if (zzcewVar.Ei != null) {
                        return false;
                    }
                } else if (!zzcfoVar.equals(zzcewVar.Ei)) {
                    return false;
                }
                zzcex zzcexVar = this.Ej;
                if (zzcexVar == null) {
                    if (zzcewVar.Ej != null) {
                        return false;
                    }
                } else if (!zzcexVar.equals(zzcewVar.Ej)) {
                    return false;
                }
                if (zzcge.equals(this.Ek, zzcewVar.Ek)) {
                    zzcfd zzcfdVar = this.El;
                    if (zzcfdVar == null) {
                        if (zzcewVar.El != null) {
                            return false;
                        }
                    } else if (!zzcfdVar.equals(zzcewVar.El)) {
                        return false;
                    }
                    return (this.Gh == null || this.Gh.isEmpty()) ? zzcewVar.Gh == null || zzcewVar.Gh.isEmpty() : this.Gh.equals(zzcewVar.Gh);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.Ed;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        zzcez zzcezVar = this.Ee;
        int hashCode3 = (((((((hashCode2 + (zzcezVar == null ? 0 : zzcezVar.hashCode())) * 31) + this.Ef) * 31) + this.Eg) * 31) + this.Eh) * 31;
        zzcfo zzcfoVar = this.Ei;
        int hashCode4 = (hashCode3 + (zzcfoVar == null ? 0 : zzcfoVar.hashCode())) * 31;
        zzcex zzcexVar = this.Ej;
        int hashCode5 = (((hashCode4 + (zzcexVar == null ? 0 : zzcexVar.hashCode())) * 31) + zzcge.hashCode(this.Ek)) * 31;
        zzcfd zzcfdVar = this.El;
        int hashCode6 = (hashCode5 + (zzcfdVar == null ? 0 : zzcfdVar.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode6 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        String str = this.Ed;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(1, this.Ed);
        }
        zzcez zzcezVar = this.Ee;
        if (zzcezVar != null) {
            zzcfyVar.zza(2, zzcezVar);
        }
        int i = this.Ef;
        if (i != 0) {
            zzcfyVar.zzaa(4, i);
        }
        int i2 = this.Eg;
        if (i2 != 0) {
            zzcfyVar.zzaa(5, i2);
        }
        int i3 = this.Eh;
        if (i3 != 0) {
            zzcfyVar.zzaa(6, i3);
        }
        zzcfo zzcfoVar = this.Ei;
        if (zzcfoVar != null) {
            zzcfyVar.zza(7, zzcfoVar);
        }
        zzcex zzcexVar = this.Ej;
        if (zzcexVar != null) {
            zzcfyVar.zza(8, zzcexVar);
        }
        String[] strArr = this.Ek;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.Ek;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i4];
                if (str2 != null) {
                    zzcfyVar.zzu(9, str2);
                }
                i4++;
            }
        }
        zzcfd zzcfdVar = this.El;
        if (zzcfdVar != null) {
            zzcfyVar.zza(10, zzcfdVar);
        }
        super.writeTo(zzcfyVar);
    }

    public zzcew zzamC() {
        this.Ed = "";
        this.Ee = null;
        this.Ef = 0;
        this.Eg = 0;
        this.Eh = 0;
        this.Ei = null;
        this.Ej = null;
        this.Ek = zzcgj.GA;
        this.El = null;
        this.Gh = null;
        this.Gq = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzas */
    public zzcew mergeFrom(zzcfx zzcfxVar) throws IOException {
        zzcgg zzcggVar = null;
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ != 10) {
                if (zzamJ == 18) {
                    if (this.Ee == null) {
                        this.Ee = new zzcez();
                    }
                    zzcggVar = this.Ee;
                } else if (zzamJ == 32) {
                    int zzamN = zzcfxVar.zzamN();
                    switch (zzamN) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            this.Ef = zzamN;
                            continue;
                    }
                } else if (zzamJ == 40) {
                    int zzamN2 = zzcfxVar.zzamN();
                    if (zzamN2 != 99999) {
                        switch (zzamN2) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                                break;
                            default:
                                switch (zzamN2) {
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                        break;
                                    default:
                                        switch (zzamN2) {
                                        }
                                }
                        }
                    }
                    this.Eg = zzamN2;
                } else if (zzamJ == 48) {
                    int zzamN3 = zzcfxVar.zzamN();
                    if (zzamN3 == 0 || zzamN3 == 1 || zzamN3 == 2 || zzamN3 == 3) {
                        this.Eh = zzamN3;
                    }
                } else if (zzamJ == 58) {
                    if (this.Ei == null) {
                        this.Ei = new zzcfo();
                    }
                    zzcggVar = this.Ei;
                } else if (zzamJ == 66) {
                    if (this.Ej == null) {
                        this.Ej = new zzcex();
                    }
                    zzcggVar = this.Ej;
                } else if (zzamJ == 74) {
                    int zzb = zzcgj.zzb(zzcfxVar, 74);
                    String[] strArr = this.Ek;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = zzb + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(this.Ek, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = zzcfxVar.readString();
                        zzcfxVar.zzamJ();
                        length++;
                    }
                    strArr2[length] = zzcfxVar.readString();
                    this.Ek = strArr2;
                } else if (zzamJ == 82) {
                    if (this.El == null) {
                        this.El = new zzcfd();
                    }
                    zzcggVar = this.El;
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
                zzcfxVar.zza(zzcggVar);
            } else {
                this.Ed = zzcfxVar.readString();
            }
        }
    }
}
