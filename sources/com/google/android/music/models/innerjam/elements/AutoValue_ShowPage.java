package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
final class AutoValue_ShowPage extends C$AutoValue_ShowPage {
    public static final Parcelable.Creator<AutoValue_ShowPage> CREATOR = new Parcelable.Creator<AutoValue_ShowPage>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_ShowPage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShowPage createFromParcel(Parcel in) {
            return new AutoValue_ShowPage(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShowPage[] newArray(int size) {
            return new AutoValue_ShowPage[size];
        }
    };

    AutoValue_ShowPage(String pageToken) {
        super(pageToken);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getPageToken());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
