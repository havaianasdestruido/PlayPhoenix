package com.google.android.gms.googlehelp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.feedback.BaseFeedbackProductSpecificData;
import com.google.android.gms.feedback.FeedbackOptions;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public interface zzd {
    PendingResult<Status> zza(GoogleApiClient googleApiClient, Activity activity, Intent intent, List<Pair<String, String>> list, BaseHelpProductSpecificData baseHelpProductSpecificData, BaseFeedbackProductSpecificData baseFeedbackProductSpecificData, File file);

    PendingResult<Status> zza(GoogleApiClient googleApiClient, GoogleHelp googleHelp, Bundle bundle, long j);

    PendingResult<Status> zza(GoogleApiClient googleApiClient, GoogleHelp googleHelp, FeedbackOptions feedbackOptions, Bundle bundle, long j);

    PendingResult<Status> zzb(GoogleApiClient googleApiClient, GoogleHelp googleHelp, Bundle bundle, long j);
}
