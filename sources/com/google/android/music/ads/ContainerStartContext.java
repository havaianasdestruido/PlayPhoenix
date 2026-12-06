package com.google.android.music.ads;

import android.os.Parcelable;
import com.google.android.music.ads.C$AutoValue_ContainerStartContext;

/* loaded from: classes.dex */
public abstract class ContainerStartContext implements Parcelable {

    /* loaded from: classes.dex */
    public static abstract class Builder {
        public abstract ContainerStartContext build();

        public abstract Builder setContentCategory(String contentCategory);

        public abstract Builder setStationId(String stationId);

        public abstract Builder setTopLevelSituationId(String topLevelSituationId);
    }

    public abstract String getContentCategory();

    public abstract String getStationId();

    public abstract String getTopLevelSituationId();

    public abstract Builder toBuilder();

    public static Builder builder() {
        return new C$AutoValue_ContainerStartContext.Builder();
    }
}
