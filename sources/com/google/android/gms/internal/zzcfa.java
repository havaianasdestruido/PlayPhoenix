package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfa extends zzcfz<zzcfa> {
    public int year = 0;
    public int month = 0;
    public int day = 0;
    public int hour = 0;
    public int minutes = 0;
    public int seconds = 0;

    public zzcfa() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.year;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        int i2 = this.month;
        if (i2 != 0) {
            computeSerializedSize += zzcfy.zzac(2, i2);
        }
        int i3 = this.day;
        if (i3 != 0) {
            computeSerializedSize += zzcfy.zzac(3, i3);
        }
        int i4 = this.hour;
        if (i4 != 0) {
            computeSerializedSize += zzcfy.zzac(4, i4);
        }
        int i5 = this.minutes;
        if (i5 != 0) {
            computeSerializedSize += zzcfy.zzac(5, i5);
        }
        int i6 = this.seconds;
        return i6 != 0 ? computeSerializedSize + zzcfy.zzac(6, i6) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfa) {
            zzcfa zzcfaVar = (zzcfa) obj;
            if (this.year == zzcfaVar.year && this.month == zzcfaVar.month && this.day == zzcfaVar.day && this.hour == zzcfaVar.hour && this.minutes == zzcfaVar.minutes && this.seconds == zzcfaVar.seconds) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfaVar.Gh == null || zzcfaVar.Gh.isEmpty() : this.Gh.equals(zzcfaVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((getClass().getName().hashCode() + 527) * 31) + this.year) * 31) + this.month) * 31) + this.day) * 31) + this.hour) * 31) + this.minutes) * 31) + this.seconds) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.year;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        int i2 = this.month;
        if (i2 != 0) {
            zzcfyVar.zzaa(2, i2);
        }
        int i3 = this.day;
        if (i3 != 0) {
            zzcfyVar.zzaa(3, i3);
        }
        int i4 = this.hour;
        if (i4 != 0) {
            zzcfyVar.zzaa(4, i4);
        }
        int i5 = this.minutes;
        if (i5 != 0) {
            zzcfyVar.zzaa(5, i5);
        }
        int i6 = this.seconds;
        if (i6 != 0) {
            zzcfyVar.zzaa(6, i6);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaw */
    public zzcfa mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                this.year = zzcfxVar.zzamN();
            } else if (zzamJ == 16) {
                this.month = zzcfxVar.zzamN();
            } else if (zzamJ == 24) {
                this.day = zzcfxVar.zzamN();
            } else if (zzamJ == 32) {
                this.hour = zzcfxVar.zzamN();
            } else if (zzamJ == 40) {
                this.minutes = zzcfxVar.zzamN();
            } else if (zzamJ == 48) {
                this.seconds = zzcfxVar.zzamN();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
