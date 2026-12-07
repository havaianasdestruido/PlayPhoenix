package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public interface zzag {

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        public zzb zzbC;
        public C0042zza zzbR;
        public zzb zzbT;
        public zze zzca;
        public String zzba = null;
        public String zzaZ = null;
        public Long zzbb = null;
        public Long zzbc = null;
        public Long zzbd = null;
        public Long zzbe = null;
        public Long zzbf = null;
        public Long zzbg = null;
        public Long zzbh = null;
        public Long zzbi = null;
        public Long zzbj = null;
        public Long zzbk = null;
        public String zzbl = null;
        public Long zzbm = null;
        public Long zzbn = null;
        public Long zzbo = null;
        public Long zzbp = null;
        public Long zzbq = null;
        public Long zzbr = null;
        public Long zzbs = null;
        public Long zzbt = null;
        public Long zzbu = null;
        public String zzaM = null;
        public String zzbv = null;
        public Long zzbw = null;
        public Long zzbx = null;
        public Long zzby = null;
        public String zzaO = null;
        public Long zzbz = null;
        public Long zzbA = null;
        public Long zzbB = null;
        public Long zzbD = null;
        public Long zzbE = null;
        public Long zzbF = null;
        public Long zzbG = null;
        public Long zzbH = null;
        public Long zzbI = null;
        public String zzaP = null;
        public String zzaQ = null;
        public Integer zzbJ = null;
        public Integer zzbK = null;
        public Long zzbL = null;
        public Long zzbM = null;
        public Long zzbN = null;
        public Long zzbO = null;
        public Long zzbP = null;
        public Integer zzbQ = null;
        public C0042zza[] zzbS = C0042zza.zzu();
        public Long zzbU = null;
        public String zzbV = null;
        public Integer zzbW = null;
        public Boolean zzbX = null;
        public String zzbY = null;
        public Long zzbZ = null;

        /* renamed from: com.google.android.gms.internal.zzag$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0042zza extends zzcfz<C0042zza> {
            private static volatile C0042zza[] zzcb;
            public Long zzbm = null;
            public Long zzbn = null;
            public Long zzcc = null;
            public Long zzcd = null;
            public Long zzce = null;
            public Long zzcf = null;
            public Integer zzcg = null;
            public Long zzch = null;
            public Long zzci = null;
            public Long zzcj = null;
            public Integer zzck = null;
            public Long zzcl = null;

            public C0042zza() {
                this.Gq = -1;
            }

            public static C0042zza[] zzu() {
                if (zzcb == null) {
                    synchronized (zzcge.Gp) {
                        if (zzcb == null) {
                            zzcb = new C0042zza[0];
                        }
                    }
                }
                return zzcb;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            protected int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                Long l = this.zzbm;
                if (l != null) {
                    computeSerializedSize += zzcfy.zzj(1, l.longValue());
                }
                Long l2 = this.zzbn;
                if (l2 != null) {
                    computeSerializedSize += zzcfy.zzj(2, l2.longValue());
                }
                Long l3 = this.zzcc;
                if (l3 != null) {
                    computeSerializedSize += zzcfy.zzj(3, l3.longValue());
                }
                Long l4 = this.zzcd;
                if (l4 != null) {
                    computeSerializedSize += zzcfy.zzj(4, l4.longValue());
                }
                Long l5 = this.zzce;
                if (l5 != null) {
                    computeSerializedSize += zzcfy.zzj(5, l5.longValue());
                }
                Long l6 = this.zzcf;
                if (l6 != null) {
                    computeSerializedSize += zzcfy.zzj(6, l6.longValue());
                }
                Integer num = this.zzcg;
                if (num != null) {
                    computeSerializedSize += zzcfy.zzac(7, num.intValue());
                }
                Long l7 = this.zzch;
                if (l7 != null) {
                    computeSerializedSize += zzcfy.zzj(8, l7.longValue());
                }
                Long l8 = this.zzci;
                if (l8 != null) {
                    computeSerializedSize += zzcfy.zzj(9, l8.longValue());
                }
                Long l9 = this.zzcj;
                if (l9 != null) {
                    computeSerializedSize += zzcfy.zzj(10, l9.longValue());
                }
                Integer num2 = this.zzck;
                if (num2 != null) {
                    computeSerializedSize += zzcfy.zzac(11, num2.intValue());
                }
                Long l10 = this.zzcl;
                return l10 != null ? computeSerializedSize + zzcfy.zzj(12, l10.longValue()) : computeSerializedSize;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            public void writeTo(zzcfy zzcfyVar) throws IOException {
                Long l = this.zzbm;
                if (l != null) {
                    zzcfyVar.zzf(1, l.longValue());
                }
                Long l2 = this.zzbn;
                if (l2 != null) {
                    zzcfyVar.zzf(2, l2.longValue());
                }
                Long l3 = this.zzcc;
                if (l3 != null) {
                    zzcfyVar.zzf(3, l3.longValue());
                }
                Long l4 = this.zzcd;
                if (l4 != null) {
                    zzcfyVar.zzf(4, l4.longValue());
                }
                Long l5 = this.zzce;
                if (l5 != null) {
                    zzcfyVar.zzf(5, l5.longValue());
                }
                Long l6 = this.zzcf;
                if (l6 != null) {
                    zzcfyVar.zzf(6, l6.longValue());
                }
                Integer num = this.zzcg;
                if (num != null) {
                    zzcfyVar.zzaa(7, num.intValue());
                }
                Long l7 = this.zzch;
                if (l7 != null) {
                    zzcfyVar.zzf(8, l7.longValue());
                }
                Long l8 = this.zzci;
                if (l8 != null) {
                    zzcfyVar.zzf(9, l8.longValue());
                }
                Long l9 = this.zzcj;
                if (l9 != null) {
                    zzcfyVar.zzf(10, l9.longValue());
                }
                Integer num2 = this.zzck;
                if (num2 != null) {
                    zzcfyVar.zzaa(11, num2.intValue());
                }
                Long l10 = this.zzcl;
                if (l10 != null) {
                    zzcfyVar.zzf(12, l10.longValue());
                }
                super.writeTo(zzcfyVar);
            }

            @Override // com.google.android.gms.internal.zzcgg
            /* renamed from: zzf */
            public C0042zza mergeFrom(zzcfx zzcfxVar) throws IOException {
                while (true) {
                    int zzamJ = zzcfxVar.zzamJ();
                    switch (zzamJ) {
                        case 0:
                            return this;
                        case 8:
                            this.zzbm = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 16:
                            this.zzbn = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 24:
                            this.zzcc = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 32:
                            this.zzcd = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 40:
                            this.zzce = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 48:
                            this.zzcf = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 56:
                            int zzamN = zzcfxVar.zzamN();
                            if (zzamN != 0 && zzamN != 1 && zzamN != 2 && zzamN != 1000) {
                                break;
                            } else {
                                this.zzcg = Integer.valueOf(zzamN);
                                break;
                            }
                        case 64:
                            this.zzch = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 72:
                            this.zzci = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 80:
                            this.zzcj = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        case 88:
                            int zzamN2 = zzcfxVar.zzamN();
                            if (zzamN2 != 0 && zzamN2 != 1 && zzamN2 != 2 && zzamN2 != 1000) {
                                break;
                            } else {
                                this.zzck = Integer.valueOf(zzamN2);
                                break;
                            }
                        case 96:
                            this.zzcl = Long.valueOf(zzcfxVar.zzamM());
                            break;
                        default:
                            if (super.zza(zzcfxVar, zzamJ)) {
                                break;
                            } else {
                                return this;
                            }
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        public static final class zzb extends zzcfz<zzb> {
            public Long zzbO = null;
            public Long zzbP = null;
            public Long zzcm = null;

            public zzb() {
                this.Gq = -1;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            protected int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize();
                Long l = this.zzbO;
                if (l != null) {
                    computeSerializedSize += zzcfy.zzj(1, l.longValue());
                }
                Long l2 = this.zzbP;
                if (l2 != null) {
                    computeSerializedSize += zzcfy.zzj(2, l2.longValue());
                }
                Long l3 = this.zzcm;
                return l3 != null ? computeSerializedSize + zzcfy.zzj(3, l3.longValue()) : computeSerializedSize;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            public void writeTo(zzcfy zzcfyVar) throws IOException {
                Long l = this.zzbO;
                if (l != null) {
                    zzcfyVar.zzf(1, l.longValue());
                }
                Long l2 = this.zzbP;
                if (l2 != null) {
                    zzcfyVar.zzf(2, l2.longValue());
                }
                Long l3 = this.zzcm;
                if (l3 != null) {
                    zzcfyVar.zzf(3, l3.longValue());
                }
                super.writeTo(zzcfyVar);
            }

            @Override // com.google.android.gms.internal.zzcgg
            /* renamed from: zzg */
            public zzb mergeFrom(zzcfx zzcfxVar) throws IOException {
                while (true) {
                    int zzamJ = zzcfxVar.zzamJ();
                    if (zzamJ == 0) {
                        return this;
                    }
                    if (zzamJ == 8) {
                        this.zzbO = Long.valueOf(zzcfxVar.zzamM());
                    } else if (zzamJ == 16) {
                        this.zzbP = Long.valueOf(zzcfxVar.zzamM());
                    } else if (zzamJ == 24) {
                        this.zzcm = Long.valueOf(zzcfxVar.zzamM());
                    } else if (!super.zza(zzcfxVar, zzamJ)) {
                        return this;
                    }
                }
            }
        }

        public zza() {
            this.Gq = -1;
        }

        public static zza zzd(byte[] bArr) throws zzcgf {
            return (zza) zzcgg.zza(new zza(), bArr);
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.zzba;
            if (str != null) {
                computeSerializedSize += zzcfy.zzv(1, str);
            }
            String str2 = this.zzaZ;
            if (str2 != null) {
                computeSerializedSize += zzcfy.zzv(2, str2);
            }
            Long l = this.zzbb;
            if (l != null) {
                computeSerializedSize += zzcfy.zzj(3, l.longValue());
            }
            Long l2 = this.zzbc;
            if (l2 != null) {
                computeSerializedSize += zzcfy.zzj(4, l2.longValue());
            }
            Long l3 = this.zzbd;
            if (l3 != null) {
                computeSerializedSize += zzcfy.zzj(5, l3.longValue());
            }
            Long l4 = this.zzbe;
            if (l4 != null) {
                computeSerializedSize += zzcfy.zzj(6, l4.longValue());
            }
            Long l5 = this.zzbf;
            if (l5 != null) {
                computeSerializedSize += zzcfy.zzj(7, l5.longValue());
            }
            Long l6 = this.zzbg;
            if (l6 != null) {
                computeSerializedSize += zzcfy.zzj(8, l6.longValue());
            }
            Long l7 = this.zzbh;
            if (l7 != null) {
                computeSerializedSize += zzcfy.zzj(9, l7.longValue());
            }
            Long l8 = this.zzbi;
            if (l8 != null) {
                computeSerializedSize += zzcfy.zzj(10, l8.longValue());
            }
            Long l9 = this.zzbj;
            if (l9 != null) {
                computeSerializedSize += zzcfy.zzj(11, l9.longValue());
            }
            Long l10 = this.zzbk;
            if (l10 != null) {
                computeSerializedSize += zzcfy.zzj(12, l10.longValue());
            }
            String str3 = this.zzbl;
            if (str3 != null) {
                computeSerializedSize += zzcfy.zzv(13, str3);
            }
            Long l11 = this.zzbm;
            if (l11 != null) {
                computeSerializedSize += zzcfy.zzj(14, l11.longValue());
            }
            Long l12 = this.zzbn;
            if (l12 != null) {
                computeSerializedSize += zzcfy.zzj(15, l12.longValue());
            }
            Long l13 = this.zzbo;
            if (l13 != null) {
                computeSerializedSize += zzcfy.zzj(16, l13.longValue());
            }
            Long l14 = this.zzbp;
            if (l14 != null) {
                computeSerializedSize += zzcfy.zzj(17, l14.longValue());
            }
            Long l15 = this.zzbq;
            if (l15 != null) {
                computeSerializedSize += zzcfy.zzj(18, l15.longValue());
            }
            Long l16 = this.zzbr;
            if (l16 != null) {
                computeSerializedSize += zzcfy.zzj(19, l16.longValue());
            }
            Long l17 = this.zzbs;
            if (l17 != null) {
                computeSerializedSize += zzcfy.zzj(20, l17.longValue());
            }
            Long l18 = this.zzbU;
            if (l18 != null) {
                computeSerializedSize += zzcfy.zzj(21, l18.longValue());
            }
            Long l19 = this.zzbt;
            if (l19 != null) {
                computeSerializedSize += zzcfy.zzj(22, l19.longValue());
            }
            Long l20 = this.zzbu;
            if (l20 != null) {
                computeSerializedSize += zzcfy.zzj(23, l20.longValue());
            }
            String str4 = this.zzbV;
            if (str4 != null) {
                computeSerializedSize += zzcfy.zzv(24, str4);
            }
            Long l21 = this.zzbZ;
            if (l21 != null) {
                computeSerializedSize += zzcfy.zzj(25, l21.longValue());
            }
            Integer num = this.zzbW;
            if (num != null) {
                computeSerializedSize += zzcfy.zzac(26, num.intValue());
            }
            String str5 = this.zzaM;
            if (str5 != null) {
                computeSerializedSize += zzcfy.zzv(27, str5);
            }
            Boolean bool = this.zzbX;
            if (bool != null) {
                computeSerializedSize += zzcfy.zzl(28, bool.booleanValue());
            }
            String str6 = this.zzbv;
            if (str6 != null) {
                computeSerializedSize += zzcfy.zzv(29, str6);
            }
            String str7 = this.zzbY;
            if (str7 != null) {
                computeSerializedSize += zzcfy.zzv(30, str7);
            }
            Long l22 = this.zzbw;
            if (l22 != null) {
                computeSerializedSize += zzcfy.zzj(31, l22.longValue());
            }
            Long l23 = this.zzbx;
            if (l23 != null) {
                computeSerializedSize += zzcfy.zzj(32, l23.longValue());
            }
            Long l24 = this.zzby;
            if (l24 != null) {
                computeSerializedSize += zzcfy.zzj(33, l24.longValue());
            }
            String str8 = this.zzaO;
            if (str8 != null) {
                computeSerializedSize += zzcfy.zzv(34, str8);
            }
            Long l25 = this.zzbz;
            if (l25 != null) {
                computeSerializedSize += zzcfy.zzj(35, l25.longValue());
            }
            Long l26 = this.zzbA;
            if (l26 != null) {
                computeSerializedSize += zzcfy.zzj(36, l26.longValue());
            }
            Long l27 = this.zzbB;
            if (l27 != null) {
                computeSerializedSize += zzcfy.zzj(37, l27.longValue());
            }
            zzb zzbVar = this.zzbC;
            if (zzbVar != null) {
                computeSerializedSize += zzcfy.zzc(38, zzbVar);
            }
            Long l28 = this.zzbD;
            if (l28 != null) {
                computeSerializedSize += zzcfy.zzj(39, l28.longValue());
            }
            Long l29 = this.zzbE;
            if (l29 != null) {
                computeSerializedSize += zzcfy.zzj(40, l29.longValue());
            }
            Long l30 = this.zzbF;
            if (l30 != null) {
                computeSerializedSize += zzcfy.zzj(41, l30.longValue());
            }
            Long l31 = this.zzbG;
            if (l31 != null) {
                computeSerializedSize += zzcfy.zzj(42, l31.longValue());
            }
            C0042zza[] c0042zzaArr = this.zzbS;
            if (c0042zzaArr != null && c0042zzaArr.length > 0) {
                int i = 0;
                while (true) {
                    C0042zza[] c0042zzaArr2 = this.zzbS;
                    if (i >= c0042zzaArr2.length) {
                        break;
                    }
                    C0042zza c0042zza = c0042zzaArr2[i];
                    if (c0042zza != null) {
                        computeSerializedSize += zzcfy.zzc(43, c0042zza);
                    }
                    i++;
                }
            }
            Long l32 = this.zzbH;
            if (l32 != null) {
                computeSerializedSize += zzcfy.zzj(44, l32.longValue());
            }
            Long l33 = this.zzbI;
            if (l33 != null) {
                computeSerializedSize += zzcfy.zzj(45, l33.longValue());
            }
            String str9 = this.zzaP;
            if (str9 != null) {
                computeSerializedSize += zzcfy.zzv(46, str9);
            }
            String str10 = this.zzaQ;
            if (str10 != null) {
                computeSerializedSize += zzcfy.zzv(47, str10);
            }
            Integer num2 = this.zzbJ;
            if (num2 != null) {
                computeSerializedSize += zzcfy.zzac(48, num2.intValue());
            }
            Integer num3 = this.zzbK;
            if (num3 != null) {
                computeSerializedSize += zzcfy.zzac(49, num3.intValue());
            }
            C0042zza c0042zza2 = this.zzbR;
            if (c0042zza2 != null) {
                computeSerializedSize += zzcfy.zzc(50, c0042zza2);
            }
            Long l34 = this.zzbL;
            if (l34 != null) {
                computeSerializedSize += zzcfy.zzj(51, l34.longValue());
            }
            Long l35 = this.zzbM;
            if (l35 != null) {
                computeSerializedSize += zzcfy.zzj(52, l35.longValue());
            }
            Long l36 = this.zzbN;
            if (l36 != null) {
                computeSerializedSize += zzcfy.zzj(53, l36.longValue());
            }
            Long l37 = this.zzbO;
            if (l37 != null) {
                computeSerializedSize += zzcfy.zzj(54, l37.longValue());
            }
            Long l38 = this.zzbP;
            if (l38 != null) {
                computeSerializedSize += zzcfy.zzj(55, l38.longValue());
            }
            Integer num4 = this.zzbQ;
            if (num4 != null) {
                computeSerializedSize += zzcfy.zzac(56, num4.intValue());
            }
            zzb zzbVar2 = this.zzbT;
            if (zzbVar2 != null) {
                computeSerializedSize += zzcfy.zzc(57, zzbVar2);
            }
            zze zzeVar = this.zzca;
            return zzeVar != null ? computeSerializedSize + zzcfy.zzc(201, zzeVar) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.zzba;
            if (str != null) {
                zzcfyVar.zzu(1, str);
            }
            String str2 = this.zzaZ;
            if (str2 != null) {
                zzcfyVar.zzu(2, str2);
            }
            Long l = this.zzbb;
            if (l != null) {
                zzcfyVar.zzf(3, l.longValue());
            }
            Long l2 = this.zzbc;
            if (l2 != null) {
                zzcfyVar.zzf(4, l2.longValue());
            }
            Long l3 = this.zzbd;
            if (l3 != null) {
                zzcfyVar.zzf(5, l3.longValue());
            }
            Long l4 = this.zzbe;
            if (l4 != null) {
                zzcfyVar.zzf(6, l4.longValue());
            }
            Long l5 = this.zzbf;
            if (l5 != null) {
                zzcfyVar.zzf(7, l5.longValue());
            }
            Long l6 = this.zzbg;
            if (l6 != null) {
                zzcfyVar.zzf(8, l6.longValue());
            }
            Long l7 = this.zzbh;
            if (l7 != null) {
                zzcfyVar.zzf(9, l7.longValue());
            }
            Long l8 = this.zzbi;
            if (l8 != null) {
                zzcfyVar.zzf(10, l8.longValue());
            }
            Long l9 = this.zzbj;
            if (l9 != null) {
                zzcfyVar.zzf(11, l9.longValue());
            }
            Long l10 = this.zzbk;
            if (l10 != null) {
                zzcfyVar.zzf(12, l10.longValue());
            }
            String str3 = this.zzbl;
            if (str3 != null) {
                zzcfyVar.zzu(13, str3);
            }
            Long l11 = this.zzbm;
            if (l11 != null) {
                zzcfyVar.zzf(14, l11.longValue());
            }
            Long l12 = this.zzbn;
            if (l12 != null) {
                zzcfyVar.zzf(15, l12.longValue());
            }
            Long l13 = this.zzbo;
            if (l13 != null) {
                zzcfyVar.zzf(16, l13.longValue());
            }
            Long l14 = this.zzbp;
            if (l14 != null) {
                zzcfyVar.zzf(17, l14.longValue());
            }
            Long l15 = this.zzbq;
            if (l15 != null) {
                zzcfyVar.zzf(18, l15.longValue());
            }
            Long l16 = this.zzbr;
            if (l16 != null) {
                zzcfyVar.zzf(19, l16.longValue());
            }
            Long l17 = this.zzbs;
            if (l17 != null) {
                zzcfyVar.zzf(20, l17.longValue());
            }
            Long l18 = this.zzbU;
            if (l18 != null) {
                zzcfyVar.zzf(21, l18.longValue());
            }
            Long l19 = this.zzbt;
            if (l19 != null) {
                zzcfyVar.zzf(22, l19.longValue());
            }
            Long l20 = this.zzbu;
            if (l20 != null) {
                zzcfyVar.zzf(23, l20.longValue());
            }
            String str4 = this.zzbV;
            if (str4 != null) {
                zzcfyVar.zzu(24, str4);
            }
            Long l21 = this.zzbZ;
            if (l21 != null) {
                zzcfyVar.zzf(25, l21.longValue());
            }
            Integer num = this.zzbW;
            if (num != null) {
                zzcfyVar.zzaa(26, num.intValue());
            }
            String str5 = this.zzaM;
            if (str5 != null) {
                zzcfyVar.zzu(27, str5);
            }
            Boolean bool = this.zzbX;
            if (bool != null) {
                zzcfyVar.zzk(28, bool.booleanValue());
            }
            String str6 = this.zzbv;
            if (str6 != null) {
                zzcfyVar.zzu(29, str6);
            }
            String str7 = this.zzbY;
            if (str7 != null) {
                zzcfyVar.zzu(30, str7);
            }
            Long l22 = this.zzbw;
            if (l22 != null) {
                zzcfyVar.zzf(31, l22.longValue());
            }
            Long l23 = this.zzbx;
            if (l23 != null) {
                zzcfyVar.zzf(32, l23.longValue());
            }
            Long l24 = this.zzby;
            if (l24 != null) {
                zzcfyVar.zzf(33, l24.longValue());
            }
            String str8 = this.zzaO;
            if (str8 != null) {
                zzcfyVar.zzu(34, str8);
            }
            Long l25 = this.zzbz;
            if (l25 != null) {
                zzcfyVar.zzf(35, l25.longValue());
            }
            Long l26 = this.zzbA;
            if (l26 != null) {
                zzcfyVar.zzf(36, l26.longValue());
            }
            Long l27 = this.zzbB;
            if (l27 != null) {
                zzcfyVar.zzf(37, l27.longValue());
            }
            zzb zzbVar = this.zzbC;
            if (zzbVar != null) {
                zzcfyVar.zza(38, zzbVar);
            }
            Long l28 = this.zzbD;
            if (l28 != null) {
                zzcfyVar.zzf(39, l28.longValue());
            }
            Long l29 = this.zzbE;
            if (l29 != null) {
                zzcfyVar.zzf(40, l29.longValue());
            }
            Long l30 = this.zzbF;
            if (l30 != null) {
                zzcfyVar.zzf(41, l30.longValue());
            }
            Long l31 = this.zzbG;
            if (l31 != null) {
                zzcfyVar.zzf(42, l31.longValue());
            }
            C0042zza[] c0042zzaArr = this.zzbS;
            if (c0042zzaArr != null && c0042zzaArr.length > 0) {
                int i = 0;
                while (true) {
                    C0042zza[] c0042zzaArr2 = this.zzbS;
                    if (i >= c0042zzaArr2.length) {
                        break;
                    }
                    C0042zza c0042zza = c0042zzaArr2[i];
                    if (c0042zza != null) {
                        zzcfyVar.zza(43, c0042zza);
                    }
                    i++;
                }
            }
            Long l32 = this.zzbH;
            if (l32 != null) {
                zzcfyVar.zzf(44, l32.longValue());
            }
            Long l33 = this.zzbI;
            if (l33 != null) {
                zzcfyVar.zzf(45, l33.longValue());
            }
            String str9 = this.zzaP;
            if (str9 != null) {
                zzcfyVar.zzu(46, str9);
            }
            String str10 = this.zzaQ;
            if (str10 != null) {
                zzcfyVar.zzu(47, str10);
            }
            Integer num2 = this.zzbJ;
            if (num2 != null) {
                zzcfyVar.zzaa(48, num2.intValue());
            }
            Integer num3 = this.zzbK;
            if (num3 != null) {
                zzcfyVar.zzaa(49, num3.intValue());
            }
            C0042zza c0042zza2 = this.zzbR;
            if (c0042zza2 != null) {
                zzcfyVar.zza(50, c0042zza2);
            }
            Long l34 = this.zzbL;
            if (l34 != null) {
                zzcfyVar.zzf(51, l34.longValue());
            }
            Long l35 = this.zzbM;
            if (l35 != null) {
                zzcfyVar.zzf(52, l35.longValue());
            }
            Long l36 = this.zzbN;
            if (l36 != null) {
                zzcfyVar.zzf(53, l36.longValue());
            }
            Long l37 = this.zzbO;
            if (l37 != null) {
                zzcfyVar.zzf(54, l37.longValue());
            }
            Long l38 = this.zzbP;
            if (l38 != null) {
                zzcfyVar.zzf(55, l38.longValue());
            }
            Integer num4 = this.zzbQ;
            if (num4 != null) {
                zzcfyVar.zzaa(56, num4.intValue());
            }
            zzb zzbVar2 = this.zzbT;
            if (zzbVar2 != null) {
                zzcfyVar.zza(57, zzbVar2);
            }
            zze zzeVar = this.zzca;
            if (zzeVar != null) {
                zzcfyVar.zza(201, zzeVar);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zze */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            zzcgg zzcggVar;
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                switch (zzamJ) {
                    case 0:
                        return this;
                    case 10:
                        this.zzba = zzcfxVar.readString();
                        continue;
                    case 18:
                        this.zzaZ = zzcfxVar.readString();
                        continue;
                    case 24:
                        this.zzbb = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 32:
                        this.zzbc = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 40:
                        this.zzbd = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 48:
                        this.zzbe = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 56:
                        this.zzbf = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 64:
                        this.zzbg = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 72:
                        this.zzbh = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 80:
                        this.zzbi = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 88:
                        this.zzbj = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 96:
                        this.zzbk = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 106:
                        this.zzbl = zzcfxVar.readString();
                        continue;
                    case 112:
                        this.zzbm = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 120:
                        this.zzbn = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 128:
                        this.zzbo = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 136:
                        this.zzbp = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 144:
                        this.zzbq = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 152:
                        this.zzbr = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 160:
                        this.zzbs = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 168:
                        this.zzbU = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 176:
                        this.zzbt = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 184:
                        this.zzbu = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 194:
                        this.zzbV = zzcfxVar.readString();
                        continue;
                    case 200:
                        this.zzbZ = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 208:
                        int zzamN = zzcfxVar.zzamN();
                        switch (zzamN) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.zzbW = Integer.valueOf(zzamN);
                                continue;
                            default:
                                continue;
                        }
                    case 218:
                        this.zzaM = zzcfxVar.readString();
                        continue;
                    case 224:
                        this.zzbX = Boolean.valueOf(zzcfxVar.zzamP());
                        continue;
                    case 234:
                        this.zzbv = zzcfxVar.readString();
                        continue;
                    case 242:
                        this.zzbY = zzcfxVar.readString();
                        continue;
                    case 248:
                        this.zzbw = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 256:
                        this.zzbx = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 264:
                        this.zzby = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 274:
                        this.zzaO = zzcfxVar.readString();
                        continue;
                    case 280:
                        this.zzbz = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 288:
                        this.zzbA = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 296:
                        this.zzbB = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 306:
                        if (this.zzbC == null) {
                            this.zzbC = new zzb();
                        }
                        zzcggVar = this.zzbC;
                        break;
                    case 312:
                        this.zzbD = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 320:
                        this.zzbE = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 328:
                        this.zzbF = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 336:
                        this.zzbG = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 346:
                        int zzb2 = zzcgj.zzb(zzcfxVar, 346);
                        C0042zza[] c0042zzaArr = this.zzbS;
                        int length = c0042zzaArr == null ? 0 : c0042zzaArr.length;
                        int i = zzb2 + length;
                        C0042zza[] c0042zzaArr2 = new C0042zza[i];
                        if (length != 0) {
                            System.arraycopy(this.zzbS, 0, c0042zzaArr2, 0, length);
                        }
                        while (length < i - 1) {
                            c0042zzaArr2[length] = new C0042zza();
                            zzcfxVar.zza(c0042zzaArr2[length]);
                            zzcfxVar.zzamJ();
                            length++;
                        }
                        c0042zzaArr2[length] = new C0042zza();
                        zzcfxVar.zza(c0042zzaArr2[length]);
                        this.zzbS = c0042zzaArr2;
                        continue;
                    case 352:
                        this.zzbH = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 360:
                        this.zzbI = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 370:
                        this.zzaP = zzcfxVar.readString();
                        continue;
                    case 378:
                        this.zzaQ = zzcfxVar.readString();
                        continue;
                    case 384:
                        int zzamN2 = zzcfxVar.zzamN();
                        if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2 || zzamN2 == 1000) {
                            this.zzbJ = Integer.valueOf(zzamN2);
                        } else {
                            continue;
                        }
                        break;
                    case 392:
                        int zzamN3 = zzcfxVar.zzamN();
                        if (zzamN3 == 0 || zzamN3 == 1 || zzamN3 == 2 || zzamN3 == 1000) {
                            this.zzbK = Integer.valueOf(zzamN3);
                        } else {
                            continue;
                        }
                        break;
                    case 402:
                        if (this.zzbR == null) {
                            this.zzbR = new C0042zza();
                        }
                        zzcggVar = this.zzbR;
                        break;
                    case 408:
                        this.zzbL = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 416:
                        this.zzbM = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 424:
                        this.zzbN = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 432:
                        this.zzbO = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 440:
                        this.zzbP = Long.valueOf(zzcfxVar.zzamM());
                        continue;
                    case 448:
                        int zzamN4 = zzcfxVar.zzamN();
                        if (zzamN4 == 0 || zzamN4 == 1 || zzamN4 == 2 || zzamN4 == 1000) {
                            this.zzbQ = Integer.valueOf(zzamN4);
                        } else {
                            continue;
                        }
                        break;
                    case 458:
                        if (this.zzbT == null) {
                            this.zzbT = new zzb();
                        }
                        zzcggVar = this.zzbT;
                        break;
                    case 1610:
                        if (this.zzca == null) {
                            this.zzca = new zze();
                        }
                        zzcggVar = this.zzca;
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

    /* loaded from: classes.dex */
    public static final class zzb extends zzcfz<zzb> {
        public Long zzcn = null;
        public Integer zzco = null;
        public Boolean zzcp = null;
        public int[] zzcq = zzcgj.Gv;
        public Long zzcr = null;

        public zzb() {
            this.Gq = -1;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int[] iArr;
            int computeSerializedSize = super.computeSerializedSize();
            Long l = this.zzcn;
            if (l != null) {
                computeSerializedSize += zzcfy.zzj(1, l.longValue());
            }
            Integer num = this.zzco;
            if (num != null) {
                computeSerializedSize += zzcfy.zzac(2, num.intValue());
            }
            Boolean bool = this.zzcp;
            if (bool != null) {
                computeSerializedSize += zzcfy.zzl(3, bool.booleanValue());
            }
            int[] iArr2 = this.zzcq;
            if (iArr2 != null && iArr2.length > 0) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    iArr = this.zzcq;
                    if (i >= iArr.length) {
                        break;
                    }
                    i2 += zzcfy.zzBC(iArr[i]);
                    i++;
                }
                computeSerializedSize = computeSerializedSize + i2 + (iArr.length * 1);
            }
            Long l2 = this.zzcr;
            return l2 != null ? computeSerializedSize + zzcfy.zzi(5, l2.longValue()) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            Long l = this.zzcn;
            if (l != null) {
                zzcfyVar.zzf(1, l.longValue());
            }
            Integer num = this.zzco;
            if (num != null) {
                zzcfyVar.zzaa(2, num.intValue());
            }
            Boolean bool = this.zzcp;
            if (bool != null) {
                zzcfyVar.zzk(3, bool.booleanValue());
            }
            int[] iArr = this.zzcq;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.zzcq;
                    if (i >= iArr2.length) {
                        break;
                    }
                    zzcfyVar.zzaa(4, iArr2[i]);
                    i++;
                }
            }
            Long l2 = this.zzcr;
            if (l2 != null) {
                zzcfyVar.zze(5, l2.longValue());
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzh */
        public zzb mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 8) {
                    this.zzcn = Long.valueOf(zzcfxVar.zzamM());
                } else if (zzamJ == 16) {
                    this.zzco = Integer.valueOf(zzcfxVar.zzamN());
                } else if (zzamJ == 24) {
                    this.zzcp = Boolean.valueOf(zzcfxVar.zzamP());
                } else if (zzamJ == 32) {
                    int zzb = zzcgj.zzb(zzcfxVar, 32);
                    int[] iArr = this.zzcq;
                    int length = iArr == null ? 0 : iArr.length;
                    int i = zzb + length;
                    int[] iArr2 = new int[i];
                    if (length != 0) {
                        System.arraycopy(this.zzcq, 0, iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        iArr2[length] = zzcfxVar.zzamN();
                        zzcfxVar.zzamJ();
                        length++;
                    }
                    iArr2[length] = zzcfxVar.zzamN();
                    this.zzcq = iArr2;
                } else if (zzamJ == 34) {
                    int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                    int position = zzcfxVar.getPosition();
                    int i2 = 0;
                    while (zzcfxVar.zzamX() > 0) {
                        zzcfxVar.zzamN();
                        i2++;
                    }
                    zzcfxVar.zzBy(position);
                    int[] iArr3 = this.zzcq;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = i2 + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(this.zzcq, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        iArr4[length2] = zzcfxVar.zzamN();
                        length2++;
                    }
                    this.zzcq = iArr4;
                    zzcfxVar.zzBx(zzBw);
                } else if (zzamJ == 40) {
                    this.zzcr = Long.valueOf(zzcfxVar.zzamL());
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzcfz<zzc> {
        public byte[] zzcs = null;
        public byte[] zzct = null;

        public zzc() {
            this.Gq = -1;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            byte[] bArr = this.zzcs;
            if (bArr != null) {
                computeSerializedSize += zzcfy.zzc(1, bArr);
            }
            byte[] bArr2 = this.zzct;
            return bArr2 != null ? computeSerializedSize + zzcfy.zzc(2, bArr2) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            byte[] bArr = this.zzcs;
            if (bArr != null) {
                zzcfyVar.zzb(1, bArr);
            }
            byte[] bArr2 = this.zzct;
            if (bArr2 != null) {
                zzcfyVar.zzb(2, bArr2);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzi */
        public zzc mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.zzcs = zzcfxVar.readBytes();
                } else if (zzamJ == 18) {
                    this.zzct = zzcfxVar.readBytes();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzd extends zzcfz<zzd> {
        public byte[] data = null;
        public byte[] zzcu = null;
        public byte[] zzcv = null;
        public byte[] zzcw = null;

        public zzd() {
            this.Gq = -1;
        }

        public static zzd zze(byte[] bArr) throws zzcgf {
            return (zzd) zzcgg.zza(new zzd(), bArr);
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            byte[] bArr = this.data;
            if (bArr != null) {
                computeSerializedSize += zzcfy.zzc(1, bArr);
            }
            byte[] bArr2 = this.zzcu;
            if (bArr2 != null) {
                computeSerializedSize += zzcfy.zzc(2, bArr2);
            }
            byte[] bArr3 = this.zzcv;
            if (bArr3 != null) {
                computeSerializedSize += zzcfy.zzc(3, bArr3);
            }
            byte[] bArr4 = this.zzcw;
            return bArr4 != null ? computeSerializedSize + zzcfy.zzc(4, bArr4) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            byte[] bArr = this.data;
            if (bArr != null) {
                zzcfyVar.zzb(1, bArr);
            }
            byte[] bArr2 = this.zzcu;
            if (bArr2 != null) {
                zzcfyVar.zzb(2, bArr2);
            }
            byte[] bArr3 = this.zzcv;
            if (bArr3 != null) {
                zzcfyVar.zzb(3, bArr3);
            }
            byte[] bArr4 = this.zzcw;
            if (bArr4 != null) {
                zzcfyVar.zzb(4, bArr4);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzj */
        public zzd mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.data = zzcfxVar.readBytes();
                } else if (zzamJ == 18) {
                    this.zzcu = zzcfxVar.readBytes();
                } else if (zzamJ == 26) {
                    this.zzcv = zzcfxVar.readBytes();
                } else if (zzamJ == 34) {
                    this.zzcw = zzcfxVar.readBytes();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zze extends zzcfz<zze> {
        public Long zzcn = null;
        public String zzcx = null;
        public byte[] zzcy = null;

        public zze() {
            this.Gq = -1;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            Long l = this.zzcn;
            if (l != null) {
                computeSerializedSize += zzcfy.zzj(1, l.longValue());
            }
            String str = this.zzcx;
            if (str != null) {
                computeSerializedSize += zzcfy.zzv(3, str);
            }
            byte[] bArr = this.zzcy;
            return bArr != null ? computeSerializedSize + zzcfy.zzc(4, bArr) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            Long l = this.zzcn;
            if (l != null) {
                zzcfyVar.zzf(1, l.longValue());
            }
            String str = this.zzcx;
            if (str != null) {
                zzcfyVar.zzu(3, str);
            }
            byte[] bArr = this.zzcy;
            if (bArr != null) {
                zzcfyVar.zzb(4, bArr);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzk */
        public zze mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 8) {
                    this.zzcn = Long.valueOf(zzcfxVar.zzamM());
                } else if (zzamJ == 26) {
                    this.zzcx = zzcfxVar.readString();
                } else if (zzamJ == 34) {
                    this.zzcy = zzcfxVar.readBytes();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzf extends zzcfz<zzf> {
        public byte[][] zzcz = zzcgj.GB;
        public byte[] zzcu = null;
        public Integer zzcA = null;
        public Integer zzcB = null;

        public zzf() {
            this.Gq = -1;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            byte[][] bArr = this.zzcz;
            if (bArr != null && bArr.length > 0) {
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    byte[][] bArr2 = this.zzcz;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        i3++;
                        i2 += zzcfy.zzau(bArr3);
                    }
                    i++;
                }
                computeSerializedSize = computeSerializedSize + i2 + (i3 * 1);
            }
            byte[] bArr4 = this.zzcu;
            if (bArr4 != null) {
                computeSerializedSize += zzcfy.zzc(2, bArr4);
            }
            Integer num = this.zzcA;
            if (num != null) {
                computeSerializedSize += zzcfy.zzac(3, num.intValue());
            }
            Integer num2 = this.zzcB;
            return num2 != null ? computeSerializedSize + zzcfy.zzac(4, num2.intValue()) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            byte[][] bArr = this.zzcz;
            if (bArr != null && bArr.length > 0) {
                int i = 0;
                while (true) {
                    byte[][] bArr2 = this.zzcz;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        zzcfyVar.zzb(1, bArr3);
                    }
                    i++;
                }
            }
            byte[] bArr4 = this.zzcu;
            if (bArr4 != null) {
                zzcfyVar.zzb(2, bArr4);
            }
            Integer num = this.zzcA;
            if (num != null) {
                zzcfyVar.zzaa(3, num.intValue());
            }
            Integer num2 = this.zzcB;
            if (num2 != null) {
                zzcfyVar.zzaa(4, num2.intValue());
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzl */
        public zzf mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    int zzb = zzcgj.zzb(zzcfxVar, 10);
                    byte[][] bArr = this.zzcz;
                    int length = bArr == null ? 0 : bArr.length;
                    int i = zzb + length;
                    byte[][] bArr2 = new byte[i][];
                    if (length != 0) {
                        System.arraycopy(this.zzcz, 0, bArr2, 0, length);
                    }
                    while (length < i - 1) {
                        bArr2[length] = zzcfxVar.readBytes();
                        zzcfxVar.zzamJ();
                        length++;
                    }
                    bArr2[length] = zzcfxVar.readBytes();
                    this.zzcz = bArr2;
                } else if (zzamJ == 18) {
                    this.zzcu = zzcfxVar.readBytes();
                } else if (zzamJ == 24) {
                    int zzamN = zzcfxVar.zzamN();
                    if (zzamN == 0 || zzamN == 1) {
                        this.zzcA = Integer.valueOf(zzamN);
                    }
                } else if (zzamJ == 32) {
                    int zzamN2 = zzcfxVar.zzamN();
                    if (zzamN2 == 0 || zzamN2 == 1) {
                        this.zzcB = Integer.valueOf(zzamN2);
                    }
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }
}
