package com.google.android.music.keepon.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.activitymanagement.KeepOnManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_KeepOnItem extends C$AutoValue_KeepOnItem {
    public static final Parcelable.Creator<AutoValue_KeepOnItem> CREATOR = new Parcelable.Creator<AutoValue_KeepOnItem>() { // from class: com.google.android.music.keepon.models.AutoValue_KeepOnItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnItem createFromParcel(Parcel in) {
            return new AutoValue_KeepOnItem(in.readLong(), (KeepOnManager.Item) in.readParcelable(KeepOnItem.class.getClassLoader()), in.readLong(), in.readLong(), in.readLong(), in.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_KeepOnItem[] newArray(int size) {
            return new AutoValue_KeepOnItem[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnItem(long id, KeepOnManager.Item item, long songCount, long downloadedSongCount, long containerSizeInBytes, long dateAdded) {
        super(id, item, songCount, downloadedSongCount, containerSizeInBytes, dateAdded);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(getId());
        dest.writeParcelable(getItem(), flags);
        dest.writeLong(getSongCount());
        dest.writeLong(getDownloadedSongCount());
        dest.writeLong(getContainerSizeInBytes());
        dest.writeLong(getDateAdded());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
