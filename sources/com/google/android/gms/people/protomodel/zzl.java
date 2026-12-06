package com.google.android.gms.people.protomodel;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zzl extends com.google.android.gms.common.internal.safeparcel.zza implements zzj {
    public static final Parcelable.Creator<zzl> CREATOR = new zzk();
    public final int mVersionCode;
    private final String zzceH;
    private final List<zzi> zzceI;
    private final List<zzr> zzceJ;
    private final List<zze> zzceK;
    private List<zzg> zzceL;
    private List<zzp> zzceM;
    private List<zzc> zzceN;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzl(int i, String str, List<zzi> list, List<zzr> list2, List<zze> list3) {
        this.zzceH = str;
        this.zzceI = list;
        this.zzceJ = list2;
        this.zzceK = list3;
        this.mVersionCode = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzSu */
    public zzj freeze() {
        return this;
    }

    public String zzSv() {
        return this.zzceH;
    }

    public List<zzg> zzSw() {
        if (this.zzceL == null && this.zzceI != null) {
            this.zzceL = new ArrayList(this.zzceI.size());
            for (zzi zziVar : this.zzceI) {
                this.zzceL.add(zziVar);
            }
        }
        return this.zzceL;
    }

    public List<zzp> zzSx() {
        if (this.zzceM == null && this.zzceJ != null) {
            this.zzceM = new ArrayList(this.zzceJ.size());
            for (zzr zzrVar : this.zzceJ) {
                this.zzceM.add(zzrVar);
            }
        }
        return this.zzceM;
    }

    public List<zzc> zzSy() {
        if (this.zzceN == null && this.zzceK != null) {
            this.zzceN = new ArrayList(this.zzceK.size());
            for (zze zzeVar : this.zzceK) {
                this.zzceN.add(zzeVar);
            }
        }
        return this.zzceN;
    }
}
