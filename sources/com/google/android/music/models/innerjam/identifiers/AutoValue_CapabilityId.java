package com.google.android.music.models.innerjam.identifiers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.identifiers.v1.CapabilityIdV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_CapabilityId extends C$AutoValue_CapabilityId {
    public static final Parcelable.Creator<AutoValue_CapabilityId> CREATOR = new Parcelable.Creator<AutoValue_CapabilityId>() { // from class: com.google.android.music.models.innerjam.identifiers.AutoValue_CapabilityId.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CapabilityId createFromParcel(Parcel in) {
            return new AutoValue_CapabilityId((CapabilityIdV1Proto.CapabilityType) Enum.valueOf(CapabilityIdV1Proto.CapabilityType.class, in.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CapabilityId[] newArray(int size) {
            return new AutoValue_CapabilityId[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_CapabilityId(CapabilityIdV1Proto.CapabilityType type) {
        super(type);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getType().name());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
