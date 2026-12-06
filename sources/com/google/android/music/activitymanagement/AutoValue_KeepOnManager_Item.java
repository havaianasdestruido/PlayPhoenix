package com.google.android.music.activitymanagement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_KeepOnManager_Item extends C$AutoValue_KeepOnManager_Item {
    public static final Parcelable.Creator<AutoValue_KeepOnManager_Item> CREATOR = new Parcelable.Creator<AutoValue_KeepOnManager_Item>() { // from class: com.google.android.music.activitymanagement.AutoValue_KeepOnManager_Item.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnManager_Item createFromParcel(Parcel in) {
            return new AutoValue_KeepOnManager_Item(in.readInt(), in.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnManager_Item[] newArray(int size) {
            return new AutoValue_KeepOnManager_Item[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnManager_Item(int type, long id) {
        super(type, id);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(getType());
        dest.writeLong(getId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
