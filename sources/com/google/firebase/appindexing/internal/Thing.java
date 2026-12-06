package com.google.firebase.appindexing.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.firebase.appindexing.Indexable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Set;

/* loaded from: classes2.dex */
public final class Thing extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable, Indexable {
    public static final Parcelable.Creator<Thing> CREATOR = new zzp();
    private final zza ic;
    public final int mVersionCode;
    private final String zzGK;
    private final String zzUm;
    private final Bundle zzaiD;

    /* loaded from: classes2.dex */
    public static class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zza> CREATOR = new zzn();
        private final boolean ia;
        private String ib;
        private int zzxT;

        public zza(boolean z, int i, String str) {
            this.ia = z;
            this.zzxT = i;
            this.ib = str;
        }

        public boolean equals(Object obj) {
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                return zzaa.equal(Boolean.valueOf(this.ia), Boolean.valueOf(zzaVar.ia)) && zzaa.equal(Integer.valueOf(this.zzxT), Integer.valueOf(zzaVar.zzxT)) && zzaa.equal(this.ib, zzaVar.ib);
            }
            return false;
        }

        public int getScore() {
            return this.zzxT;
        }

        public int hashCode() {
            return zzaa.hashCode(Boolean.valueOf(this.ia), Integer.valueOf(this.zzxT), this.ib);
        }

        public String toString() {
            String str;
            if (zzadP().isEmpty()) {
                str = "";
            } else {
                String valueOf = String.valueOf(zzadP());
                str = valueOf.length() != 0 ? ", accountEmail: ".concat(valueOf) : new String(", accountEmail: ");
            }
            boolean zzadO = zzadO();
            int score = getScore();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39);
            sb.append("worksOffline: ");
            sb.append(zzadO);
            sb.append(", score: ");
            sb.append(score);
            sb.append(str);
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzn.zza(this, parcel, i);
        }

        public boolean zzadO() {
            return this.ia;
        }

        public String zzadP() {
            return this.ib;
        }
    }

    public Thing(int i, Bundle bundle, zza zzaVar, String str, String str2) {
        this.mVersionCode = i;
        this.zzaiD = bundle;
        this.ic = zzaVar;
        this.zzGK = str;
        this.zzUm = str2;
        bundle.setClassLoader(getClass().getClassLoader());
    }

    public Thing(Bundle bundle, zza zzaVar, String str, String str2) {
        this.mVersionCode = 6;
        this.zzaiD = bundle;
        this.ic = zzaVar;
        this.zzGK = str;
        this.zzUm = str2;
    }

    public String getId() {
        return this.zzGK;
    }

    public String getType() {
        return this.zzUm;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public String toString() {
        String sb;
        String obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(zzadN());
        sb2.append(" { ");
        sb2.append("{ id: ");
        if (getId() == null) {
            sb = "<null> } ";
        } else {
            String valueOf = String.valueOf(getId());
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 5);
            sb3.append("'");
            sb3.append(valueOf);
            sb3.append("' } ");
            sb = sb3.toString();
        }
        sb2.append(sb);
        sb2.append("Properties { ");
        Set<String> keySet = this.zzaiD.keySet();
        String[] strArr = (String[]) keySet.toArray(new String[keySet.size()]);
        Arrays.sort(strArr);
        for (String str : strArr) {
            sb2.append("{ key: '");
            sb2.append(str);
            sb2.append("' value: ");
            Object obj2 = this.zzaiD.get(str);
            if (obj2 == null) {
                obj = "<null>";
            } else if (obj2.getClass().isArray()) {
                sb2.append("[ ");
                for (int i = 0; i < Array.getLength(obj2); i++) {
                    sb2.append("'");
                    sb2.append(Array.get(obj2, i));
                    sb2.append("' ");
                }
                obj = "]";
            } else {
                obj = obj2.toString();
            }
            sb2.append(obj);
            sb2.append(" } ");
        }
        sb2.append("} ");
        sb2.append("Metadata { ");
        sb2.append(this.ic.toString());
        sb2.append(" } ");
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }

    public zza zzadM() {
        return this.ic;
    }

    public String zzadN() {
        return this.zzUm.equals("Thing") ? "Indexable" : this.zzUm;
    }

    public Bundle zzqk() {
        return this.zzaiD;
    }
}
