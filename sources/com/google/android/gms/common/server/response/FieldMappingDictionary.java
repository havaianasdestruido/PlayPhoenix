package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FieldMappingDictionary extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FieldMappingDictionary> CREATOR = new FieldMappingDictionaryCreator();
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> mDictionary;
    private final String mRootClassName;
    private final ArrayList<Entry> mSerializedDictionary = null;
    final int mVersionCode;

    /* loaded from: classes.dex */
    public class Entry extends AbstractSafeParcelable {
        public static final Parcelable.Creator<Entry> CREATOR = new FieldMappingDictionaryEntryCreator();
        final String className;
        final ArrayList<FieldMapPair> fieldMapping;
        final int versionCode;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Entry(int i, String str, ArrayList<FieldMapPair> arrayList) {
            this.versionCode = i;
            this.className = str;
            this.fieldMapping = arrayList;
        }

        Entry(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
            this.versionCode = 1;
            this.className = str;
            this.fieldMapping = convertToArrayList(map);
        }

        private static ArrayList<FieldMapPair> convertToArrayList(Map<String, FastJsonResponse.Field<?, ?>> map) {
            if (map == null) {
                return null;
            }
            ArrayList<FieldMapPair> arrayList = new ArrayList<>();
            for (String str : map.keySet()) {
                arrayList.add(new FieldMapPair(str, map.get(str)));
            }
            return arrayList;
        }

        HashMap<String, FastJsonResponse.Field<?, ?>> deserializeFieldMapping() {
            HashMap<String, FastJsonResponse.Field<?, ?>> hashMap = new HashMap<>();
            int size = ((ArrayList) Preconditions.checkNotNull(this.fieldMapping)).size();
            for (int i = 0; i < size; i++) {
                FieldMapPair fieldMapPair = this.fieldMapping.get(i);
                hashMap.put(fieldMapPair.key, fieldMapPair.value);
            }
            return hashMap;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            FieldMappingDictionaryEntryCreator.writeToParcel(this, parcel, i);
        }
    }

    /* loaded from: classes.dex */
    public class FieldMapPair extends AbstractSafeParcelable {
        public static final Parcelable.Creator<FieldMapPair> CREATOR = new FieldMapPairCreator();
        final String key;
        final FastJsonResponse.Field<?, ?> value;
        final int versionCode;

        /* JADX INFO: Access modifiers changed from: package-private */
        public FieldMapPair(int i, String str, FastJsonResponse.Field<?, ?> field) {
            this.versionCode = i;
            this.key = str;
            this.value = field;
        }

        FieldMapPair(String str, FastJsonResponse.Field<?, ?> field) {
            this.versionCode = 1;
            this.key = str;
            this.value = field;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            FieldMapPairCreator.writeToParcel(this, parcel, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldMappingDictionary(int i, ArrayList<Entry> arrayList, String str) {
        this.mVersionCode = i;
        this.mDictionary = deserialize(arrayList);
        this.mRootClassName = (String) Preconditions.checkNotNull(str);
        linkFields();
    }

    private static HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> deserialize(ArrayList<Entry> arrayList) {
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Entry entry = arrayList.get(i);
            hashMap.put(entry.className, entry.deserializeFieldMapping());
        }
        return hashMap;
    }

    public Map<String, FastJsonResponse.Field<?, ?>> getFieldMapping(String str) {
        return this.mDictionary.get(str);
    }

    public String getRootClassName() {
        return this.mRootClassName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<Entry> getSerializedDictionary() {
        ArrayList<Entry> arrayList = new ArrayList<>();
        for (String str : this.mDictionary.keySet()) {
            arrayList.add(new Entry(str, this.mDictionary.get(str)));
        }
        return arrayList;
    }

    public void linkFields() {
        for (String str : this.mDictionary.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.mDictionary.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).setFieldMappingDictionary(this);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.mDictionary.keySet()) {
            sb.append(str).append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.mDictionary.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ").append(str2).append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        FieldMappingDictionaryCreator.writeToParcel(this, parcel, i);
    }
}
