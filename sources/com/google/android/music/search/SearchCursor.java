package com.google.android.music.search;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.os.Bundle;
import com.google.android.music.document.Document;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchCursor extends ColumnIndexableCursor {
    private boolean mSetClassLoaderOnExtras;

    public SearchCursor(Cursor cursor) {
        super(cursor);
    }

    public static SearchCursor fromCursorList(List<Cursor> cursorList, String[] projection) {
        if (cursorList.size() == 0) {
            return new SearchCursor(new MatrixCursor(projection));
        }
        return new SearchCursor(new MergeCursor((Cursor[]) cursorList.toArray(new Cursor[0])));
    }

    public void setClusterList(List<SearchClusterInfo> clusters) {
        Preconditions.checkNotNull(clusters, "clusters must not be null");
        for (int i = 0; i < clusters.size(); i++) {
            if (clusters.get(i) == null) {
                StringBuilder sb = new StringBuilder(82);
                sb.append("clusters may not contain null entries. first null entry is at position ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        getOrCreateExtras().putParcelableArrayList("clusters", new ArrayList<>(clusters));
    }

    @Override // com.google.android.music.utils.ColumnIndexableCursor, android.database.Cursor
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        if (extras == Bundle.EMPTY) {
            return extras;
        }
        if (!this.mSetClassLoaderOnExtras) {
            extras.setClassLoader(AutoValue_SearchClusterInfo.class.getClassLoader());
            this.mSetClassLoaderOnExtras = true;
        }
        return extras;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setLocalOnly(boolean localOnly) {
        getOrCreateExtras().putBoolean("localOnly", localOnly);
    }

    public boolean isConnectionTimeout() {
        return getExtras().getBoolean("timeout", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setConnectionTimeout(boolean timeout) {
        getOrCreateExtras().putBoolean("timeout", timeout);
    }

    public String getQuery() {
        return getExtras().getString("query", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setQuery(String query) {
        getOrCreateExtras().putString("query", query);
    }

    public String getSuggestedQuery() {
        return getExtras().getString("suggestedQuery");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSuggestedQuery(String suggestion) {
        getOrCreateExtras().putString("suggestedQuery", suggestion);
    }

    public int getClusterCount() {
        Bundle extras = getExtras();
        Preconditions.checkState((extras == null || extras == Bundle.EMPTY) ? false : true, "Extras bundle must not be empty, but it is");
        return extras.getParcelableArrayList("clusters").size();
    }

    public ClusterIterable getClusterIterable(Context context, int position) {
        return new ClusterIterable(context, this, position);
    }

    public SearchClusterInfo getClusterInfo(int position) {
        Bundle extras = getExtras();
        if (extras.equals(Bundle.EMPTY)) {
            return null;
        }
        extras.setClassLoader(AutoValue_SearchClusterInfo.class.getClassLoader());
        return (SearchClusterInfo) extras.getParcelableArrayList("clusters").get(position);
    }

    /* loaded from: classes2.dex */
    public static class ClusterIterable implements Iterable<Document> {
        public final SearchClusterInfo cluster;
        private final Context mContext;
        private final SearchCursor mCursor;
        private final String mQuery;

        ClusterIterable(Context context, SearchCursor cursor, int clusterIndex) {
            Preconditions.checkNotNull(context, "context must not be null");
            Preconditions.checkNotNull(cursor, "cursor must not be null");
            this.mContext = context;
            this.mCursor = cursor;
            this.mQuery = cursor.getQuery();
            Bundle extras = this.mCursor.getExtras();
            extras.setClassLoader(AutoValue_SearchClusterInfo.class.getClassLoader());
            this.cluster = (SearchClusterInfo) extras.getParcelableArrayList("clusters").get(clusterIndex);
        }

        @Override // java.lang.Iterable
        public Iterator<Document> iterator() {
            return new Iterator<Document>() { // from class: com.google.android.music.search.SearchCursor.ClusterIterable.1
                int currentIndex;

                {
                    this.currentIndex = ClusterIterable.this.cluster.getStartIndex();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.currentIndex <= ClusterIterable.this.cluster.getEndIndex();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Iterator
                public Document next() {
                    ClusterIterable.this.mCursor.moveToPosition(this.currentIndex);
                    this.currentIndex++;
                    return SearchDocumentBuilder.getDocument(ClusterIterable.this.mContext, ClusterIterable.this.mCursor, ClusterIterable.this.cluster, ClusterIterable.this.mQuery);
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException("Remove not supported on Cursor");
                }
            };
        }
    }
}
