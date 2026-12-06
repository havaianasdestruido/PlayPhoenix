package com.google.android.music.browse;

import android.os.Bundle;
import com.google.android.music.browse.AutoValue_MediaClusterMappingInfo;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaClusterMappingInfo {
    public abstract int getEndIndex();

    public abstract int getStartIndex();

    public abstract String getTitle();

    /* loaded from: classes.dex */
    public static abstract class Builder {
        abstract MediaClusterMappingInfo autoBuild();

        public abstract Builder setEndIndex(int endIndex);

        public abstract Builder setStartIndex(int startIndex);

        public abstract Builder setTitle(String title);

        public MediaClusterMappingInfo build() {
            MediaClusterMappingInfo autoBuild = autoBuild();
            Preconditions.checkState(autoBuild.getEndIndex() >= autoBuild.getStartIndex(), "'endIndex' must be greater than 'startIndex'");
            return autoBuild;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("title", getTitle());
        bundle.putInt("startIndex", getStartIndex());
        bundle.putInt("endIndex", getEndIndex());
        return bundle;
    }

    public static ArrayList<Bundle> toBundleArrayList(List<MediaClusterMappingInfo> clusters) {
        return convertList(clusters, MediaClusterMappingInfo$$Lambda$0.$instance);
    }

    public static Builder newBuilder() {
        return new AutoValue_MediaClusterMappingInfo.Builder();
    }

    private static <INPUT_TYPE, OUTPUT_TYPE> ArrayList<OUTPUT_TYPE> convertList(List<INPUT_TYPE> input, Function<INPUT_TYPE, OUTPUT_TYPE> transformer) {
        return (ArrayList) FluentIterable.from(input).transform(transformer).copyInto(new ArrayList());
    }
}
