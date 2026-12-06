package com.google.android.gms.search.queries;

import com.google.android.gms.appdatasearch.QuerySpecification;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.search.queries.QueryCall;

/* loaded from: classes.dex */
public interface SearchQueries {
    PendingResult<QueryCall.Response> query(GoogleApiClient googleApiClient, String str, String str2, String[] strArr, int i, int i2, QuerySpecification querySpecification);
}
