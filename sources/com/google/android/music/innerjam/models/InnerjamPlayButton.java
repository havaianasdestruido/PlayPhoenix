package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamPlayButton;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;

/* loaded from: classes2.dex */
public abstract class InnerjamPlayButton implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract InnerjamPlayButton build();

        public abstract Builder setBackgroundColor(int backgroundColor);

        public abstract Builder setForegroundColor(int foregroundColor);

        public abstract Builder setRingColor(int ringColor);

        public abstract Builder setSize(PlayButtonV1Proto.PlayButtonSize size);
    }

    public abstract int getBackgroundColor();

    public abstract int getForegroundColor();

    public abstract int getRingColor();

    public abstract PlayButtonV1Proto.PlayButtonSize getSize();

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamPlayButton.Builder();
    }
}
