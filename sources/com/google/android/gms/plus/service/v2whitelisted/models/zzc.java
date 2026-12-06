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
public final class zzc extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<zzc> CREATOR = new zzd();
    private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
    final int mVersionCode;
    final Set<Integer> zzbZI;
    List<zza> zzciP;
    List<String> zzciQ;

    /* loaded from: classes.dex */
    public static final class zza extends FastSafeParcelableJsonResponse {
        public static final Parcelable.Creator<zza> CREATOR = new zze();
        private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
        final int mVersionCode;
        final Set<Integer> zzbZI;
        String zzciR;
        C0152zza zzciS;

        /* renamed from: com.google.android.gms.plus.service.v2whitelisted.models.zzc$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0152zza extends FastSafeParcelableJsonResponse {
            public static final Parcelable.Creator<C0152zza> CREATOR = new zzf();
            private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
            final int mVersionCode;
            final Set<Integer> zzbZI;
            boolean zzciT;
            boolean zzciU;
            C0153zza zzciV;
            zzb zzciW;

            /* renamed from: com.google.android.gms.plus.service.v2whitelisted.models.zzc$zza$zza$zza  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0153zza extends FastSafeParcelableJsonResponse {
                public static final Parcelable.Creator<C0153zza> CREATOR = new zzg();
                private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
                final int mVersionCode;
                final Set<Integer> zzbZI;
                C0154zza zzciX;

                /* renamed from: com.google.android.gms.plus.service.v2whitelisted.models.zzc$zza$zza$zza$zza  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0154zza extends FastSafeParcelableJsonResponse {
                    public static final Parcelable.Creator<C0154zza> CREATOR = new zzh();
                    private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
                    final int mVersionCode;
                    String zzaTi;
                    final Set<Integer> zzbZI;
                    String zzciY;

                    static {
                        HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
                        zzbZH = hashMap;
                        hashMap.put("circleId", FastJsonResponse.Field.forString("circleId", 2));
                        zzbZH.put("circleSet", FastJsonResponse.Field.forString("circleSet", 3));
                    }

                    public C0154zza() {
                        this.mVersionCode = 1;
                        this.zzbZI = new HashSet();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    public C0154zza(Set<Integer> set, int i, String str, String str2) {
                        this.zzbZI = set;
                        this.mVersionCode = i;
                        this.zzaTi = str;
                        this.zzciY = str2;
                    }

                    public boolean equals(Object obj) {
                        if (obj instanceof C0154zza) {
                            if (this == obj) {
                                return true;
                            }
                            C0154zza c0154zza = (C0154zza) obj;
                            for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                                if (isFieldSet(field)) {
                                    if (!c0154zza.isFieldSet(field) || !getFieldValue(field).equals(c0154zza.getFieldValue(field))) {
                                        return false;
                                    }
                                } else if (c0154zza.isFieldSet(field)) {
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
                            if (safeParcelableFieldId == 3) {
                                return this.zzciY;
                            }
                            int safeParcelableFieldId2 = field.getSafeParcelableFieldId();
                            StringBuilder sb = new StringBuilder(38);
                            sb.append("Unknown safe parcelable id=");
                            sb.append(safeParcelableFieldId2);
                            throw new IllegalStateException(sb.toString());
                        }
                        return this.zzaTi;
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
                        zzh.zza(this, parcel, i);
                    }
                }

                static {
                    HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
                    zzbZH = hashMap;
                    hashMap.put("circle", FastJsonResponse.Field.forConcreteType("circle", 2, C0154zza.class));
                }

                public C0153zza() {
                    this.mVersionCode = 1;
                    this.zzbZI = new HashSet();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public C0153zza(Set<Integer> set, int i, C0154zza c0154zza) {
                    this.zzbZI = set;
                    this.mVersionCode = i;
                    this.zzciX = c0154zza;
                }

                public boolean equals(Object obj) {
                    if (obj instanceof C0153zza) {
                        if (this == obj) {
                            return true;
                        }
                        C0153zza c0153zza = (C0153zza) obj;
                        for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                            if (isFieldSet(field)) {
                                if (!c0153zza.isFieldSet(field) || !getFieldValue(field).equals(c0153zza.getFieldValue(field))) {
                                    return false;
                                }
                            } else if (c0153zza.isFieldSet(field)) {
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
                    if (field.getSafeParcelableFieldId() == 2) {
                        return this.zzciX;
                    }
                    int safeParcelableFieldId = field.getSafeParcelableFieldId();
                    StringBuilder sb = new StringBuilder(38);
                    sb.append("Unknown safe parcelable id=");
                    sb.append(safeParcelableFieldId);
                    throw new IllegalStateException(sb.toString());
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
                    zzg.zza(this, parcel, i);
                }
            }

            /* renamed from: com.google.android.gms.plus.service.v2whitelisted.models.zzc$zza$zza$zzb */
            /* loaded from: classes.dex */
            public static final class zzb extends FastSafeParcelableJsonResponse {
                public static final Parcelable.Creator<zzb> CREATOR = new zzi();
                private static final HashMap<String, FastJsonResponse.Field<?, ?>> zzbZH;
                final int mVersionCode;
                final Set<Integer> zzbZI;
                String zzceH;

                static {
                    HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
                    zzbZH = hashMap;
                    hashMap.put("personId", FastJsonResponse.Field.forString("personId", 2));
                }

                public zzb() {
                    this.mVersionCode = 1;
                    this.zzbZI = new HashSet();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public zzb(Set<Integer> set, int i, String str) {
                    this.zzbZI = set;
                    this.mVersionCode = i;
                    this.zzceH = str;
                }

                public boolean equals(Object obj) {
                    if (obj instanceof zzb) {
                        if (this == obj) {
                            return true;
                        }
                        zzb zzbVar = (zzb) obj;
                        for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                            if (isFieldSet(field)) {
                                if (!zzbVar.isFieldSet(field) || !getFieldValue(field).equals(zzbVar.getFieldValue(field))) {
                                    return false;
                                }
                            } else if (zzbVar.isFieldSet(field)) {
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
                    if (field.getSafeParcelableFieldId() == 2) {
                        return this.zzceH;
                    }
                    int safeParcelableFieldId = field.getSafeParcelableFieldId();
                    StringBuilder sb = new StringBuilder(38);
                    sb.append("Unknown safe parcelable id=");
                    sb.append(safeParcelableFieldId);
                    throw new IllegalStateException(sb.toString());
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
                    zzi.zza(this, parcel, i);
                }
            }

            static {
                HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
                zzbZH = hashMap;
                hashMap.put("allUsers", FastJsonResponse.Field.forBoolean("allUsers", 2));
                zzbZH.put("domainUsers", FastJsonResponse.Field.forBoolean("domainUsers", 3));
                zzbZH.put("membership", FastJsonResponse.Field.forConcreteType("membership", 4, C0153zza.class));
                zzbZH.put("person", FastJsonResponse.Field.forConcreteType("person", 5, zzb.class));
            }

            public C0152zza() {
                this.mVersionCode = 1;
                this.zzbZI = new HashSet();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public C0152zza(Set<Integer> set, int i, boolean z, boolean z2, C0153zza c0153zza, zzb zzbVar) {
                this.zzbZI = set;
                this.mVersionCode = i;
                this.zzciT = z;
                this.zzciU = z2;
                this.zzciV = c0153zza;
                this.zzciW = zzbVar;
            }

            public boolean equals(Object obj) {
                if (obj instanceof C0152zza) {
                    if (this == obj) {
                        return true;
                    }
                    C0152zza c0152zza = (C0152zza) obj;
                    for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                        if (isFieldSet(field)) {
                            if (!c0152zza.isFieldSet(field) || !getFieldValue(field).equals(c0152zza.getFieldValue(field))) {
                                return false;
                            }
                        } else if (c0152zza.isFieldSet(field)) {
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
                int safeParcelableFieldId = field.getSafeParcelableFieldId();
                if (safeParcelableFieldId == 2) {
                    z = this.zzciT;
                } else if (safeParcelableFieldId != 3) {
                    if (safeParcelableFieldId != 4) {
                        if (safeParcelableFieldId == 5) {
                            return this.zzciW;
                        }
                        int safeParcelableFieldId2 = field.getSafeParcelableFieldId();
                        StringBuilder sb = new StringBuilder(38);
                        sb.append("Unknown safe parcelable id=");
                        sb.append(safeParcelableFieldId2);
                        throw new IllegalStateException(sb.toString());
                    }
                    return this.zzciV;
                } else {
                    z = this.zzciU;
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
                zzf.zza(this, parcel, i);
            }
        }

        static {
            HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
            zzbZH = hashMap;
            hashMap.put("role", FastJsonResponse.Field.forString("role", 2));
            zzbZH.put("scope", FastJsonResponse.Field.forConcreteType("scope", 3, C0152zza.class));
        }

        public zza() {
            this.mVersionCode = 1;
            this.zzbZI = new HashSet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(Set<Integer> set, int i, String str, C0152zza c0152zza) {
            this.zzbZI = set;
            this.mVersionCode = i;
            this.zzciR = str;
            this.zzciS = c0152zza;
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
                if (safeParcelableFieldId == 3) {
                    return this.zzciS;
                }
                int safeParcelableFieldId2 = field.getSafeParcelableFieldId();
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unknown safe parcelable id=");
                sb.append(safeParcelableFieldId2);
                throw new IllegalStateException(sb.toString());
            }
            return this.zzciR;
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
            zze.zza(this, parcel, i);
        }
    }

    static {
        HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
        zzbZH = hashMap;
        hashMap.put("entries", FastJsonResponse.Field.forConcreteTypeArray("entries", 2, zza.class));
        zzbZH.put("predefinedEntries", FastJsonResponse.Field.forStrings("predefinedEntries", 3));
    }

    public zzc() {
        this.mVersionCode = 1;
        this.zzbZI = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzc(Set<Integer> set, int i, List<zza> list, List<String> list2) {
        this.zzbZI = set;
        this.mVersionCode = i;
        this.zzciP = list;
        this.zzciQ = list2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzc) {
            if (this == obj) {
                return true;
            }
            zzc zzcVar = (zzc) obj;
            for (FastJsonResponse.Field<?, ?> field : zzbZH.values()) {
                if (isFieldSet(field)) {
                    if (!zzcVar.isFieldSet(field) || !getFieldValue(field).equals(zzcVar.getFieldValue(field))) {
                        return false;
                    }
                } else if (zzcVar.isFieldSet(field)) {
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
            if (safeParcelableFieldId == 3) {
                return this.zzciQ;
            }
            int safeParcelableFieldId2 = field.getSafeParcelableFieldId();
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown safe parcelable id=");
            sb.append(safeParcelableFieldId2);
            throw new IllegalStateException(sb.toString());
        }
        return this.zzciP;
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
        zzd.zza(this, parcel, i);
    }
}
