package com.google.android.music.cloudclient;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.common.collect.Lists;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class GetWoodstockContinuationInfoRequest extends AbstractCloudQueueRequest<Void, GetWoodstockContinuationInfoResponseJson> {
    private final WoodstockManager mWoodstockManager;

    public GetWoodstockContinuationInfoRequest(Context context, WoodstockManager woodstockManager) {
        super(context);
        this.mWoodstockManager = woodstockManager;
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public Void get() {
        return null;
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onSuccess(GetWoodstockContinuationInfoResponseJson response) {
        if (TextUtils.isEmpty(response.mSessionToken)) {
            Log.e("CloudQueueRequest", "Empty session token when getting w continuation info");
        } else if (response.mRadioConstraints == null) {
            Log.e("CloudQueueRequest", "Empty radio constraints when getting w continuation info");
        } else if (response.mSkipEventHistory == null) {
            Log.e("CloudQueueRequest", "Empty skip history when getting w continuation info");
        } else {
            if (LOGV) {
                Log.v("CloudQueueRequest", String.format("GetWoodstockContinuationInfoResponse has the following info. Session token is %s, skip events are %s, skips allowed is %d, enforcement period is %d, prefetches allowed is %d, prefetch lead time is %d", response.mSessionToken, response.mSkipEventHistory.mSkipEvents, Integer.valueOf(response.mRadioConstraints.mSkipsAllowed), Long.valueOf(response.mRadioConstraints.mSkipEnforcementPeriodMillis), Integer.valueOf(response.mRadioConstraints.mPrefetchesAllowed), Long.valueOf(response.mRadioConstraints.mPrefetchLeadTimeMillis)));
            }
            ArrayList newArrayList = Lists.newArrayList();
            if (response.mSkipEventHistory.mSkipEvents != null) {
                for (SkipEvent skipEvent : response.mSkipEventHistory.mSkipEvents) {
                    newArrayList.add(Long.valueOf(skipEvent.mSkipTimeMillis));
                }
            }
            try {
                this.mWoodstockManager.acquireLock("Updating continuation info from CQ server");
                WoodstockManager.WoodstockManagerState state = this.mWoodstockManager.getState();
                this.mWoodstockManager.update(state.remoteRadioId, state.isIFL, response.mSessionToken, newArrayList, response.mRadioConstraints.mSkipsAllowed, response.mRadioConstraints.mSkipEnforcementPeriodMillis, response.mRadioConstraints.mPrefetchesAllowed, response.mRadioConstraints.mPrefetchLeadTimeMillis);
            } finally {
                this.mWoodstockManager.releaseLock("Updating continuation info from CQ server");
            }
        }
    }
}
