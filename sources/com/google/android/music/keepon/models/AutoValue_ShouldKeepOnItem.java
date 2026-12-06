package com.google.android.music.keepon.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_ShouldKeepOnItem extends C$AutoValue_ShouldKeepOnItem {
    public static final Parcelable.Creator<AutoValue_ShouldKeepOnItem> CREATOR = new Parcelable.Creator<AutoValue_ShouldKeepOnItem>() { // from class: com.google.android.music.keepon.models.AutoValue_ShouldKeepOnItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShouldKeepOnItem createFromParcel(Parcel in) {
            return new AutoValue_ShouldKeepOnItem(in.readInt() == 0 ? Long.valueOf(in.readLong()) : null, in.readLong(), in.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShouldKeepOnItem[] newArray(int size) {
            return new AutoValue_ShouldKeepOnItem[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ShouldKeepOnItem(Long id, long keepOnId, long musicId) {
        super(id, keepOnId, musicId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (getId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeLong(getId().longValue());
        }
        dest.writeLong(getKeepOnId());
        dest.writeLong(getMusicId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
