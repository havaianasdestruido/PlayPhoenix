package com.google.android.libraries.bind.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import com.google.android.libraries.bind.util.ParcelUtil;
import com.google.android.libraries.bind.util.Util;

/* loaded from: classes.dex */
public abstract class FragmentStateDataPagerAdapter extends FragmentDataPagerAdapter {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FragmentAdapterState implements Parcelable {
        public static final Parcelable.Creator<FragmentAdapterState> CREATOR = new Parcelable.Creator<FragmentAdapterState>() { // from class: com.google.android.libraries.bind.data.FragmentStateDataPagerAdapter.FragmentAdapterState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FragmentAdapterState createFromParcel(Parcel source) {
                return new FragmentAdapterState(ParcelUtil.readObjectFromParcel(source, FragmentAdapterState.class.getClassLoader()), (Fragment.SavedState) source.readParcelable(FragmentAdapterState.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FragmentAdapterState[] newArray(int size) {
                return new FragmentAdapterState[size];
            }
        };
        public final Object key;
        public final Fragment.SavedState state;

        public FragmentAdapterState(Object key, Fragment.SavedState state) {
            this.key = key;
            this.state = state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof FragmentAdapterState) {
                FragmentAdapterState fragmentAdapterState = (FragmentAdapterState) other;
                return Util.objectsEqual(this.key, fragmentAdapterState.key) && Util.objectsEqual(this.state, fragmentAdapterState.state);
            }
            return false;
        }

        public int hashCode() {
            return Util.hashCode(this.key, this.state);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return String.format("key: %s, fragmentState: %s", this.key, this.state);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            ParcelUtil.writeObjectToParcel(this.key, dest, flags);
            dest.writeParcelable(this.state, flags);
        }
    }
}
