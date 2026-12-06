package com.google.android.music.store;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.ContainerDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_ContainerDescriptor extends C$AutoValue_ContainerDescriptor {
    public static final Parcelable.Creator<AutoValue_ContainerDescriptor> CREATOR = new Parcelable.Creator<AutoValue_ContainerDescriptor>() { // from class: com.google.android.music.store.AutoValue_ContainerDescriptor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ContainerDescriptor createFromParcel(Parcel in) {
            return new AutoValue_ContainerDescriptor((ContainerDescriptor.Type) Enum.valueOf(ContainerDescriptor.Type.class, in.readString()), in.readLong(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ContainerDescriptor[] newArray(int size) {
            return new AutoValue_ContainerDescriptor[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ContainerDescriptor(ContainerDescriptor.Type type, long localId, String name, String externalId, String externalData) {
        super(type, localId, name, externalId, externalData);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getType().name());
        dest.writeLong(getLocalId());
        if (getName() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getName());
        }
        if (getExternalId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getExternalId());
        }
        if (getExternalData() == null) {
            dest.writeInt(1);
            return;
        }
        dest.writeInt(0);
        dest.writeString(getExternalData());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
