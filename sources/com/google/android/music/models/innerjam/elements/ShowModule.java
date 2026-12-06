package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.C$AutoValue_ShowModule;

/* loaded from: classes2.dex */
public abstract class ShowModule implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ShowModule build();

        public abstract Builder setModuleToken(String moduleToken);
    }

    public abstract String getModuleToken();

    public static Builder newBuilder() {
        return new C$AutoValue_ShowModule.Builder();
    }
}
