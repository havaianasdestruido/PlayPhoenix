package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcey extends zzcfz<zzcey> {
    private static volatile zzcey[] Em;
    public zzcfq EA;
    public zzcfb EB;
    public zzcfg EC;
    public zzcfk ED;
    public zzcfn EE;
    public zzcfp Eo;
    public zzcfe Ep;
    public zzcfi Eq;
    public zzcet Er;
    public zzcfl Es;
    public zzcfj Et;
    public zzcfh Eu;
    public zzceu Ev;
    public zzcev Ew;
    public zzcff Ex;
    public zzcfm Ey;
    public zzcfr Ez;
    public int type = 0;
    public zzcey[] En = zzamE();

    public zzcey() {
        this.Gq = -1;
    }

    public static zzcey[] zzamE() {
        if (Em == null) {
            synchronized (zzcge.Gp) {
                if (Em == null) {
                    Em = new zzcey[0];
                }
            }
        }
        return Em;
    }

    public static zzcey zzap(byte[] bArr) throws zzcgf {
        return (zzcey) zzcgg.zza(new zzcey(), bArr);
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    protected int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.type;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        zzcey[] zzceyVarArr = this.En;
        if (zzceyVarArr != null && zzceyVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzcey[] zzceyVarArr2 = this.En;
                if (i2 >= zzceyVarArr2.length) {
                    break;
                }
                zzcey zzceyVar = zzceyVarArr2[i2];
                if (zzceyVar != null) {
                    computeSerializedSize += zzcfy.zzc(2, zzceyVar);
                }
                i2++;
            }
        }
        zzcfp zzcfpVar = this.Eo;
        if (zzcfpVar != null) {
            computeSerializedSize += zzcfy.zzc(3, zzcfpVar);
        }
        zzcfe zzcfeVar = this.Ep;
        if (zzcfeVar != null) {
            computeSerializedSize += zzcfy.zzc(4, zzcfeVar);
        }
        zzcfi zzcfiVar = this.Eq;
        if (zzcfiVar != null) {
            computeSerializedSize += zzcfy.zzc(5, zzcfiVar);
        }
        zzcet zzcetVar = this.Er;
        if (zzcetVar != null) {
            computeSerializedSize += zzcfy.zzc(6, zzcetVar);
        }
        zzcfl zzcflVar = this.Es;
        if (zzcflVar != null) {
            computeSerializedSize += zzcfy.zzc(7, zzcflVar);
        }
        zzcfj zzcfjVar = this.Et;
        if (zzcfjVar != null) {
            computeSerializedSize += zzcfy.zzc(8, zzcfjVar);
        }
        zzcfh zzcfhVar = this.Eu;
        if (zzcfhVar != null) {
            computeSerializedSize += zzcfy.zzc(9, zzcfhVar);
        }
        zzceu zzceuVar = this.Ev;
        if (zzceuVar != null) {
            computeSerializedSize += zzcfy.zzc(10, zzceuVar);
        }
        zzcev zzcevVar = this.Ew;
        if (zzcevVar != null) {
            computeSerializedSize += zzcfy.zzc(11, zzcevVar);
        }
        zzcff zzcffVar = this.Ex;
        if (zzcffVar != null) {
            computeSerializedSize += zzcfy.zzc(12, zzcffVar);
        }
        zzcfm zzcfmVar = this.Ey;
        if (zzcfmVar != null) {
            computeSerializedSize += zzcfy.zzc(13, zzcfmVar);
        }
        zzcfr zzcfrVar = this.Ez;
        if (zzcfrVar != null) {
            computeSerializedSize += zzcfy.zzc(14, zzcfrVar);
        }
        zzcfq zzcfqVar = this.EA;
        if (zzcfqVar != null) {
            computeSerializedSize += zzcfy.zzc(15, zzcfqVar);
        }
        zzcfb zzcfbVar = this.EB;
        if (zzcfbVar != null) {
            computeSerializedSize += zzcfy.zzc(16, zzcfbVar);
        }
        zzcfg zzcfgVar = this.EC;
        if (zzcfgVar != null) {
            computeSerializedSize += zzcfy.zzc(17, zzcfgVar);
        }
        zzcfk zzcfkVar = this.ED;
        if (zzcfkVar != null) {
            computeSerializedSize += zzcfy.zzc(18, zzcfkVar);
        }
        zzcfn zzcfnVar = this.EE;
        return zzcfnVar != null ? computeSerializedSize + zzcfy.zzc(19, zzcfnVar) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcey) {
            zzcey zzceyVar = (zzcey) obj;
            if (this.type == zzceyVar.type && zzcge.equals(this.En, zzceyVar.En)) {
                zzcfp zzcfpVar = this.Eo;
                if (zzcfpVar == null) {
                    if (zzceyVar.Eo != null) {
                        return false;
                    }
                } else if (!zzcfpVar.equals(zzceyVar.Eo)) {
                    return false;
                }
                zzcfe zzcfeVar = this.Ep;
                if (zzcfeVar == null) {
                    if (zzceyVar.Ep != null) {
                        return false;
                    }
                } else if (!zzcfeVar.equals(zzceyVar.Ep)) {
                    return false;
                }
                zzcfi zzcfiVar = this.Eq;
                if (zzcfiVar == null) {
                    if (zzceyVar.Eq != null) {
                        return false;
                    }
                } else if (!zzcfiVar.equals(zzceyVar.Eq)) {
                    return false;
                }
                zzcet zzcetVar = this.Er;
                if (zzcetVar == null) {
                    if (zzceyVar.Er != null) {
                        return false;
                    }
                } else if (!zzcetVar.equals(zzceyVar.Er)) {
                    return false;
                }
                zzcfl zzcflVar = this.Es;
                if (zzcflVar == null) {
                    if (zzceyVar.Es != null) {
                        return false;
                    }
                } else if (!zzcflVar.equals(zzceyVar.Es)) {
                    return false;
                }
                zzcfj zzcfjVar = this.Et;
                if (zzcfjVar == null) {
                    if (zzceyVar.Et != null) {
                        return false;
                    }
                } else if (!zzcfjVar.equals(zzceyVar.Et)) {
                    return false;
                }
                zzcfh zzcfhVar = this.Eu;
                if (zzcfhVar == null) {
                    if (zzceyVar.Eu != null) {
                        return false;
                    }
                } else if (!zzcfhVar.equals(zzceyVar.Eu)) {
                    return false;
                }
                zzceu zzceuVar = this.Ev;
                if (zzceuVar == null) {
                    if (zzceyVar.Ev != null) {
                        return false;
                    }
                } else if (!zzceuVar.equals(zzceyVar.Ev)) {
                    return false;
                }
                zzcev zzcevVar = this.Ew;
                if (zzcevVar == null) {
                    if (zzceyVar.Ew != null) {
                        return false;
                    }
                } else if (!zzcevVar.equals(zzceyVar.Ew)) {
                    return false;
                }
                zzcff zzcffVar = this.Ex;
                if (zzcffVar == null) {
                    if (zzceyVar.Ex != null) {
                        return false;
                    }
                } else if (!zzcffVar.equals(zzceyVar.Ex)) {
                    return false;
                }
                zzcfm zzcfmVar = this.Ey;
                if (zzcfmVar == null) {
                    if (zzceyVar.Ey != null) {
                        return false;
                    }
                } else if (!zzcfmVar.equals(zzceyVar.Ey)) {
                    return false;
                }
                zzcfr zzcfrVar = this.Ez;
                if (zzcfrVar == null) {
                    if (zzceyVar.Ez != null) {
                        return false;
                    }
                } else if (!zzcfrVar.equals(zzceyVar.Ez)) {
                    return false;
                }
                zzcfq zzcfqVar = this.EA;
                if (zzcfqVar == null) {
                    if (zzceyVar.EA != null) {
                        return false;
                    }
                } else if (!zzcfqVar.equals(zzceyVar.EA)) {
                    return false;
                }
                zzcfb zzcfbVar = this.EB;
                if (zzcfbVar == null) {
                    if (zzceyVar.EB != null) {
                        return false;
                    }
                } else if (!zzcfbVar.equals(zzceyVar.EB)) {
                    return false;
                }
                zzcfg zzcfgVar = this.EC;
                if (zzcfgVar == null) {
                    if (zzceyVar.EC != null) {
                        return false;
                    }
                } else if (!zzcfgVar.equals(zzceyVar.EC)) {
                    return false;
                }
                zzcfk zzcfkVar = this.ED;
                if (zzcfkVar == null) {
                    if (zzceyVar.ED != null) {
                        return false;
                    }
                } else if (!zzcfkVar.equals(zzceyVar.ED)) {
                    return false;
                }
                zzcfn zzcfnVar = this.EE;
                if (zzcfnVar == null) {
                    if (zzceyVar.EE != null) {
                        return false;
                    }
                } else if (!zzcfnVar.equals(zzceyVar.EE)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzceyVar.Gh == null || zzceyVar.Gh.isEmpty() : this.Gh.equals(zzceyVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((getClass().getName().hashCode() + 527) * 31) + this.type) * 31) + zzcge.hashCode(this.En)) * 31;
        zzcfp zzcfpVar = this.Eo;
        int i = 0;
        int hashCode2 = (hashCode + (zzcfpVar == null ? 0 : zzcfpVar.hashCode())) * 31;
        zzcfe zzcfeVar = this.Ep;
        int hashCode3 = (hashCode2 + (zzcfeVar == null ? 0 : zzcfeVar.hashCode())) * 31;
        zzcfi zzcfiVar = this.Eq;
        int hashCode4 = (hashCode3 + (zzcfiVar == null ? 0 : zzcfiVar.hashCode())) * 31;
        zzcet zzcetVar = this.Er;
        int hashCode5 = (hashCode4 + (zzcetVar == null ? 0 : zzcetVar.hashCode())) * 31;
        zzcfl zzcflVar = this.Es;
        int hashCode6 = (hashCode5 + (zzcflVar == null ? 0 : zzcflVar.hashCode())) * 31;
        zzcfj zzcfjVar = this.Et;
        int hashCode7 = (hashCode6 + (zzcfjVar == null ? 0 : zzcfjVar.hashCode())) * 31;
        zzcfh zzcfhVar = this.Eu;
        int hashCode8 = (hashCode7 + (zzcfhVar == null ? 0 : zzcfhVar.hashCode())) * 31;
        zzceu zzceuVar = this.Ev;
        int hashCode9 = (hashCode8 + (zzceuVar == null ? 0 : zzceuVar.hashCode())) * 31;
        zzcev zzcevVar = this.Ew;
        int hashCode10 = (hashCode9 + (zzcevVar == null ? 0 : zzcevVar.hashCode())) * 31;
        zzcff zzcffVar = this.Ex;
        int hashCode11 = (hashCode10 + (zzcffVar == null ? 0 : zzcffVar.hashCode())) * 31;
        zzcfm zzcfmVar = this.Ey;
        int hashCode12 = (hashCode11 + (zzcfmVar == null ? 0 : zzcfmVar.hashCode())) * 31;
        zzcfr zzcfrVar = this.Ez;
        int hashCode13 = (hashCode12 + (zzcfrVar == null ? 0 : zzcfrVar.hashCode())) * 31;
        zzcfq zzcfqVar = this.EA;
        int hashCode14 = (hashCode13 + (zzcfqVar == null ? 0 : zzcfqVar.hashCode())) * 31;
        zzcfb zzcfbVar = this.EB;
        int hashCode15 = (hashCode14 + (zzcfbVar == null ? 0 : zzcfbVar.hashCode())) * 31;
        zzcfg zzcfgVar = this.EC;
        int hashCode16 = (hashCode15 + (zzcfgVar == null ? 0 : zzcfgVar.hashCode())) * 31;
        zzcfk zzcfkVar = this.ED;
        int hashCode17 = (hashCode16 + (zzcfkVar == null ? 0 : zzcfkVar.hashCode())) * 31;
        zzcfn zzcfnVar = this.EE;
        int hashCode18 = (hashCode17 + (zzcfnVar == null ? 0 : zzcfnVar.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode18 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.type;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        zzcey[] zzceyVarArr = this.En;
        if (zzceyVarArr != null && zzceyVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzcey[] zzceyVarArr2 = this.En;
                if (i2 >= zzceyVarArr2.length) {
                    break;
                }
                zzcey zzceyVar = zzceyVarArr2[i2];
                if (zzceyVar != null) {
                    zzcfyVar.zza(2, zzceyVar);
                }
                i2++;
            }
        }
        zzcfp zzcfpVar = this.Eo;
        if (zzcfpVar != null) {
            zzcfyVar.zza(3, zzcfpVar);
        }
        zzcfe zzcfeVar = this.Ep;
        if (zzcfeVar != null) {
            zzcfyVar.zza(4, zzcfeVar);
        }
        zzcfi zzcfiVar = this.Eq;
        if (zzcfiVar != null) {
            zzcfyVar.zza(5, zzcfiVar);
        }
        zzcet zzcetVar = this.Er;
        if (zzcetVar != null) {
            zzcfyVar.zza(6, zzcetVar);
        }
        zzcfl zzcflVar = this.Es;
        if (zzcflVar != null) {
            zzcfyVar.zza(7, zzcflVar);
        }
        zzcfj zzcfjVar = this.Et;
        if (zzcfjVar != null) {
            zzcfyVar.zza(8, zzcfjVar);
        }
        zzcfh zzcfhVar = this.Eu;
        if (zzcfhVar != null) {
            zzcfyVar.zza(9, zzcfhVar);
        }
        zzceu zzceuVar = this.Ev;
        if (zzceuVar != null) {
            zzcfyVar.zza(10, zzceuVar);
        }
        zzcev zzcevVar = this.Ew;
        if (zzcevVar != null) {
            zzcfyVar.zza(11, zzcevVar);
        }
        zzcff zzcffVar = this.Ex;
        if (zzcffVar != null) {
            zzcfyVar.zza(12, zzcffVar);
        }
        zzcfm zzcfmVar = this.Ey;
        if (zzcfmVar != null) {
            zzcfyVar.zza(13, zzcfmVar);
        }
        zzcfr zzcfrVar = this.Ez;
        if (zzcfrVar != null) {
            zzcfyVar.zza(14, zzcfrVar);
        }
        zzcfq zzcfqVar = this.EA;
        if (zzcfqVar != null) {
            zzcfyVar.zza(15, zzcfqVar);
        }
        zzcfb zzcfbVar = this.EB;
        if (zzcfbVar != null) {
            zzcfyVar.zza(16, zzcfbVar);
        }
        zzcfg zzcfgVar = this.EC;
        if (zzcfgVar != null) {
            zzcfyVar.zza(17, zzcfgVar);
        }
        zzcfk zzcfkVar = this.ED;
        if (zzcfkVar != null) {
            zzcfyVar.zza(18, zzcfkVar);
        }
        zzcfn zzcfnVar = this.EE;
        if (zzcfnVar != null) {
            zzcfyVar.zza(19, zzcfnVar);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzau */
    public zzcey mergeFrom(zzcfx zzcfxVar) throws IOException {
        zzcgg zzcggVar;
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            switch (zzamJ) {
                case 0:
                    return this;
                case 8:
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
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            this.type = zzamN;
                            continue;
                        default:
                            continue;
                    }
                case 18:
                    int zzb = zzcgj.zzb(zzcfxVar, 18);
                    zzcey[] zzceyVarArr = this.En;
                    int length = zzceyVarArr == null ? 0 : zzceyVarArr.length;
                    int i = zzb + length;
                    zzcey[] zzceyVarArr2 = new zzcey[i];
                    if (length != 0) {
                        System.arraycopy(this.En, 0, zzceyVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        zzceyVarArr2[length] = new zzcey();
                        zzcfxVar.zza(zzceyVarArr2[length]);
                        zzcfxVar.zzamJ();
                        length++;
                    }
                    zzceyVarArr2[length] = new zzcey();
                    zzcfxVar.zza(zzceyVarArr2[length]);
                    this.En = zzceyVarArr2;
                    continue;
                case 26:
                    if (this.Eo == null) {
                        this.Eo = new zzcfp();
                    }
                    zzcggVar = this.Eo;
                    break;
                case 34:
                    if (this.Ep == null) {
                        this.Ep = new zzcfe();
                    }
                    zzcggVar = this.Ep;
                    break;
                case 42:
                    if (this.Eq == null) {
                        this.Eq = new zzcfi();
                    }
                    zzcggVar = this.Eq;
                    break;
                case 50:
                    if (this.Er == null) {
                        this.Er = new zzcet();
                    }
                    zzcggVar = this.Er;
                    break;
                case 58:
                    if (this.Es == null) {
                        this.Es = new zzcfl();
                    }
                    zzcggVar = this.Es;
                    break;
                case 66:
                    if (this.Et == null) {
                        this.Et = new zzcfj();
                    }
                    zzcggVar = this.Et;
                    break;
                case 74:
                    if (this.Eu == null) {
                        this.Eu = new zzcfh();
                    }
                    zzcggVar = this.Eu;
                    break;
                case 82:
                    if (this.Ev == null) {
                        this.Ev = new zzceu();
                    }
                    zzcggVar = this.Ev;
                    break;
                case 90:
                    if (this.Ew == null) {
                        this.Ew = new zzcev();
                    }
                    zzcggVar = this.Ew;
                    break;
                case 98:
                    if (this.Ex == null) {
                        this.Ex = new zzcff();
                    }
                    zzcggVar = this.Ex;
                    break;
                case 106:
                    if (this.Ey == null) {
                        this.Ey = new zzcfm();
                    }
                    zzcggVar = this.Ey;
                    break;
                case 114:
                    if (this.Ez == null) {
                        this.Ez = new zzcfr();
                    }
                    zzcggVar = this.Ez;
                    break;
                case 122:
                    if (this.EA == null) {
                        this.EA = new zzcfq();
                    }
                    zzcggVar = this.EA;
                    break;
                case 130:
                    if (this.EB == null) {
                        this.EB = new zzcfb();
                    }
                    zzcggVar = this.EB;
                    break;
                case 138:
                    if (this.EC == null) {
                        this.EC = new zzcfg();
                    }
                    zzcggVar = this.EC;
                    break;
                case 146:
                    if (this.ED == null) {
                        this.ED = new zzcfk();
                    }
                    zzcggVar = this.ED;
                    break;
                case 154:
                    if (this.EE == null) {
                        this.EE = new zzcfn();
                    }
                    zzcggVar = this.EE;
                    break;
                default:
                    if (super.zza(zzcfxVar, zzamJ)) {
                        continue;
                    } else {
                        return this;
                    }
            }
            zzcfxVar.zza(zzcggVar);
        }
    }
}
