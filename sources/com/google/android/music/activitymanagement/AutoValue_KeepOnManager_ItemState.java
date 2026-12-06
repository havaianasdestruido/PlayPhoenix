package com.google.android.music.activitymanagement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_KeepOnManager_ItemState extends C$AutoValue_KeepOnManager_ItemState {
    public static final Parcelable.Creator<AutoValue_KeepOnManager_ItemState> CREATOR = new Parcelable.Creator<AutoValue_KeepOnManager_ItemState>() { // from class: com.google.android.music.activitymanagement.AutoValue_KeepOnManager_ItemState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnManager_ItemState createFromParcel(Parcel in) {
            return new AutoValue_KeepOnManager_ItemState(in.readInt() == 1, in.readInt() == 1, in.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnManager_ItemState[] newArray(int size) {
            return new AutoValue_KeepOnManager_ItemState[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnManager_ItemState(boolean isPinned, boolean isAutoPinned, float downloadFraction) {
        super(isPinned, isAutoPinned, downloadFraction);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(getIsPinned() ? 1 : 0);
        dest.writeInt(getIsAutoPinned() ? 1 : 0);
        dest.writeFloat(getDownloadFraction());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
