package com.google.android.music.sync.api;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.utils.Clock;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class BuildInfo {
    private static BuildInfo mBuildInfo;
    private final Clock mClock;
    private final Context mContext;
    private final boolean mIsDevBuild;
    private final boolean mIsDogfoodBuild;
    private boolean mIsGracePeriodInitialized;
    private final boolean mIsQABuild;

    /* loaded from: classes2.dex */
    public enum BuildType {
        DEV("dev"),
        TEAMFOOD("teamfood"),
        DOGFOOD("dogfood"),
        PROD("prod");
        
        private final String mName;

        BuildType(String name) {
            this.mName = name;
        }

        public String getName() {
            return this.mName;
        }
    }

    public static synchronized BuildInfo getInstance(Context context, Clock clock, boolean isDogfoodBuild, boolean isQABuild, boolean isDevBuild) {
        BuildInfo buildInfo;
        synchronized (BuildInfo.class) {
            if (mBuildInfo == null) {
                mBuildInfo = new BuildInfo(context, clock, isDogfoodBuild, isQABuild, isDevBuild);
            }
            buildInfo = mBuildInfo;
        }
        return buildInfo;
    }

    BuildInfo(Context context, Clock clock, boolean isDogfoodBuild, boolean isQABuild, boolean isDevBuild) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(clock);
        this.mContext = context;
        this.mClock = clock;
        this.mIsDogfoodBuild = isDogfoodBuild;
        this.mIsQABuild = isQABuild;
        this.mIsDevBuild = isDevBuild;
        this.mIsGracePeriodInitialized = false;
    }

    public BuildType getBuildType() {
        if (this.mIsDevBuild) {
            return BuildType.DEV;
        }
        if (this.mIsQABuild) {
            return BuildType.TEAMFOOD;
        }
        if (isDogfoodBuild()) {
            return BuildType.DOGFOOD;
        }
        return BuildType.PROD;
    }

    private boolean isDogfoodBuild() {
        if (this.mIsDevBuild || this.mIsQABuild) {
            return false;
        }
        if (!this.mIsDogfoodBuild || this.mIsGracePeriodInitialized) {
            return this.mClock.nowAsDate().getTime() < this.mContext.getSharedPreferences("apiaryDogfoodSharedPrefs", 0).getLong("gracePeriodEnd", 0L);
        }
        initializeGracePeriod();
        return true;
    }

    private synchronized void initializeGracePeriod() {
        if (this.mIsGracePeriodInitialized) {
            return;
        }
        this.mIsGracePeriodInitialized = true;
        SharedPreferences.Editor edit = this.mContext.getSharedPreferences("apiaryDogfoodSharedPrefs", 0).edit();
        edit.putLong("gracePeriodEnd", this.mClock.nowAsDate().getTime() + TimeUnit.SECONDS.toMillis(Gservices.getLong(this.mContext.getContentResolver(), "music_apiary_dogfood_grace_period_sec", MusicGservicesKeys.DEFAULT_APIARY_DOGFOOD_GRACE_PERIOD_SEC)));
        edit.apply();
    }
}
