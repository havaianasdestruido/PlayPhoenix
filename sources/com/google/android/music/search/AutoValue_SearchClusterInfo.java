package com.google.android.music.search;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_SearchClusterInfo extends C$AutoValue_SearchClusterInfo {
    public static final Parcelable.Creator<AutoValue_SearchClusterInfo> CREATOR = new Parcelable.Creator<AutoValue_SearchClusterInfo>() { // from class: com.google.android.music.search.AutoValue_SearchClusterInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SearchClusterInfo createFromParcel(Parcel in) {
            return new AutoValue_SearchClusterInfo(in.readInt(), in.readInt(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt(), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SearchClusterInfo[] newArray(int size) {
            return new AutoValue_SearchClusterInfo[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_SearchClusterInfo(int clusterPosition, int startIndex, int endIndex, String name, String id, String resultToken, int category, int type, int clusterOrigin) {
        super(clusterPosition, startIndex, endIndex, name, id, resultToken, category, type, clusterOrigin);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(getClusterPosition());
        dest.writeInt(getStartIndex());
        dest.writeInt(getEndIndex());
        if (getName() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getName());
        }
        if (getId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getId());
        }
        if (getResultToken() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getResultToken());
        }
        dest.writeInt(getCategory());
        dest.writeInt(getType());
        dest.writeInt(getClusterOrigin());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
