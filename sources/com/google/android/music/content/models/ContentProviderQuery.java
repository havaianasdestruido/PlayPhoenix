package com.google.android.music.content.models;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.content.models.AutoValue_ContentProviderQuery;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;

/* loaded from: classes.dex */
public abstract class ContentProviderQuery {
    public abstract ImmutableList<String> getProjection();

    public abstract String getSelection();

    public abstract ImmutableList<String> getSelectionArguments();

    public abstract String getSortOrder();

    public abstract Uri getUri();

    /* loaded from: classes.dex */
    public static abstract class Builder {
        public abstract ContentProviderQuery build();

        public abstract Builder setProjection(ImmutableList<String> projection);

        public abstract Builder setSelection(String selection);

        public abstract Builder setSelectionArguments(ImmutableList<String> selectionArguments);

        public abstract Builder setSortOrder(String sortOrder);

        public abstract Builder setUri(Uri uri);

        public Builder setProjection(String[] projection) {
            if (projection == null) {
                setProjection((ImmutableList<String>) null);
            } else {
                setProjection(ImmutableList.copyOf(projection));
            }
            return this;
        }

        public Builder setSelectionArguments(String[] selectionArguments) {
            if (selectionArguments == null) {
                setSelectionArguments((ImmutableList<String>) null);
            } else {
                setSelectionArguments(ImmutableList.copyOf(selectionArguments));
            }
            return this;
        }
    }

    public static Builder newBuilder() {
        return new AutoValue_ContentProviderQuery.Builder();
    }

    public ImmutableList<String> getEffectiveProjection(ImmutableSet<String> allProjectionColumns) {
        if (getProjection() == null) {
            return allProjectionColumns.asList();
        }
        assertProjectionIn(allProjectionColumns);
        return getProjection();
    }

    public ContentProviderQuery assertProjectionIn(ImmutableSet<String> validProjectionColumns) {
        if (getProjection() == null) {
            return this;
        }
        UnmodifiableIterator<String> it = getProjection().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!validProjectionColumns.contains(next)) {
                String valueOf = String.valueOf(next);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported projection column: ".concat(valueOf) : new String("Unsupported projection column: "));
            }
        }
        return this;
    }

    public ContentProviderQuery assertNoProjection() {
        Preconditions.checkArgument(getProjection() == null || getProjection().size() == 0, String.format("%s does not support projections", this));
        return this;
    }

    public ContentProviderQuery assertNoSelection() {
        Preconditions.checkArgument(TextUtils.isEmpty(getSelection()), String.format("%s does not support selections", this));
        Preconditions.checkArgument(getSelectionArguments() == null || getSelectionArguments().size() == 0, String.format("%s does not support selection arguments", this));
        return this;
    }

    public ContentProviderQuery assertNoSort() {
        Preconditions.checkArgument(TextUtils.isEmpty(getSortOrder()), String.format("%s does not support sorting", this));
        return this;
    }
}
