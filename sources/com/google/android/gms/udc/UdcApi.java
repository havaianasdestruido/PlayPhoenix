package com.google.android.gms.udc;

import android.app.Activity;
import android.content.IntentSender;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;

/* loaded from: classes.dex */
public interface UdcApi {

    /* loaded from: classes.dex */
    public interface UdcCacheResult extends Result {
        UdcCacheResponse getCacheResponse();
    }

    /* loaded from: classes.dex */
    public interface UdcConsentStatusResult extends Result {
        void startConsentFlowForResult(Activity activity, int i, ConsentFlowConfig consentFlowConfig) throws IntentSender.SendIntentException;
    }

    PendingResult<UdcConsentStatusResult> checkConsent(GoogleApiClient googleApiClient, CheckConsentRequest checkConsentRequest);

    PendingResult<UdcCacheResult> getCachedSettings(GoogleApiClient googleApiClient, UdcCacheRequest udcCacheRequest);
}
