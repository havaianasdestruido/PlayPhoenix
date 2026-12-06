package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_NavigationAction extends C$AutoValue_NavigationAction {
    public static final Parcelable.Creator<AutoValue_NavigationAction> CREATOR = new Parcelable.Creator<AutoValue_NavigationAction>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_NavigationAction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_NavigationAction createFromParcel(Parcel in) {
            return new AutoValue_NavigationAction(in.readInt() == 0 ? in.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_NavigationAction[] newArray(int size) {
            return new AutoValue_NavigationAction[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_NavigationAction(String moduleToken) {
        super(moduleToken);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (getModuleToken() == null) {
            dest.writeInt(1);
            return;
        }
        dest.writeInt(0);
        dest.writeString(getModuleToken());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
