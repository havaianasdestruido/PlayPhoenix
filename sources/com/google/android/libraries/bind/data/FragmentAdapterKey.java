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
        public FragmentAdapterKey createFromParcel(Parcel source) {
            return new FragmentAdapterKey(ParcelUtil.readObjectFromParcel(source, FragmentAdapterKey.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentAdapterKey[] newArray(int size) {
            return new FragmentAdapterKey[size];
        }
    };
    public final Object key;

    public FragmentAdapterKey(Object key) {
        this.key = key;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof FragmentAdapterKey) {
            return Util.objectsEqual(this.key, ((FragmentAdapterKey) other).key);
        }
        return false;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("key: %s", this.key);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtil.writeObjectToParcel(this.key, dest, flags);
    }
}
