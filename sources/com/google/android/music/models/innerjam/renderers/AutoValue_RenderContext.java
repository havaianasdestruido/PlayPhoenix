package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_RenderContext extends C$AutoValue_RenderContext {
    public static final Parcelable.Creator<AutoValue_RenderContext> CREATOR = new Parcelable.Creator<AutoValue_RenderContext>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_RenderContext.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_RenderContext createFromParcel(Parcel in) {
            return new AutoValue_RenderContext(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_RenderContext[] newArray(int size) {
            return new AutoValue_RenderContext[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_RenderContext(String logToken) {
        super(logToken);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getLogToken());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
