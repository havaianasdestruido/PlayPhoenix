package com.google.android.music.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_AdInfo extends C$AutoValue_AdInfo {
    public static final Parcelable.Creator<AutoValue_AdInfo> CREATOR = new Parcelable.Creator<AutoValue_AdInfo>() { // from class: com.google.android.music.ads.AutoValue_AdInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AdInfo createFromParcel(Parcel in) {
            return new AutoValue_AdInfo(in.readString(), in.readInt() == 0 ? in.readString() : null, in.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AdInfo[] newArray(int size) {
            return new AutoValue_AdInfo[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_AdInfo(String companionSrcUrl, String companionClickthroughUrl, long durationMillis) {
        super(companionSrcUrl, companionClickthroughUrl, durationMillis);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(companionSrcUrl());
        if (companionClickthroughUrl() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(companionClickthroughUrl());
        }
        dest.writeLong(durationMillis());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
