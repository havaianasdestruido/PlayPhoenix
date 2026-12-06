package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new StringToIntConverterCreator();
    private final SparseArray<String> mIntToStringMap;
    private final ArrayList<Entry> mSerializedMap;
    private final HashMap<String, Integer> mStringToIntMap;
    final int mVersionCode;

    /* loaded from: classes.dex */
    public final class Entry extends AbstractSafeParcelable {
        public static final Parcelable.Creator<Entry> CREATOR = new StringToIntConverterEntryCreator();
        final int intValue;
        final String stringValue;
        final int versionCode;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Entry(int i, String str, int i2) {
            this.versionCode = i;
            this.stringValue = str;
            this.intValue = i2;
        }

        Entry(String str, int i) {
            this.versionCode = 1;
            this.stringValue = str;
            this.intValue = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            StringToIntConverterEntryCreator.writeToParcel(this, parcel, i);
        }
    }

    public StringToIntConverter() {
        this.mVersionCode = 1;
        this.mStringToIntMap = new HashMap<>();
        this.mIntToStringMap = new SparseArray<>();
        this.mSerializedMap = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StringToIntConverter(int i, ArrayList<Entry> arrayList) {
        this.mVersionCode = i;
        this.mStringToIntMap = new HashMap<>();
        this.mIntToStringMap = new SparseArray<>();
        this.mSerializedMap = null;
        deserialize(arrayList);
    }

    private void deserialize(ArrayList<Entry> arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Entry entry = arrayList.get(i);
            add(entry.stringValue, entry.intValue);
        }
    }

    public StringToIntConverter add(String str, int i) {
        this.mStringToIntMap.put(str, Integer.valueOf(i));
        this.mIntToStringMap.put(i, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public String convertBack(Integer num) {
        String str = this.mIntToStringMap.get(num.intValue());
        return (str == null && this.mStringToIntMap.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<Entry> getSerializedMap() {
        ArrayList<Entry> arrayList = new ArrayList<>();
        for (String str : this.mStringToIntMap.keySet()) {
            arrayList.add(new Entry(str, this.mStringToIntMap.get(str).intValue()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        StringToIntConverterCreator.writeToParcel(this, parcel, i);
    }
}
