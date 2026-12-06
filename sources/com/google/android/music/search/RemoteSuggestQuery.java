package com.google.android.music.search;

import android.content.Context;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.QuerySuggestionResponse;
import com.google.android.music.store.ContentCache;
import java.io.IOException;

/* loaded from: classes2.dex */
public class RemoteSuggestQuery {
    private final ContentCache mCache;
    protected final Context mContext;
    private final String mQuery;
    private QuerySuggestionResponse mResponse;

    public QuerySuggestionResponse getResponse() {
        return this.mResponse;
    }

    public RemoteSuggestQuery(Context context, String query) {
        this.mContext = context;
        this.mQuery = query;
        this.mCache = ContentCache.getInstance(context);
    }

    public void blockingQuerySuggest() {
        QuerySuggestionResponse searchSuggestResponse = this.mCache.getSearchSuggestResponse(this.mQuery);
        if (searchSuggestResponse == null) {
            try {
                searchSuggestResponse = Factory.getMusicCloud(this.mContext).searchSuggest(this.mQuery);
                if (searchSuggestResponse == null) {
                    return;
                }
                this.mCache.putSearchSuggestResponse(this.mQuery, this.mResponse);
            } catch (IOException e) {
            } catch (InterruptedException e2) {
            }
        }
        this.mResponse = searchSuggestResponse;
    }
}
