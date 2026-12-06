package com.google.android.play.dfe.api;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.google.android.finsky.protos.nano.PlusProfileResponse;
import com.google.android.finsky.protos.nano.UserProfile;
import com.google.android.play.utils.config.PlayG;

/* loaded from: classes2.dex */
public class PlayDfeApiImpl implements PlayDfeApi {
    private final PlayDfeApiContext mApiContext;
    private final RequestQueue mQueue;
    private static final int PLUS_PROFILE_BG_TIMEOUT_MS = PlayG.plusProfileBgTimeoutMs.get().intValue();
    private static final int PLUS_PROFILE_BG_MAX_RETRIES = PlayG.plusProfileBgMaxRetries.get().intValue();
    private static final float PLUS_PROFILE_BG_BACKOFF_MULT = PlayG.plusProfileBgBackoffMult.get().floatValue();
    private static final int USER_PROFILE_BG_TIMEOUT_MS = PlayG.userProfileBgTimeoutMs.get().intValue();
    private static final int USER_PROFILE_BG_MAX_RETRIES = PlayG.userProfileBgMaxRetries.get().intValue();
    private static final float USER_PROFILE_BG_BACKOFF_MULT = PlayG.userProfileBgBackoffMult.get().floatValue();

    public PlayDfeApiImpl(RequestQueue queue, PlayDfeApiContext apiContext) {
        this.mQueue = queue;
        this.mApiContext = apiContext;
    }

    @Override // com.google.android.play.dfe.api.PlayDfeApi
    public Request<?> getPlusProfile(Response.Listener<PlusProfileResponse> listener, Response.ErrorListener errorListener, boolean isForegroundRequest) {
        DfeRequest dfeRequest = new DfeRequest(PLUS_PROFILE_URI.toString(), this.mApiContext, PlusProfileResponse.class, listener, errorListener);
        if (!isForegroundRequest) {
            dfeRequest.setRetryPolicy(new DfeRetryPolicy(PLUS_PROFILE_BG_TIMEOUT_MS, PLUS_PROFILE_BG_MAX_RETRIES, PLUS_PROFILE_BG_BACKOFF_MULT, this.mApiContext));
        }
        return this.mQueue.add(dfeRequest);
    }

    @Override // com.google.android.play.dfe.api.PlayDfeApi
    public Request<?> getUserProfile(Response.Listener<UserProfile.UserProfileResponse> listener, Response.ErrorListener errorListener, boolean isForegroundRequest) {
        DfeRequest dfeRequest = new DfeRequest(USER_PROFILE_URI.toString(), this.mApiContext, UserProfile.UserProfileResponse.class, listener, errorListener);
        if (!isForegroundRequest) {
            dfeRequest.setRetryPolicy(new DfeRetryPolicy(USER_PROFILE_BG_TIMEOUT_MS, USER_PROFILE_BG_MAX_RETRIES, USER_PROFILE_BG_BACKOFF_MULT, this.mApiContext));
        }
        return this.mQueue.add(dfeRequest);
    }
}
