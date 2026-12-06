package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.C$AutoValue_ExternalUrl;
import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;

/* loaded from: classes2.dex */
public abstract class ExternalUrl implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ExternalUrl build();

        public abstract Builder setUrl(String url);
    }

    public abstract String getUrl();

    public static Builder newBuilder() {
        return new C$AutoValue_ExternalUrl.Builder();
    }

    public static ExternalUrl fromProto(ActionListV1Proto.ExternalUrl externalUrlProto) {
        return newBuilder().setUrl(externalUrlProto.getUrl()).build();
    }
}
