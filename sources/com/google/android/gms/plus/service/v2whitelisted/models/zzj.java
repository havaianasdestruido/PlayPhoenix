package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzj extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
    final int mVersionCode;
    boolean zzbXW;
    final Set<Integer> zzbZI;
    String zzcaE;
    String zzcaF;
    String zzcaG;
    String zzcaH;
    boolean zzcaI;
    boolean zzcaJ;
    boolean zzcaK;
    List<com.google.android.gms.plus.service.v2whitelisted.models.zza> zzciZ;
    boolean zzcja;
    List<zza> zzcjb;
    zzc zzcjc;

    /* loaded from: classes.dex */
    public static final class zza extends FastSafeParcelableJsonResponse {
        public static final Parcelable.Creator<zza> CREATOR = new zzl();
        private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
        final int mVersionCode;
        final Set<Integer> zzbZI;
        String zzcaE;
        String zzcaG;
        boolean zzcjd;

        static {
            HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
            zzbZH = hashMap;
            hashMap.put("container", FastJsonResponse.Field.forString("container", 2));
            zzbZH.put("containerId", FastJsonResponse.Field.forString("containerId", 3));
            zzbZH.put("materialized", FastJsonResponse.Field.forBoolean("materialized", 4));
        }

        public zza() {
            this.mVersionCode = 1;
            this.zzbZI = new HashSet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(Set<Integer> set, int i, String str, String str2, boolean z) {
            this.zzbZI = set;
            this.mVersionCode = i;
            this.zzcaE = str;
            this.zzcaG = str2;
            this.zzcjd = z;
        }

        public boolean equals(Object obj) {
            if (obj instanceof zza) {
                if (this == obj) {
                    return true;
                }
                zza zzaVar = (zza) obj;
                for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                    if (isFieldSet(field)) {
                        if (!zzaVar.isFieldSet(field) || !getFieldValue(field).equals(zzaVar.getFieldValue(field))) {
                            return false;
                        }
                    } else if (zzaVar.isFieldSet(field)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }

        @Override // com.google.android.gms.common.server.response.FastJsonResponse
        public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
            return zzbZH;
        }

        @Override // com.google.android.gms.common.server.response.FastJsonResponse
        protected Object getFieldValue(FastJsonResponse.Field field) {
            int safeParcelableFieldId = field.getSafeParcelableFieldId();
            if (safeParcelableFieldId != 2) {
                if (safeParcelableFieldId != 3) {
                    if (safeParcelableFieldId == 4) {
                        return Boolean.valueOf(this.zzcjd);
                    }
                    int safeParcelableFieldId2 = field.getSafeParcelableFieldId();
                    StringBuilder sb = new StringBuilder(38);
                    sb.append("Unknown safe parcelable id=");
                    sb.append(safeParcelableFieldId2);
                    throw new IllegalStateException(sb.toString());
                }
                return this.zzcaG;
            }
            return this.zzcaE;
        }

        public int hashCode() {
            int i = 0;
            for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                if (isFieldSet(field)) {
                    i = i + field.getSafeParcelableFieldId() + getFieldValue(field).hashCode();
                }
            }
            return i;
        }

        @Override // com.google.android.gms.common.server.response.FastJsonResponse
        protected boolean isFieldSet(FastJsonResponse.Field field) {
            return this.zzbZI.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzl.zza(this, parcel, i);
        }
    }

    static {
        HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
        zzbZH = hashMap;
        hashMap.put("affinities", FastJsonResponse.Field.forConcreteTypeArray("affinities", 2, com.google.android.gms.plus.service.v2whitelisted.models.zza.class));
        zzbZH.put("container", FastJsonResponse.Field.forString("container", 3));
        zzbZH.put("containerContactId", FastJsonResponse.Field.forString("containerContactId", 4));
        zzbZH.put("containerId", FastJsonResponse.Field.forString("containerId", 5));
        zzbZH.put("container_primary", FastJsonResponse.Field.forBoolean("container_primary", 6));
        zzbZH.put("edgeKey", FastJsonResponse.Field.forBoolean("edgeKey", 7));
        zzbZH.put("edgeKeyInfo", FastJsonResponse.Field.forConcreteTypeArray("edgeKeyInfo", 8, zza.class));
        zzbZH.put("fieldAcl", FastJsonResponse.Field.forConcreteType("fieldAcl", 9, zzc.class));
        zzbZH.put("primary", FastJsonResponse.Field.forBoolean("primary", 10));
        zzbZH.put("verified", FastJsonResponse.Field.forBoolean("verified", 11));
        zzbZH.put("visibility", FastJsonResponse.Field.forString("visibility", 12));
        zzbZH.put("writeable", FastJsonResponse.Field.forBoolean("writeable", 13));
    }

    public zzj() {
        this.mVersionCode = 1;
        this.zzbZI = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzj(Set<Integer> set, int i, List<com.google.android.gms.plus.service.v2whitelisted.models.zza> list, String str, String str2, String str3, boolean z, boolean z2, List<zza> list2, zzc zzcVar, boolean z3, boolean z4, String str4, boolean z5) {
        this.zzbZI = set;
        this.mVersionCode = i;
        this.zzciZ = list;
        this.zzcaE = str;
        this.zzcaF = str2;
        this.zzcaG = str3;
        this.zzcja = z;
        this.zzcaI = z2;
        this.zzcjb = list2;
        this.zzcjc = zzcVar;
        this.zzbXW = z3;
        this.zzcaJ = z4;
        this.zzcaH = str4;
        this.zzcaK = z5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzj) {
            if (this == obj) {
                return true;
            }
            zzj zzjVar = (zzj) obj;
            for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                if (isFieldSet(field)) {
                    if (!zzjVar.isFieldSet(field) || !getFieldValue(field).equals(zzjVar.getFieldValue(field))) {
                        return false;
                    }
                } else if (zzjVar.isFieldSet(field)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzbZH;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected Object getFieldValue(FastJsonResponse.Field field) {
        boolean z;
        switch (field.getSafeParcelableFieldId()) {
            case 2:
                return this.zzciZ;
            case 3:
                return this.zzcaE;
            case 4:
                return this.zzcaF;
            case 5:
                return this.zzcaG;
            case 6:
                z = this.zzcja;
                break;
            case 7:
                z = this.zzcaI;
                break;
            case 8:
                return this.zzcjb;
            case 9:
                return this.zzcjc;
            case 10:
                z = this.zzbXW;
                break;
            case 11:
                z = this.zzcaJ;
                break;
            case 12:
                return this.zzcaH;
            case 13:
                z = this.zzcaK;
                break;
            default:
                int safeParcelableFieldId = field.getSafeParcelableFieldId();
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unknown safe parcelable id=");
                sb.append(safeParcelableFieldId);
                throw new IllegalStateException(sb.toString());
        }
        return Boolean.valueOf(z);
    }

    public int hashCode() {
        int i = 0;
        for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
            if (isFieldSet(field)) {
                i = i + field.getSafeParcelableFieldId() + getFieldValue(field).hashCode();
            }
        }
        return i;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected boolean isFieldSet(FastJsonResponse.Field field) {
        return this.zzbZI.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }
}
