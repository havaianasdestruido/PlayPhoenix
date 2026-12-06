package com.google.android.music.ui.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.common.ExpandingScrollView;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public abstract class BaseAdsView extends RelativeLayout {
    protected static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ADS);
    protected boolean mAdsOnForeground;
    protected AdsPolicyManager mAdsPolicyManager;
    protected MusicPreferences mMusicPreferences;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String getLogTag();

    protected abstract int getViewResource();

    protected abstract void initializeAds(Context context);

    protected abstract void loadAd();

    protected abstract boolean showAds();

    protected abstract boolean showAdsOnCreate();

    public BaseAdsView(Context context) {
        super(context);
        this.mAdsOnForeground = false;
        init(context);
    }

    public BaseAdsView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mAdsOnForeground = false;
        init(context);
    }

    public BaseAdsView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mAdsOnForeground = false;
        init(context);
    }

    private void init(Context context) {
        if (this.mAdsPolicyManager == null) {
            this.mAdsPolicyManager = new AdsPolicyManager(context, PlaybackClient.getInstance(context));
        }
        if (!showAds()) {
            return;
        }
        View.inflate(context, getViewResource(), this);
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = MusicPreferences.getMusicPreferences(context, this);
        }
        initializeAds(context);
        if (showAdsOnCreate()) {
            loadAd();
        } else {
            setVisibility(8);
        }
    }

    public void updateAdsState(ExpandingScrollView.ExpandingState state) {
        if (LOGV) {
            String logTag = getLogTag();
            String valueOf = String.valueOf(state);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("ads: updateAdsState gets called ");
            sb.append(valueOf);
            Log.i(logTag, sb.toString());
        }
    }

    void setAdsPolicyManager(AdsPolicyManager adsPolicyManager) {
        this.mAdsPolicyManager = adsPolicyManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAdsOnForeground(boolean isAdsOnForeground) {
        this.mAdsOnForeground = isAdsOnForeground;
    }
}
