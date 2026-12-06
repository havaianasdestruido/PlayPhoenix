package com.google.android.music.ui.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.doubleclick.PublisherAdRequest;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.ads.AdUrls;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.ads.ContentTargetingInfoProvider;
import com.google.android.music.utils.ConfigUtils;

/* loaded from: classes2.dex */
public abstract class BaseStandaloneAdsView extends BaseAdsView {
    private boolean mAdLoadRequested;
    private long mAdRequestTimeMillis;
    private PublisherAdView mAdView;
    private boolean mAdsRefreshEnabled;
    private ContentTargetingInfoProvider.Listener mContentTargetingListener;
    ContentTargetingInfoProvider mContentTargetingProvider;
    private String mSituationId;

    protected abstract void addAnimations(PublisherAdView adView, DisplayMetrics displayMetrics);

    public BaseStandaloneAdsView(Context context) {
        super(context);
        this.mAdsRefreshEnabled = false;
        this.mAdRequestTimeMillis = 0L;
    }

    public BaseStandaloneAdsView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mAdsRefreshEnabled = false;
        this.mAdRequestTimeMillis = 0L;
    }

    public BaseStandaloneAdsView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mAdsRefreshEnabled = false;
        this.mAdRequestTimeMillis = 0L;
    }

    public void setSituationId(String situationId) {
        this.mSituationId = situationId;
    }

    public void clearSituationId() {
        this.mSituationId = null;
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected void initializeAds(final Context context) {
        PublisherAdView publisherAdView = (PublisherAdView) findViewById(R.id.ads_view);
        this.mAdView = publisherAdView;
        publisherAdView.setAdListener(new AdListener() { // from class: com.google.android.music.ui.ads.BaseStandaloneAdsView.1
            @Override // com.google.android.gms.ads.AdListener
            public void onAdLoaded() {
                super.onAdLoaded();
                if (BaseStandaloneAdsView.this.getVisibility() != 0) {
                    BaseStandaloneAdsView.this.setVisibility(0);
                }
                BaseStandaloneAdsView baseStandaloneAdsView = BaseStandaloneAdsView.this;
                baseStandaloneAdsView.addAnimations(baseStandaloneAdsView.mAdView, context.getResources().getDisplayMetrics());
                BaseStandaloneAdsView.this.mMusicPreferences.setSeenAd(true);
                Factory.getMusicEventLogger(BaseStandaloneAdsView.this.getContext()).logDisplayAdEventLoadedAsync(BaseStandaloneAdsView.this.mAdView.getAdSize(), MusicEventLogger.getAdLoadingLatency(BaseStandaloneAdsView.this.mAdRequestTimeMillis));
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdFailedToLoad(int errorCode) {
                Factory.getMusicEventLogger(BaseStandaloneAdsView.this.getContext()).logDisplayAdEventFailToLoadAsync(BaseStandaloneAdsView.this.mAdView.getAdSize(), MusicEventLogger.getAdLoadingLatency(BaseStandaloneAdsView.this.mAdRequestTimeMillis), Integer.valueOf(errorCode));
            }
        });
        Button button = (Button) findViewById(R.id.btn_close_ads);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.ads.BaseStandaloneAdsView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    BaseStandaloneAdsView.this.setVisibility(8);
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mContentTargetingProvider == null) {
            this.mContentTargetingProvider = new ContentTargetingInfoProvider(PlaybackClient.getInstance(getContext()));
        }
        if (this.mContentTargetingListener == null) {
            this.mContentTargetingListener = new ContentTargetingInfoProvider.Listener() { // from class: com.google.android.music.ui.ads.BaseStandaloneAdsView.3
                @Override // com.google.android.music.ui.ads.ContentTargetingInfoProvider.Listener
                public void onInfoAvailable() {
                    if (BaseStandaloneAdsView.this.mAdLoadRequested) {
                        BaseStandaloneAdsView.this.getStationIdAndLoadAd();
                    }
                }
            };
        }
        this.mContentTargetingProvider.addListener(this.mContentTargetingListener);
        this.mContentTargetingProvider.initAsync();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void refreshAds() {
        if (LOGV) {
            Log.i(getLogTag(), "ads: refreshAds gets called.");
        }
        setVisibility(8);
        if (this.mAdsPolicyManager != null && this.mAdsPolicyManager.canShowAd()) {
            if (this.mAdView != null && this.mAdsRefreshEnabled && this.mAdsOnForeground) {
                loadAd();
                return;
            }
            return;
        }
        setVisibility(8);
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected void loadAd() {
        setVisibility(8);
        if (LOGV) {
            Log.i(getLogTag(), "ads: loadAd gets called.");
        }
        if (this.mMusicPreferences.isLimitAdTrackingEnabled()) {
            loadAdInternal(null);
        } else {
            getStationIdAndLoadAd();
        }
    }

    private void loadAdInternal(ContentTargetingInfoProvider.StationAndCategoryInfo targetingInfo) {
        PublisherAdRequest.Builder builder = new PublisherAdRequest.Builder();
        AdUrls.addCustomTargetingToAdRequest(ConfigUtils.getCustomTargetingJson(), builder);
        if (!this.mMusicPreferences.isLimitAdTrackingEnabled()) {
            AdUrls.addSituationIdToAdRequest(this.mSituationId, builder);
            if (targetingInfo != null) {
                AdUrls.addStationIdToAdRequest(targetingInfo.getStationId(), builder);
                AdUrls.addContentCategoryToAdRequest(targetingInfo.getContentCategory(), builder);
            }
        }
        this.mAdRequestTimeMillis = System.currentTimeMillis();
        this.mAdView.loadAd(builder.build());
        this.mAdLoadRequested = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getStationIdAndLoadAd() {
        ContentTargetingInfoProvider contentTargetingInfoProvider = this.mContentTargetingProvider;
        if (contentTargetingInfoProvider == null) {
            this.mAdLoadRequested = true;
        } else {
            loadAdInternal(contentTargetingInfoProvider.getStationAndCategoryInfo());
        }
    }

    public void onPause() {
        if (LOGV) {
            Log.i(getLogTag(), "ads: onPause gets called");
        }
        PublisherAdView publisherAdView = this.mAdView;
        if (publisherAdView != null) {
            publisherAdView.pause();
        }
        this.mAdsRefreshEnabled = false;
    }

    public void onResume() {
        if (LOGV) {
            Log.i(getLogTag(), "ads: onResume gets called.");
        }
        PublisherAdView publisherAdView = this.mAdView;
        if (publisherAdView != null) {
            publisherAdView.resume();
        }
        this.mAdsRefreshEnabled = true;
        refreshAds();
    }

    public void onDestroyView() {
        if (LOGV) {
            Log.i(getLogTag(), "ads: onDestroyView gets called.");
        }
        ContentTargetingInfoProvider contentTargetingInfoProvider = this.mContentTargetingProvider;
        if (contentTargetingInfoProvider != null) {
            contentTargetingInfoProvider.removeListener(this.mContentTargetingListener);
        }
        PublisherAdView publisherAdView = this.mAdView;
        if (publisherAdView != null) {
            publisherAdView.destroy();
        }
        if (this.mMusicPreferences != null) {
            MusicPreferences.releaseMusicPreferences(this);
        }
        this.mAdsRefreshEnabled = false;
    }

    void setMusicPreferences(MusicPreferences musicPreferences) {
        this.mMusicPreferences = musicPreferences;
    }
}
