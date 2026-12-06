package com.google.android.music.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_ContainerStartContext extends C$AutoValue_ContainerStartContext {
    public static final Parcelable.Creator<AutoValue_ContainerStartContext> CREATOR = new Parcelable.Creator<AutoValue_ContainerStartContext>() { // from class: com.google.android.music.ads.AutoValue_ContainerStartContext.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ContainerStartContext createFromParcel(Parcel in) {
            return new AutoValue_ContainerStartContext(in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ContainerStartContext[] newArray(int size) {
            return new AutoValue_ContainerStartContext[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ContainerStartContext(String topLevelSituationId, String stationId, String contentCategory) {
        super(topLevelSituationId, stationId, contentCategory);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (getTopLevelSituationId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getTopLevelSituationId());
        }
        if (getStationId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getStationId());
        }
        if (getContentCategory() == null) {
            dest.writeInt(1);
            return;
        }
        dest.writeInt(0);
        dest.writeString(getContentCategory());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
