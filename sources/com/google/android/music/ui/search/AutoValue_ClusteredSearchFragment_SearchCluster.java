package com.google.android.music.ui.search;

import android.content.Context;
import com.google.android.music.document.Document;
import com.google.android.music.search.SearchClusterInfo;
import com.google.android.music.ui.search.ClusteredSearchFragment;
import java.util.List;

/* loaded from: classes2.dex */
final class AutoValue_ClusteredSearchFragment_SearchCluster extends ClusteredSearchFragment.SearchCluster {
    private final SearchClusterInfo clusterInfo;
    private final Context context;
    private final List<Document> documents;
    private final int viewType;

    private AutoValue_ClusteredSearchFragment_SearchCluster(SearchClusterInfo clusterInfo, List<Document> documents, Context context, int viewType) {
        this.clusterInfo = clusterInfo;
        this.documents = documents;
        this.context = context;
        this.viewType = viewType;
    }

    @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster
    public SearchClusterInfo getClusterInfo() {
        return this.clusterInfo;
    }

    @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster
    public List<Document> getDocuments() {
        return this.documents;
    }

    @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster
    public Context getContext() {
        return this.context;
    }

    @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster
    public int getViewType() {
        return this.viewType;
    }

    public String toString() {
        String valueOf = String.valueOf(this.clusterInfo);
        String valueOf2 = String.valueOf(this.documents);
        String valueOf3 = String.valueOf(this.context);
        int i = this.viewType;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("SearchCluster{clusterInfo=");
        sb.append(valueOf);
        sb.append(", documents=");
        sb.append(valueOf2);
        sb.append(", context=");
        sb.append(valueOf3);
        sb.append(", viewType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ClusteredSearchFragment.SearchCluster) {
            ClusteredSearchFragment.SearchCluster searchCluster = (ClusteredSearchFragment.SearchCluster) o;
            return this.clusterInfo.equals(searchCluster.getClusterInfo()) && this.documents.equals(searchCluster.getDocuments()) && this.context.equals(searchCluster.getContext()) && this.viewType == searchCluster.getViewType();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.clusterInfo.hashCode() ^ 1000003) * 1000003) ^ this.documents.hashCode()) * 1000003) ^ this.context.hashCode()) * 1000003) ^ this.viewType;
    }

    /* loaded from: classes2.dex */
    static final class Builder extends ClusteredSearchFragment.SearchCluster.Builder {
        private SearchClusterInfo clusterInfo;
        private Context context;
        private List<Document> documents;
        private Integer viewType;

        @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster.Builder
        ClusteredSearchFragment.SearchCluster.Builder setClusterInfo(SearchClusterInfo clusterInfo) {
            if (clusterInfo == null) {
                throw new NullPointerException("Null clusterInfo");
            }
            this.clusterInfo = clusterInfo;
            return this;
        }

        @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster.Builder
        ClusteredSearchFragment.SearchCluster.Builder setDocuments(List<Document> documents) {
            if (documents == null) {
                throw new NullPointerException("Null documents");
            }
            this.documents = documents;
            return this;
        }

        @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster.Builder
        ClusteredSearchFragment.SearchCluster.Builder setContext(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster.Builder
        ClusteredSearchFragment.SearchCluster.Builder setViewType(int viewType) {
            this.viewType = Integer.valueOf(viewType);
            return this;
        }

        @Override // com.google.android.music.ui.search.ClusteredSearchFragment.SearchCluster.Builder
        ClusteredSearchFragment.SearchCluster build() {
            String concat = this.clusterInfo == null ? String.valueOf("").concat(" clusterInfo") : "";
            if (this.documents == null) {
                concat = String.valueOf(concat).concat(" documents");
            }
            if (this.context == null) {
                concat = String.valueOf(concat).concat(" context");
            }
            if (this.viewType == null) {
                concat = String.valueOf(concat).concat(" viewType");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ClusteredSearchFragment_SearchCluster(this.clusterInfo, this.documents, this.context, this.viewType.intValue());
        }
    }
}
