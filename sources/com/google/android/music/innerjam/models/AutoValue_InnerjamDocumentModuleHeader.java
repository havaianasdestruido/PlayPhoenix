package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamDocumentModuleHeader extends C$AutoValue_InnerjamDocumentModuleHeader {
    public static final Parcelable.Creator<AutoValue_InnerjamDocumentModuleHeader> CREATOR = new Parcelable.Creator<AutoValue_InnerjamDocumentModuleHeader>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamDocumentModuleHeader.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamDocumentModuleHeader createFromParcel(Parcel in) {
            return new AutoValue_InnerjamDocumentModuleHeader(in.readString(), in.readInt() == 0 ? in.readString() : null, in.readString(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamDocumentModuleHeader[] newArray(int size) {
            return new AutoValue_InnerjamDocumentModuleHeader[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamDocumentModuleHeader(String token, String logToken, String title, int titleColor, String subtitle, int subtitleColor, String a11yText, String imageUrl, int scrimColor) {
        super(token, logToken, title, titleColor, subtitle, subtitleColor, a11yText, imageUrl, scrimColor);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getToken());
        if (getLogToken() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getLogToken());
        }
        dest.writeString(getTitle());
        dest.writeInt(getTitleColor());
        if (getSubtitle() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getSubtitle());
        }
        dest.writeInt(getSubtitleColor());
        if (getA11yText() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getA11yText());
        }
        if (getImageUrl() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getImageUrl());
        }
        dest.writeInt(getScrimColor());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
