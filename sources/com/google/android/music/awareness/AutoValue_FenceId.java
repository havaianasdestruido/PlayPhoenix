package com.google.android.music.awareness;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_FenceId extends C$AutoValue_FenceId {
    public static final Parcelable.Creator<AutoValue_FenceId> CREATOR = new Parcelable.Creator<AutoValue_FenceId>() { // from class: com.google.android.music.awareness.AutoValue_FenceId.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FenceId createFromParcel(Parcel in) {
            return new AutoValue_FenceId(in.readInt(), in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_FenceId[] newArray(int size) {
            return new AutoValue_FenceId[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_FenceId(int accountId, String moduleName, String fenceName) {
        super(accountId, moduleName, fenceName);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(accountId());
        dest.writeString(moduleName());
        dest.writeString(fenceName());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
