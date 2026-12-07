package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public interface zzae {

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        public zzb zzaJ;
        public zzc zzaK;

        public zza() {
            this.Gq = -1;
        }

        public static zza zzc(byte[] bArr) throws zzcgf {
            return (zza) zzcgg.zza(new zza(), bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            zzb zzbVar = this.zzaJ;
            if (zzbVar != null) {
                computeSerializedSize += zzcfy.zzc(1, zzbVar);
            }
            zzc zzcVar = this.zzaK;
            return zzcVar != null ? computeSerializedSize + zzcfy.zzc(2, zzcVar) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            zzb zzbVar = this.zzaJ;
            if (zzbVar != null) {
                zzcfyVar.zza(1, zzbVar);
            }
            zzc zzcVar = this.zzaK;
            if (zzcVar != null) {
                zzcfyVar.zza(2, zzcVar);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zza */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            zzcgg zzcggVar = null;
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    if (this.zzaJ == null) {
                        this.zzaJ = new zzb();
                    }
                    zzcggVar = this.zzaJ;
                } else if (zzamJ == 18) {
                    if (this.zzaK == null) {
                        this.zzaK = new zzc();
                    }
                    zzcggVar = this.zzaK;
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
                zzcfxVar.zza(zzcggVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzcfz<zzb> {
        public Integer zzaL = null;

        public zzb() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            Integer num = this.zzaL;
            return num != null ? computeSerializedSize + zzcfy.zzac(27, num.intValue()) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            Integer num = this.zzaL;
            if (num != null) {
                zzcfyVar.zzaa(27, num.intValue());
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzb */
        public zzb mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 216) {
                    int zzamN = zzcfxVar.zzamN();
                    if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3 || zzamN == 4) {
                        this.zzaL = Integer.valueOf(zzamN);
                    }
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzcfz<zzc> {
        public String zzaM = null;
        public String zzaN = null;
        public String zzaO = null;
        public String zzaP = null;
        public String zzaQ = null;

        public zzc() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.zzaM;
            if (str != null) {
                computeSerializedSize += zzcfy.zzv(1, str);
            }
            String str2 = this.zzaN;
            if (str2 != null) {
                computeSerializedSize += zzcfy.zzv(2, str2);
            }
            String str3 = this.zzaO;
            if (str3 != null) {
                computeSerializedSize += zzcfy.zzv(3, str3);
            }
            String str4 = this.zzaP;
            if (str4 != null) {
                computeSerializedSize += zzcfy.zzv(4, str4);
            }
            String str5 = this.zzaQ;
            return str5 != null ? computeSerializedSize + zzcfy.zzv(5, str5) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.zzaM;
            if (str != null) {
                zzcfyVar.zzu(1, str);
            }
            String str2 = this.zzaN;
            if (str2 != null) {
                zzcfyVar.zzu(2, str2);
            }
            String str3 = this.zzaO;
            if (str3 != null) {
                zzcfyVar.zzu(3, str3);
            }
            String str4 = this.zzaP;
            if (str4 != null) {
                zzcfyVar.zzu(4, str4);
            }
            String str5 = this.zzaQ;
            if (str5 != null) {
                zzcfyVar.zzu(5, str5);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzc */
        public zzc mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.zzaM = zzcfxVar.readString();
                } else if (zzamJ == 18) {
                    this.zzaN = zzcfxVar.readString();
                } else if (zzamJ == 26) {
                    this.zzaO = zzcfxVar.readString();
                } else if (zzamJ == 34) {
                    this.zzaP = zzcfxVar.readString();
                } else if (zzamJ == 42) {
                    this.zzaQ = zzcfxVar.readString();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }
}
