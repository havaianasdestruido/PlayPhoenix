package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.identifiers.PlayableItemId;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_StartPlayableItem extends C$AutoValue_StartPlayableItem {
    public static final Parcelable.Creator<AutoValue_StartPlayableItem> CREATOR = new Parcelable.Creator<AutoValue_StartPlayableItem>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_StartPlayableItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_StartPlayableItem createFromParcel(Parcel in) {
            return new AutoValue_StartPlayableItem((PlayableItemId) in.readParcelable(StartPlayableItem.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_StartPlayableItem[] newArray(int size) {
            return new AutoValue_StartPlayableItem[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_StartPlayableItem(PlayableItemId itemId) {
        super(itemId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getItemId(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
