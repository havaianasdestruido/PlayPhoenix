package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InternalUrl extends C$AutoValue_InternalUrl {
    public static final Parcelable.Creator<AutoValue_InternalUrl> CREATOR = new Parcelable.Creator<AutoValue_InternalUrl>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_InternalUrl.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InternalUrl createFromParcel(Parcel in) {
            return new AutoValue_InternalUrl(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InternalUrl[] newArray(int size) {
            return new AutoValue_InternalUrl[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InternalUrl(String url) {
        super(url);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getUrl());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
