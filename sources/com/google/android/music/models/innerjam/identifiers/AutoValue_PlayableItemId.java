package com.google.android.music.models.innerjam.identifiers;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_PlayableItemId extends C$AutoValue_PlayableItemId {
    public static final Parcelable.Creator<AutoValue_PlayableItemId> CREATOR = new Parcelable.Creator<AutoValue_PlayableItemId>() { // from class: com.google.android.music.models.innerjam.identifiers.AutoValue_PlayableItemId.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PlayableItemId createFromParcel(Parcel in) {
            return new AutoValue_PlayableItemId(in.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PlayableItemId[] newArray(int size) {
            return new AutoValue_PlayableItemId[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_PlayableItemId(byte[] playableItemIdBytes) {
        super(playableItemIdBytes);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(getPlayableItemIdBytes());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
