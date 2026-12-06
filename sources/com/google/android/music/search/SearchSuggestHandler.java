package com.google.android.music.search;

import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import com.google.android.play.utils.collections.Sets;
import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class SearchSuggestHandler {
    public static final String[] ALLOWED_SUGGESTION_COLUMNS = {"suggestion", "source", "category", "subtitle", "art_url", "search_type", "metajam_id", "local_id", "album_metajam_id", "track_number", "station_seed_id", "station_seed_type", "playable", "wide_art_url"};
    protected final CancellationSignal mCancellationSignal;
    protected final Context mContext;
    protected final int mLimit;
    protected final String[] mProjection;
    protected final String mSearchQuery;

    public abstract Cursor querySuggest();

    /* JADX INFO: Access modifiers changed from: protected */
    public SearchSuggestHandler(Context context, String[] projection, String searchQuery, int limit, CancellationSignal cancellationSignal) {
        this.mContext = context;
        this.mProjection = projection;
        this.mSearchQuery = searchQuery;
        this.mCancellationSignal = cancellationSignal;
        this.mLimit = limit;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void validateProjectionForSuggest() {
        Set newHashSet = Sets.newHashSet(ALLOWED_SUGGESTION_COLUMNS);
        int i = 0;
        while (true) {
            String[] strArr = this.mProjection;
            if (i < strArr.length) {
                String str = strArr[i];
                StringBuilder sb = new StringBuilder(26);
                sb.append("column ");
                sb.append(i);
                sb.append(" is null");
                Preconditions.checkNotNull(str, sb.toString());
                boolean contains = newHashSet.contains(str);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 68);
                sb2.append("column ");
                sb2.append(i);
                sb2.append(" '");
                sb2.append(str);
                sb2.append("' is not an allowed column in a suggestion query");
                Preconditions.checkArgument(contains, sb2.toString());
                i++;
            } else {
                return;
            }
        }
    }
}
