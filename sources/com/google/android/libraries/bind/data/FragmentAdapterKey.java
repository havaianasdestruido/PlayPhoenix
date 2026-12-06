package com.google.android.libraries.bind.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.bind.util.ParcelUtil;
import com.google.android.libraries.bind.util.Util;

/* loaded from: classes.dex */
public class FragmentAdapterKey implements Parcelable {
    public static final Parcelable.Creator<FragmentAdapterKey> CREATOR = new Parcelable.Creator<FragmentAdapterKey>() { // from class: com.google.android.libraries.bind.data.FragmentAdapterKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentAdapterKey createFromParcel(Parcel parcel) {
            return new FragmentAdapterKey(ParcelUtil.readObjectFromParcel(parcel, FragmentAdapterKey.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentAdapterKey[] newArray(int i) {
            return new FragmentAdapterKey[i];
        }
    };
    public final Object key;

    public FragmentAdapterKey(Object obj) {
        this.key = obj;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FragmentAdapterKey) {
            return Util.objectsEqual(this.key, ((FragmentAdapterKey) obj).key);
        }
        return false;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    public String toString() {
        return String.format("key: %s", this.key);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtil.writeObjectToParcel(this.key, parcel, i);
    }
}
