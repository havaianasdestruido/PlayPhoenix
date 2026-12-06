package com.google.android.music.config.framework;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_ConfigEntry extends C$AutoValue_ConfigEntry {
    public static final Parcelable.Creator<AutoValue_ConfigEntry> CREATOR = new Parcelable.Creator<AutoValue_ConfigEntry>() { // from class: com.google.android.music.config.framework.AutoValue_ConfigEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ConfigEntry createFromParcel(Parcel in) {
            return new AutoValue_ConfigEntry(in.readString(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readLong(), in.readInt() == 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ConfigEntry[] newArray(int size) {
            return new AutoValue_ConfigEntry[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ConfigEntry(String name, int dataType, String internalStringValue, int internalIntegerValue, long internalLongValue, boolean internalBooleanValue) {
        super(name, dataType, internalStringValue, internalIntegerValue, internalLongValue, internalBooleanValue);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name());
        dest.writeInt(dataType());
        if (internalStringValue() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(internalStringValue());
        }
        dest.writeInt(internalIntegerValue());
        dest.writeLong(internalLongValue());
        dest.writeInt(internalBooleanValue() ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
