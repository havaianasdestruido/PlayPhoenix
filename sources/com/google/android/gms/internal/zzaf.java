package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public interface zzaf {

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        public String zzaR = null;
        public Long zzaS = null;
        public String stackTrace = null;
        public String zzaT = null;
        public String zzaU = null;
        public Long zzaV = null;
        public Long zzaW = null;
        public String zzaX = null;
        public Long zzaY = null;
        public String zzaZ = null;

        public zza() {
            this.Gq = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.zzaR;
            if (str != null) {
                computeSerializedSize += zzcfy.zzv(1, str);
            }
            Long l = this.zzaS;
            if (l != null) {
                computeSerializedSize += zzcfy.zzj(2, l.longValue());
            }
            String str2 = this.stackTrace;
            if (str2 != null) {
                computeSerializedSize += zzcfy.zzv(3, str2);
            }
            String str3 = this.zzaT;
            if (str3 != null) {
                computeSerializedSize += zzcfy.zzv(4, str3);
            }
            String str4 = this.zzaU;
            if (str4 != null) {
                computeSerializedSize += zzcfy.zzv(5, str4);
            }
            Long l2 = this.zzaV;
            if (l2 != null) {
                computeSerializedSize += zzcfy.zzj(6, l2.longValue());
            }
            Long l3 = this.zzaW;
            if (l3 != null) {
                computeSerializedSize += zzcfy.zzj(7, l3.longValue());
            }
            String str5 = this.zzaX;
            if (str5 != null) {
                computeSerializedSize += zzcfy.zzv(8, str5);
            }
            Long l4 = this.zzaY;
            if (l4 != null) {
                computeSerializedSize += zzcfy.zzj(9, l4.longValue());
            }
            String str6 = this.zzaZ;
            return str6 != null ? computeSerializedSize + zzcfy.zzv(10, str6) : computeSerializedSize;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.zzaR;
            if (str != null) {
                zzcfyVar.zzu(1, str);
            }
            Long l = this.zzaS;
            if (l != null) {
                zzcfyVar.zzf(2, l.longValue());
            }
            String str2 = this.stackTrace;
            if (str2 != null) {
                zzcfyVar.zzu(3, str2);
            }
            String str3 = this.zzaT;
            if (str3 != null) {
                zzcfyVar.zzu(4, str3);
            }
            String str4 = this.zzaU;
            if (str4 != null) {
                zzcfyVar.zzu(5, str4);
            }
            Long l2 = this.zzaV;
            if (l2 != null) {
                zzcfyVar.zzf(6, l2.longValue());
            }
            Long l3 = this.zzaW;
            if (l3 != null) {
                zzcfyVar.zzf(7, l3.longValue());
            }
            String str5 = this.zzaX;
            if (str5 != null) {
                zzcfyVar.zzu(8, str5);
            }
            Long l4 = this.zzaY;
            if (l4 != null) {
                zzcfyVar.zzf(9, l4.longValue());
            }
            String str6 = this.zzaZ;
            if (str6 != null) {
                zzcfyVar.zzu(10, str6);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzd */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                switch (zzamJ) {
                    case 0:
                        return this;
                    case 10:
                        this.zzaR = zzcfxVar.readString();
                        break;
                    case 16:
                        this.zzaS = Long.valueOf(zzcfxVar.zzamM());
                        break;
                    case 26:
                        this.stackTrace = zzcfxVar.readString();
                        break;
                    case 34:
                        this.zzaT = zzcfxVar.readString();
                        break;
                    case 42:
                        this.zzaU = zzcfxVar.readString();
                        break;
                    case 48:
                        this.zzaV = Long.valueOf(zzcfxVar.zzamM());
                        break;
                    case 56:
                        this.zzaW = Long.valueOf(zzcfxVar.zzamM());
                        break;
                    case 66:
                        this.zzaX = zzcfxVar.readString();
                        break;
                    case 72:
                        this.zzaY = Long.valueOf(zzcfxVar.zzamM());
                        break;
                    case 82:
                        this.zzaZ = zzcfxVar.readString();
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
}
