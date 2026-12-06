package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_ExternalUrl extends C$AutoValue_ExternalUrl {
    public static final Parcelable.Creator<AutoValue_ExternalUrl> CREATOR = new Parcelable.Creator<AutoValue_ExternalUrl>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_ExternalUrl.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ExternalUrl createFromParcel(Parcel in) {
            return new AutoValue_ExternalUrl(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ExternalUrl[] newArray(int size) {
            return new AutoValue_ExternalUrl[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ExternalUrl(String url) {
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
