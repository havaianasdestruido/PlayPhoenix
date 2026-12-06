package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.config.framework.ConfigEntry;

/* loaded from: classes2.dex */
final class AutoValue_SetUserSetting extends C$AutoValue_SetUserSetting {
    public static final Parcelable.Creator<AutoValue_SetUserSetting> CREATOR = new Parcelable.Creator<AutoValue_SetUserSetting>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_SetUserSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SetUserSetting createFromParcel(Parcel in) {
            return new AutoValue_SetUserSetting((ConfigEntry) in.readParcelable(SetUserSetting.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SetUserSetting[] newArray(int size) {
            return new AutoValue_SetUserSetting[size];
        }
    };

    AutoValue_SetUserSetting(ConfigEntry userSettingEntry) {
        super(userSettingEntry);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getUserSettingEntry(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
