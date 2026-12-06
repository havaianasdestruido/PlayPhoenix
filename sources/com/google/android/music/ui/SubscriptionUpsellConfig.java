package com.google.android.music.ui;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.utils.Clock;

/* loaded from: classes2.dex */
public class SubscriptionUpsellConfig {
    private Clock mClock;
    private long mHideTimeMillis = -1;
    private SharedPreferences mSharedPreferences;

    public SubscriptionUpsellConfig(Context context, Clock clock) {
        this.mSharedPreferences = context.getSharedPreferences("subscriptionUpsell.prefs", 0);
        this.mClock = clock;
    }

    public void setHideTimeMillis(long hideTimeMillis) {
        this.mHideTimeMillis = hideTimeMillis;
    }

    public void setDismissed(SignupNavigationContext navigationContext) {
        int ordinal = navigationContext.ordinal();
        StringBuilder sb = new StringBuilder(26);
        sb.append("dismissedUpsell");
        sb.append(ordinal);
        this.mSharedPreferences.edit().putLong(sb.toString(), calculateTimeToHideUpsell(this.mClock.nowAsDate().getTime())).apply();
    }

    private long calculateTimeToHideUpsell(long currentTimeMillis) {
        long j = this.mHideTimeMillis;
        if (j == -1) {
            return -1L;
        }
        return currentTimeMillis + j;
    }

    public boolean shouldHideUpsell(SignupNavigationContext navigationContext) {
        int ordinal = navigationContext.ordinal();
        StringBuilder sb = new StringBuilder(26);
        sb.append("dismissedUpsell");
        sb.append(ordinal);
        long j = this.mSharedPreferences.getLong(sb.toString(), 0L);
        return j == -1 || j > this.mClock.nowAsDate().getTime();
    }
}
