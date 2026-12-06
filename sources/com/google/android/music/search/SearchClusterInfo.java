package com.google.android.music.search;

import android.os.Parcelable;
import com.google.android.music.search.C$AutoValue_SearchClusterInfo;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class SearchClusterInfo implements Parcelable {
    public abstract int getCategory();

    public abstract int getClusterOrigin();

    public abstract int getClusterPosition();

    public abstract int getEndIndex();

    public abstract String getId();

    public abstract String getName();

    public abstract String getResultToken();

    public abstract int getStartIndex();

    public abstract int getType();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract SearchClusterInfo autoBuild();

        public abstract Builder setCategory(int category);

        public abstract Builder setClusterOrigin(int clusterOrigin);

        public abstract Builder setClusterPosition(int position);

        public abstract Builder setEndIndex(int endIndex);

        public abstract Builder setId(String id);

        public abstract Builder setName(String name);

        public abstract Builder setResultToken(String resultToken);

        public abstract Builder setStartIndex(int startIndex);

        public abstract Builder setType(int type);

        public SearchClusterInfo build() {
            SearchClusterInfo autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    void validate() {
        boolean z = getEndIndex() >= getStartIndex();
        int startIndex = getStartIndex();
        int endIndex = getEndIndex();
        StringBuilder sb = new StringBuilder(90);
        sb.append("start index must be before end index. They are currently start=");
        sb.append(startIndex);
        sb.append(" end=");
        sb.append(endIndex);
        Preconditions.checkState(z, sb.toString());
    }

    public int getLength() {
        return (getEndIndex() - getStartIndex()) + 1;
    }

    public static Builder newBuilder() {
        return new C$AutoValue_SearchClusterInfo.Builder();
    }
}
