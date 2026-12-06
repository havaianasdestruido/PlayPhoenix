package com.google.android.gms.appdatasearch;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public interface UsageReportingApi {
    PendingResult<Status> reportUsage(GoogleApiClient googleApiClient, UsageInfo... usageInfoArr);
}
