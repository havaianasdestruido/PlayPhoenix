package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FieldMappingDictionary extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<FieldMappingDictionary> CREATOR = new zzb();
    final int mVersionCode;
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> zzaTS;
    private final ArrayList<Entry> zzaTT = null;
    private final String zzaTU;

    /* loaded from: classes.dex */
    public static class Entry extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<Entry> CREATOR = new zzc();
        final String className;
        final int versionCode;
        final ArrayList<FieldMapPair> zzaTV;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Entry(int i, String str, ArrayList<FieldMapPair> arrayList) {
            this.versionCode = i;
            this.className = str;
            this.zzaTV = arrayList;
        }

        Entry(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
            this.versionCode = 1;
            this.className = str;
            this.zzaTV = zzY(map);
        }

        private static ArrayList<FieldMapPair> zzY(Map<String, FastJsonResponse.Field<?, ?>> map) {
            if (map == null) {
                return null;
            }
            ArrayList<FieldMapPair> arrayList = new ArrayList<>();
            for (String str : map.keySet()) {
                arrayList.add(new FieldMapPair(str, map.get(str)));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzc.zza(this, parcel, i);
        }

        HashMap<String, FastJsonResponse.Field<?, ?>> zzAr() {
            HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
            int size = this.zzaTV.size();
            for (int i = 0; i < size; i++) {
                FieldMapPair fieldMapPair = this.zzaTV.get(i);
                hashMap.put(fieldMapPair.zzaA, fieldMapPair.zzaTW);
            }
            return hashMap;
        }
    }

    /* loaded from: classes.dex */
    public static class FieldMapPair extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<FieldMapPair> CREATOR = new zza();
        final int versionCode;
        final String zzaA;
        final FastJsonResponse.Field<?, ?> zzaTW;

        /* JADX INFO: Access modifiers changed from: package-private */
        public FieldMapPair(int i, String str, FastJsonResponse.Field<?, ?> field) {
            this.versionCode = i;
            this.zzaA = str;
            this.zzaTW = field;
        }

        FieldMapPair(String str, FastJsonResponse.Field<?, ?> field) {
            this.versionCode = 1;
            this.zzaA = str;
            this.zzaTW = field;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zza.zza(this, parcel, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldMappingDictionary(int i, ArrayList<Entry> arrayList, String str) {
        this.mVersionCode = i;
        this.zzaTS = zzi(arrayList);
        this.zzaTU = (String) zzac.zzC(str);
        linkFields();
    }

    private static HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> zzi(ArrayList<Entry> arrayList) {
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Entry entry = arrayList.get(i);
            hashMap.put(entry.className, entry.zzAr());
        }
        return hashMap;
    }

    public Map<String, FastJsonResponse.Field<?, ?>> getFieldMapping(String str) {
        return this.zzaTS.get(str);
    }

    public String getRootClassName() {
        return this.zzaTU;
    }

    public void linkFields() {
        for (String str : this.zzaTS.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.zzaTS.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).setFieldMappingDictionary(this);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.zzaTS.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.zzaTS.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<Entry> zzAq() {
        ArrayList<Entry> arrayList = new ArrayList<>();
        for (String str : this.zzaTS.keySet()) {
            arrayList.add(new Entry(str, this.zzaTS.get(str)));
        }
        return arrayList;
    }
}
