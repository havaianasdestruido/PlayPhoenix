package com.google.android.music.download.cache;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class StorageSizes implements Parcelable {
    public static final Parcelable.Creator<StorageSizes> CREATOR = new Parcelable.Creator<StorageSizes>() { // from class: com.google.android.music.download.cache.StorageSizes.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StorageSizes createFromParcel(Parcel p) {
            return new StorageSizes(p);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StorageSizes[] newArray(int size) {
            return new StorageSizes[size];
        }
    };
    private final long mFreeBytes;
    private final long mMusicBytes;
    private final long mNotDownloadedBytes;
    private final long mTotalBytes;

    public StorageSizes(long totalBytes, long musicBytes, long freeBytes, long notDownloadedBytes) {
        this.mTotalBytes = totalBytes;
        this.mMusicBytes = musicBytes;
        this.mFreeBytes = freeBytes;
        this.mNotDownloadedBytes = notDownloadedBytes;
    }

    private StorageSizes(Parcel p) {
        this.mTotalBytes = p.readLong();
        this.mMusicBytes = p.readLong();
        this.mFreeBytes = p.readLong();
        this.mNotDownloadedBytes = p.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mTotalBytes);
        dest.writeLong(this.mMusicBytes);
        dest.writeLong(this.mFreeBytes);
        dest.writeLong(this.mNotDownloadedBytes);
    }

    public long getTotalBytes() {
        return this.mTotalBytes;
    }

    public long getMusicBytes() {
        return this.mMusicBytes;
    }

    public long getFreeBytes() {
        return this.mFreeBytes;
    }

    public long getNotDownloadedBytes() {
        return this.mNotDownloadedBytes;
    }

    public String toString() {
        return "[mTotalBytes=" + this.mTotalBytes + " mMusicBytes=" + this.mMusicBytes + " mFreeBytes=" + this.mFreeBytes + " mNotDownloadedBytes=" + this.mNotDownloadedBytes + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
