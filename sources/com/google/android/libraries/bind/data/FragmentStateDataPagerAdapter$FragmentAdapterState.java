package com.google.android.libraries.bind.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import com.google.android.libraries.bind.util.ParcelUtil;
import com.google.android.libraries.bind.util.Util;

/* loaded from: classes.dex */
class FragmentStateDataPagerAdapter$FragmentAdapterState implements Parcelable {
    public static final Parcelable.Creator<FragmentStateDataPagerAdapter$FragmentAdapterState> CREATOR = new Parcelable.Creator<FragmentStateDataPagerAdapter$FragmentAdapterState>() { // from class: com.google.android.libraries.bind.data.FragmentStateDataPagerAdapter$FragmentAdapterState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentStateDataPagerAdapter$FragmentAdapterState createFromParcel(Parcel parcel) {
            return new FragmentStateDataPagerAdapter$FragmentAdapterState(ParcelUtil.readObjectFromParcel(parcel, FragmentStateDataPagerAdapter$FragmentAdapterState.class.getClassLoader()), (Fragment.SavedState) parcel.readParcelable(FragmentStateDataPagerAdapter$FragmentAdapterState.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentStateDataPagerAdapter$FragmentAdapterState[] newArray(int i) {
            return new FragmentStateDataPagerAdapter$FragmentAdapterState[i];
        }
    };
    public final Object key;
    public final Fragment.SavedState state;

    public FragmentStateDataPagerAdapter$FragmentAdapterState(Object obj, Fragment.SavedState savedState) {
        this.key = obj;
        this.state = savedState;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FragmentStateDataPagerAdapter$FragmentAdapterState) {
            FragmentStateDataPagerAdapter$FragmentAdapterState fragmentStateDataPagerAdapter$FragmentAdapterState = (FragmentStateDataPagerAdapter$FragmentAdapterState) obj;
            return Util.objectsEqual(this.key, fragmentStateDataPagerAdapter$FragmentAdapterState.key) && Util.objectsEqual(this.state, fragmentStateDataPagerAdapter$FragmentAdapterState.state);
        }
        return false;
    }

    public int hashCode() {
        return Util.hashCode(this.key, this.state);
    }

    public String toString() {
        return String.format("key: %s, fragmentState: %s", this.key, this.state);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtil.writeObjectToParcel(this.key, parcel, i);
        parcel.writeParcelable(this.state, i);
    }
}
