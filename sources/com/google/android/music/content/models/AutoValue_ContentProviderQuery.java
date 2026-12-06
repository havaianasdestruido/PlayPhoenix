package com.google.android.music.content.models;

import android.net.Uri;
import com.google.android.music.content.models.ContentProviderQuery;
import com.google.common.collect.ImmutableList;

/* loaded from: classes.dex */
final class AutoValue_ContentProviderQuery extends ContentProviderQuery {
    private final ImmutableList<String> projection;
    private final String selection;
    private final ImmutableList<String> selectionArguments;
    private final String sortOrder;
    private final Uri uri;

    private AutoValue_ContentProviderQuery(Uri uri, ImmutableList<String> projection, String selection, ImmutableList<String> selectionArguments, String sortOrder) {
        this.uri = uri;
        this.projection = projection;
        this.selection = selection;
        this.selectionArguments = selectionArguments;
        this.sortOrder = sortOrder;
    }

    @Override // com.google.android.music.content.models.ContentProviderQuery
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.google.android.music.content.models.ContentProviderQuery
    public ImmutableList<String> getProjection() {
        return this.projection;
    }

    @Override // com.google.android.music.content.models.ContentProviderQuery
    public String getSelection() {
        return this.selection;
    }

    @Override // com.google.android.music.content.models.ContentProviderQuery
    public ImmutableList<String> getSelectionArguments() {
        return this.selectionArguments;
    }

    @Override // com.google.android.music.content.models.ContentProviderQuery
    public String getSortOrder() {
        return this.sortOrder;
    }

    public String toString() {
        String valueOf = String.valueOf(this.uri);
        String valueOf2 = String.valueOf(this.projection);
        String str = this.selection;
        String valueOf3 = String.valueOf(this.selectionArguments);
        String str2 = this.sortOrder;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 84 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(valueOf3).length() + String.valueOf(str2).length());
        sb.append("ContentProviderQuery{uri=");
        sb.append(valueOf);
        sb.append(", projection=");
        sb.append(valueOf2);
        sb.append(", selection=");
        sb.append(str);
        sb.append(", selectionArguments=");
        sb.append(valueOf3);
        sb.append(", sortOrder=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        ImmutableList<String> immutableList;
        String str;
        ImmutableList<String> immutableList2;
        if (o == this) {
            return true;
        }
        if (o instanceof ContentProviderQuery) {
            ContentProviderQuery contentProviderQuery = (ContentProviderQuery) o;
            if (this.uri.equals(contentProviderQuery.getUri()) && ((immutableList = this.projection) != null ? immutableList.equals(contentProviderQuery.getProjection()) : contentProviderQuery.getProjection() == null) && ((str = this.selection) != null ? str.equals(contentProviderQuery.getSelection()) : contentProviderQuery.getSelection() == null) && ((immutableList2 = this.selectionArguments) != null ? immutableList2.equals(contentProviderQuery.getSelectionArguments()) : contentProviderQuery.getSelectionArguments() == null)) {
                String str2 = this.sortOrder;
                if (str2 == null) {
                    if (contentProviderQuery.getSortOrder() == null) {
                        return true;
                    }
                } else if (str2.equals(contentProviderQuery.getSortOrder())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.uri.hashCode() ^ 1000003) * 1000003;
        ImmutableList<String> immutableList = this.projection;
        int hashCode2 = (hashCode ^ (immutableList == null ? 0 : immutableList.hashCode())) * 1000003;
        String str = this.selection;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        ImmutableList<String> immutableList2 = this.selectionArguments;
        int hashCode4 = (hashCode3 ^ (immutableList2 == null ? 0 : immutableList2.hashCode())) * 1000003;
        String str2 = this.sortOrder;
        return hashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    /* loaded from: classes.dex */
    static final class Builder extends ContentProviderQuery.Builder {
        private ImmutableList<String> projection;
        private String selection;
        private ImmutableList<String> selectionArguments;
        private String sortOrder;
        private Uri uri;

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery.Builder setUri(Uri uri) {
            if (uri == null) {
                throw new NullPointerException("Null uri");
            }
            this.uri = uri;
            return this;
        }

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery.Builder setProjection(ImmutableList<String> projection) {
            this.projection = projection;
            return this;
        }

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery.Builder setSelection(String selection) {
            this.selection = selection;
            return this;
        }

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery.Builder setSelectionArguments(ImmutableList<String> selectionArguments) {
            this.selectionArguments = selectionArguments;
            return this;
        }

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery.Builder setSortOrder(String sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

        @Override // com.google.android.music.content.models.ContentProviderQuery.Builder
        public ContentProviderQuery build() {
            String concat = this.uri == null ? String.valueOf("").concat(" uri") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ContentProviderQuery(this.uri, this.projection, this.selection, this.selectionArguments, this.sortOrder);
        }
    }
}
