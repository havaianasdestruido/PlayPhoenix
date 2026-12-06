package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_ShowModule extends C$AutoValue_ShowModule {
    public static final Parcelable.Creator<AutoValue_ShowModule> CREATOR = new Parcelable.Creator<AutoValue_ShowModule>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_ShowModule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShowModule createFromParcel(Parcel in) {
            return new AutoValue_ShowModule(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_ShowModule[] newArray(int size) {
            return new AutoValue_ShowModule[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ShowModule(String moduleToken) {
        super(moduleToken);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getModuleToken());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
