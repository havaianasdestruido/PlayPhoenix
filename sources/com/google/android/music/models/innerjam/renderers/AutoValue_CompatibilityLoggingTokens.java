package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_CompatibilityLoggingTokens extends C$AutoValue_CompatibilityLoggingTokens {
    public static final Parcelable.Creator<AutoValue_CompatibilityLoggingTokens> CREATOR = new Parcelable.Creator<AutoValue_CompatibilityLoggingTokens>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_CompatibilityLoggingTokens.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CompatibilityLoggingTokens createFromParcel(Parcel in) {
            return new AutoValue_CompatibilityLoggingTokens(in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CompatibilityLoggingTokens[] newArray(int size) {
            return new AutoValue_CompatibilityLoggingTokens[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_CompatibilityLoggingTokens(String infoCardCollectionType, String notificationPcampaignId) {
        super(infoCardCollectionType, notificationPcampaignId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getInfoCardCollectionType());
        dest.writeString(getNotificationPcampaignId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
