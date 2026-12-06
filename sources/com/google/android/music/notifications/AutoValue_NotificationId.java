package com.google.android.music.notifications;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
final class AutoValue_NotificationId extends C$AutoValue_NotificationId {
    public static final Parcelable.Creator<AutoValue_NotificationId> CREATOR = new Parcelable.Creator<AutoValue_NotificationId>() { // from class: com.google.android.music.notifications.AutoValue_NotificationId.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_NotificationId createFromParcel(Parcel in) {
            return new AutoValue_NotificationId(in.readInt(), in.readInt() == 0 ? in.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_NotificationId[] newArray(int size) {
            return new AutoValue_NotificationId[size];
        }
    };

    AutoValue_NotificationId(int id, String tag) {
        super(id, tag);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id());
        if (tag() == null) {
            dest.writeInt(1);
            return;
        }
        dest.writeInt(0);
        dest.writeString(tag());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
