package com.google.android.music.ui.ads;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.ads.AdInfo;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.common.ExpandingScrollView;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.VolleyFactory;
import com.google.android.music.utils.VolleyFactoryImpl;

/* loaded from: classes2.dex */
public class NowPlayingCompanionAdsView extends BaseAdsView {
    private ImageView mAdView;
    private final BroadcastReceiver mAdsServiceListener;
    private View mBackgroundView;
    private String mCurrentCompanionClickthroughUrl;
    private String mCurrentCompanionSrc;
    private boolean mHasReceivedAdInfo;
    private boolean mIsCompanionShowing;
    private Button mUpsellButton;
    private TextView mUpsellTextView;
    private VolleyFactory mVolleyFactory;

    public NowPlayingCompanionAdsView(Context context) {
        super(context);
        this.mAdsServiceListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                super.onReceive(context2, intent);
                String action = intent.getAction();
                if (((action.hashCode() == -396665598 && action.equals("com.google.android.music.musicservicecommand.ad.updateadinfo")) ? (char) 0 : (char) 65535) == 0) {
                    NowPlayingCompanionAdsView.this.setAdInfo((AdInfo) IntentUtils.getParcelable(intent, "adInfo"));
                }
            }
        };
        init();
    }

    public NowPlayingCompanionAdsView(Context context, AttributeSet attr) {
        super(context, attr);
        this.mAdsServiceListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                super.onReceive(context2, intent);
                String action = intent.getAction();
                if (((action.hashCode() == -396665598 && action.equals("com.google.android.music.musicservicecommand.ad.updateadinfo")) ? (char) 0 : (char) 65535) == 0) {
                    NowPlayingCompanionAdsView.this.setAdInfo((AdInfo) IntentUtils.getParcelable(intent, "adInfo"));
                }
            }
        };
        init();
    }

    public NowPlayingCompanionAdsView(Context context, AttributeSet attr, int defStyleAttr) {
        super(context, attr, defStyleAttr);
        this.mAdsServiceListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                super.onReceive(context2, intent);
                String action = intent.getAction();
                if (((action.hashCode() == -396665598 && action.equals("com.google.android.music.musicservicecommand.ad.updateadinfo")) ? (char) 0 : (char) 65535) == 0) {
                    NowPlayingCompanionAdsView.this.setAdInfo((AdInfo) IntentUtils.getParcelable(intent, "adInfo"));
                }
            }
        };
        init();
    }

    private void init() {
        this.mIsCompanionShowing = false;
        setVisible(false);
        if (!showAds()) {
            return;
        }
        this.mVolleyFactory = new VolleyFactoryImpl();
    }

    void setVolleyFactory(VolleyFactory volleyFactory) {
        this.mVolleyFactory = volleyFactory;
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected boolean showAdsOnCreate() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.ads.BaseAdsView
    public String getLogTag() {
        return "CompanionAdsView";
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected int getViewResource() {
        return R.layout.companion_ads_view;
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected boolean showAds() {
        return Feature.get().isAudioAdsEnabled(getContext());
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected void loadAd() {
        setVisible(false);
        if (this.mAdsPolicyManager.canShowAd() && this.mAdView != null && this.mIsCompanionShowing) {
            refreshAdView();
            setVisible(true);
        }
    }

    public void onPause() {
        if (!showAds()) {
            return;
        }
        getContext().unregisterReceiver(this.mAdsServiceListener);
        setAdsOnForeground(false);
    }

    public void onResume() {
        if (!showAds()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.musicservicecommand.ad.updateadinfo");
        getContext().registerReceiver(this.mAdsServiceListener, intentFilter);
        setAdsOnForeground(true);
        if (this.mHasReceivedAdInfo) {
            loadAd();
        }
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    public void updateAdsState(ExpandingScrollView.ExpandingState state) {
        super.updateAdsState(state);
        int i = AnonymousClass6.$SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[state.ordinal()];
        if (i == 1) {
            setAdsOnForeground(true);
        } else if (i == 2 || i == 3) {
            setAdsOnForeground(false);
        }
    }

    /* renamed from: com.google.android.music.ui.ads.NowPlayingCompanionAdsView$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState;

        static {
            int[] iArr = new int[ExpandingScrollView.ExpandingState.values().length];
            $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState = iArr;
            try {
                iArr[ExpandingScrollView.ExpandingState.FULLY_EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingScrollView.ExpandingState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingScrollView.ExpandingState.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    @Override // com.google.android.music.ui.ads.BaseAdsView
    protected void initializeAds(Context context) {
        if (Factory.getMusicPreferences(context).isEligibleForSubscription()) {
            setupUpsellTextAndButton(context);
        }
        setupCompanionImageOnClickListener(context);
    }

    private void setupUpsellTextAndButton(final Context context) {
        this.mUpsellTextView = (TextView) findViewById(R.id.companion_upsell_textview);
        if (!TextUtils.isEmpty(ConfigUtils.getUpsellPrerollVideoMessage(context))) {
            this.mUpsellTextView.setText(ConfigUtils.getUpsellPrerollVideoMessage(context));
        }
        this.mUpsellButton = (Button) findViewById(R.id.companion_upsell_button);
        if (!TextUtils.isEmpty(ConfigUtils.getUpsellPrerollVideoCta(context))) {
            this.mUpsellButton.setText(ConfigUtils.getUpsellPrerollVideoCta(context));
        }
        this.mUpsellButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TutorialUtils.launchUpsell((Activity) context, SignupNavigationContext.UPSELL_AUDIO_AD_COMPANION, false);
            }
        });
    }

    private void setupCompanionImageOnClickListener(final Context context) {
        ImageView imageView = (ImageView) findViewById(R.id.ads_view);
        this.mAdView = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!TextUtils.isEmpty(NowPlayingCompanionAdsView.this.mCurrentCompanionClickthroughUrl)) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(NowPlayingCompanionAdsView.this.mCurrentCompanionClickthroughUrl));
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                }
            }
        });
    }

    public void onTrackChanged() {
        if (this.mIsCompanionShowing) {
            this.mIsCompanionShowing = false;
            this.mHasReceivedAdInfo = false;
            setVisible(false);
        }
    }

    public void onDestroyView() {
        setAdsOnForeground(false);
        this.mIsCompanionShowing = false;
        this.mAdView = null;
        this.mCurrentCompanionClickthroughUrl = null;
        this.mBackgroundView = null;
        this.mVolleyFactory = null;
        this.mCurrentCompanionSrc = null;
        this.mHasReceivedAdInfo = false;
    }

    public void setBackgroundView(View backgroundView) {
        this.mBackgroundView = backgroundView;
    }

    public void setAdInfo(AdInfo adInfo) {
        this.mHasReceivedAdInfo = true;
        if (adInfo == null) {
            this.mCurrentCompanionSrc = null;
            this.mCurrentCompanionClickthroughUrl = null;
        } else {
            this.mCurrentCompanionSrc = adInfo.companionSrcUrl();
            this.mCurrentCompanionClickthroughUrl = adInfo.companionClickthroughUrl();
        }
        this.mIsCompanionShowing = true;
        loadAd();
    }

    private void refreshAdView() {
        if (!this.mHasReceivedAdInfo) {
            return;
        }
        if (TextUtils.isEmpty(this.mCurrentCompanionSrc)) {
            this.mAdView.setImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.ad_default));
        } else {
            this.mVolleyFactory.createRequestQueue(getContext()).add(this.mVolleyFactory.createImageRequest(this.mCurrentCompanionSrc, new Response.Listener<Bitmap>() { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.4
                @Override // com.android.volley.Response.Listener
                public void onResponse(Bitmap response) {
                    if (NowPlayingCompanionAdsView.this.mAdView != null) {
                        NowPlayingCompanionAdsView.this.mAdView.setImageBitmap(response);
                    }
                }
            }, 0, 0, ImageView.ScaleType.FIT_XY, Bitmap.Config.ARGB_8888, new Response.ErrorListener(this) { // from class: com.google.android.music.ui.ads.NowPlayingCompanionAdsView.5
                @Override // com.android.volley.Response.ErrorListener
                public void onErrorResponse(VolleyError error) {
                    Log.e("CompanionAdsView", "Error retrieving companion", error);
                }
            }));
        }
    }

    private void setVisible(boolean visible) {
        if (visible) {
            setVisibility(0);
            View view = this.mBackgroundView;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        setVisibility(8);
        View view2 = this.mBackgroundView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }
}
