package com.google.android.music.ui.playback;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.ads.VideoAdEventObserver;
import com.google.android.music.ui.ads.VideoFragment;
import com.google.android.music.ui.playback.AsyncMixCreatorWorker;
import com.google.android.music.ui.playback.AutoValue_CreateMixActivity_IntentBuilder;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.ConcurrentAsyncManager;
import com.google.common.base.Optional;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public class CreateMixActivity extends LifecycleLoggedFragmentActivity implements VideoAdEventObserver {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private AsyncMixCreatorWorker mAsyncWorker;
    private ConcurrentAsyncManager mConcurrentAsyncManager;
    private View mDivider;
    private CountDownLatch mDoneLatch;
    private boolean mIflRadio;
    private volatile boolean mMixCreated;
    AsyncMixCreatorWorker.MixCreationCallbacks mMixCreationCallbacks = new AnonymousClass1();
    private boolean mShouldPlayVideoAds;
    private Optional<ContainerStartContext> mStationStartContext;
    private TextView mText;

    /* renamed from: com.google.android.music.ui.playback.CreateMixActivity$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements AsyncMixCreatorWorker.MixCreationCallbacks {
        AnonymousClass1() {
        }

        @Override // com.google.android.music.ui.playback.AsyncMixCreatorWorker.MixCreationCallbacks
        public void onSuccess() {
            if (CreateMixActivity.LOGV) {
                Log.d("CreateMixActivity", "MixCreationCallbacks onSuccess called.");
            }
            awaitCountDownLatch();
            CreateMixActivity.this.startSongPlaybackAfterVideoAd();
        }

        @Override // com.google.android.music.ui.playback.AsyncMixCreatorWorker.MixCreationCallbacks
        public void onFailure(final String errorMsg) {
            if (CreateMixActivity.LOGV) {
                Log.d("CreateMixActivity", "MixCreationCallbacks onFailure called.");
            }
            awaitCountDownLatch();
            MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.CreateMixActivity.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!CreateMixActivity.this.isFinishing()) {
                        CreateMixActivity.this.mText.setText(errorMsg);
                        CreateMixActivity.this.mDivider.setVisibility(0);
                        MusicUtils.runDelayedOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.CreateMixActivity.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!CreateMixActivity.this.isFinishing()) {
                                    CreateMixActivity.this.finish();
                                }
                            }
                        }, CreateMixActivity.this, 2000L);
                    }
                }
            }, CreateMixActivity.this.getApplicationContext());
        }

        @Override // com.google.android.music.ui.playback.AsyncMixCreatorWorker.MixCreationCallbacks
        public void onStart(final String mixName) {
            if (CreateMixActivity.LOGV) {
                Log.d("CreateMixActivity", "MixCreationCallbacks onStart called.");
            }
            MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.CreateMixActivity.1.2
                @Override // java.lang.Runnable
                public void run() {
                    String string;
                    CharSequence text = CreateMixActivity.this.mText.getText();
                    if (UIStateManager.getInstance().getPrefs().displayRadioAsInstantMix()) {
                        string = CreateMixActivity.this.getApplicationContext().getString(R.string.preparing_instant_mix_with_seed_free, mixName);
                    } else {
                        string = CreateMixActivity.this.getApplicationContext().getString(R.string.preparing_instant_mix_with_seed_paid, mixName);
                    }
                    if (!TextUtils.equals(text, string)) {
                        String valueOf = String.valueOf(text);
                        String valueOf2 = String.valueOf(CreateMixActivity.this.mText.getText());
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 152 + String.valueOf(valueOf2).length());
                        sb.append("Texts differ while creating mix. onCreate text was set to='");
                        sb.append(valueOf);
                        sb.append("', mMixCreationCallbacks.onStart text is being set to: '");
                        sb.append(valueOf2);
                        sb.append("'. This is an error, but not a crash.");
                        Log.i("CreateMixActivity", sb.toString());
                    }
                    CreateMixActivity.this.mText.setText(string);
                }
            }, CreateMixActivity.this.getApplicationContext());
        }

        private void awaitCountDownLatch() {
            try {
                if (CreateMixActivity.LOGV) {
                    Log.d("CreateMixActivity", "CountDownLatch await.");
                }
                MusicUtils.assertNotMainThread();
                CreateMixActivity.this.mDoneLatch.await();
            } catch (InterruptedException e) {
                Log.e("CreateMixActivity", "CountDownLatch exception while await.", e);
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSongPlaybackAfterVideoAd() {
        if (this.mShouldPlayVideoAds) {
            PlaybackClient.getInstance(this).play();
        }
        MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.CreateMixActivity.2
            @Override // java.lang.Runnable
            public void run() {
                CreateMixActivity.this.mMixCreated = true;
                if (!CreateMixActivity.this.isFinishing()) {
                    CreateMixActivity.this.setResult(-1);
                    CreateMixActivity.this.finish();
                }
            }
        }, getApplicationContext());
    }

    private void injectDependencies() {
        if (this.mConcurrentAsyncManager == null) {
            this.mConcurrentAsyncManager = Factory.getConcurrentAsyncManager();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        injectDependencies();
        if (!CastUtils.showMrpVolumeDialog(this) || CastUtils.isDefaultRouteSelected(this)) {
            setVolumeControlStream(3);
        }
        int intExtra = getIntent().getIntExtra("mixType", -1);
        String stringExtra = getIntent().getStringExtra("name");
        if (stringExtra == null) {
            if (intExtra == MixDescriptor.Type.LUCKY_RADIO.ordinal()) {
                stringExtra = getString(R.string.container_title_ifl);
            } else {
                stringExtra = "";
            }
        }
        setResult(0);
        boolean z = Feature.get().isVideoAdsEnabled(this) && !getIntent().getBooleanExtra("skipPrerollAds", false) && DownloadUtils.isStreamingAvailable(this);
        this.mShouldPlayVideoAds = z;
        if (z) {
            this.mDoneLatch = new CountDownLatch(1);
            if (LOGV) {
                Log.d("CreateMixActivity", "doneLatch wait for num threads:1");
            }
            Optional<ContainerStartContext> updateStartContext = updateStartContext((ContainerStartContext) IntentUtils.getParcelable(getIntent(), "stationStartContext"), getIntent().getStringExtra("seedRemoteId"), getIntent().getStringExtra("contentCategory"));
            this.mStationStartContext = updateStartContext;
            if (updateStartContext.isPresent()) {
                IntentUtils.setParcelable(getIntent(), "stationStartContext", this.mStationStartContext.get());
            }
            setContentView(R.layout.create_instant_mix_with_video_ads);
            PlaybackClient.getInstance(this).stop();
        } else {
            this.mDoneLatch = new CountDownLatch(0);
            if (LOGV) {
                Log.d("CreateMixActivity", "doneLatch wait for num threads:0");
            }
            setContentView(R.layout.create_instant_mix);
        }
        this.mText = (TextView) findViewById(R.id.text);
        this.mDivider = findViewById(R.id.divider);
        if (!UIStateManager.getInstance().getPrefs().displayRadioAsInstantMix()) {
            string = getString(R.string.preparing_instant_mix_with_seed_paid, new Object[]{stringExtra});
        } else {
            string = getString(R.string.preparing_instant_mix_with_seed_free, new Object[]{stringExtra});
        }
        setTitle(string);
        this.mText.setText(string);
        this.mIflRadio = getIntent().getIntExtra("mixType", -1) == MixDescriptor.Type.LUCKY_RADIO.ordinal();
        ((ImageView) findViewById(R.id.mix_image)).setImageResource(this.mIflRadio ? R.drawable.ic_dice_static : R.drawable.ic_radio_static);
        if (shouldFailFast()) {
            MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.ui.playback.CreateMixActivity$$Lambda$0
                private final CreateMixActivity arg$1;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = CreateMixActivity.this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.lambda$onCreate$0$CreateMixActivity();
                }
            });
            return;
        }
        AsyncMixCreatorWorker asyncMixCreatorWorker = new AsyncMixCreatorWorker(this, getIntent(), this.mMixCreationCallbacks);
        this.mAsyncWorker = asyncMixCreatorWorker;
        asyncMixCreatorWorker.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreate$0$CreateMixActivity() {
        this.mMixCreationCallbacks.onFailure(getString(R.string.start_radio_streaming_not_available));
        Intent intent = new Intent("com.google.android.music.mix.generationfinished");
        intent.putExtra("com.google.android.music.mix.isMixSuccess", false);
        getApplicationContext().sendBroadcast(intent);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof VideoFragment) {
            ((VideoFragment) fragment).setContainerStartContext(this.mStationStartContext);
        }
    }

    @Override // com.google.android.music.ui.ads.VideoAdEventObserver
    public void onVideoPlayerContentComplete() {
        sendBroadcast(new Intent("com.google.android.music.VIDEO_ADS_PLAY_COMPLETE"));
        UIStateManager.getInstance().getPrefs().setLastVideoAdStartMillis();
        this.mDoneLatch.countDown();
        Log.d("CreateMixActivity", "doneLatch count down");
    }

    @Override // com.google.android.music.ui.ads.VideoAdEventObserver
    public void onVideoPlayerAdError() {
        sendBroadcast(new Intent("com.google.android.music.VIDEO_ADS_PLAY_FAIL"));
        this.mDoneLatch.countDown();
        if (LOGV) {
            Log.d("CreateMixActivity", "doneLatch count down");
        }
    }

    @Override // com.google.android.music.ui.ads.VideoAdEventObserver
    public void onVideoPlayerAdStarted() {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(-16777216);
        }
    }

    @Override // com.google.android.music.ui.ads.VideoAdEventObserver
    public void onVideoPlayerAdLoaded() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UIStateManager.getInstance().onResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        UIStateManager.getInstance().onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (!this.mMixCreated) {
            PlaybackClient.getInstance(this).cancelRadio();
        }
        AsyncMixCreatorWorker asyncMixCreatorWorker = this.mAsyncWorker;
        if (asyncMixCreatorWorker != null) {
            asyncMixCreatorWorker.quit();
        }
        super.onDestroy();
    }

    private boolean shouldFailFast() {
        return (getIntent().getBooleanExtra("hasLocal", false) || !Factory.getMusicPreferences(getApplicationContext()).isStreamOnlyOnWifi() || Factory.getNetworkPolicyMonitor(getApplicationContext()).isStreamingAvailable()) ? false : true;
    }

    private Optional<ContainerStartContext> updateStartContext(ContainerStartContext startContext, String stationId, String contentCategory) {
        ContainerStartContext.Builder builder;
        if (startContext == null && TextUtils.isEmpty(stationId) && TextUtils.isEmpty(contentCategory)) {
            return Optional.absent();
        }
        if (startContext == null) {
            builder = ContainerStartContext.builder();
        } else {
            builder = startContext.toBuilder();
        }
        return Optional.of(builder.setStationId(stationId).setContentCategory(contentCategory).build());
    }

    /* loaded from: classes2.dex */
    public static abstract class IntentBuilder {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract IntentBuilder build();

            public abstract Builder setArtLocation(String artLocation);

            public abstract Builder setContainerStartContext(ContainerStartContext containerStartContext);

            public abstract Builder setContentCategory(String contentCategory);

            public abstract Builder setHasLocalContent(boolean hasLocalContent);

            public abstract Builder setIsRecommendation(boolean isRecommendation);

            public abstract Builder setLocalId(long localId);

            public abstract Builder setMixTypeOrdinal(int mixTypeOrdinal);

            public abstract Builder setName(String name);

            public abstract Builder setRadioLocalId(long radioLocalId);

            public abstract Builder setRemoteSeedId(String remoteSeedId);

            public abstract Builder setSearchEntryContext(String searchEntryContext);
        }

        public abstract String getArtLocation();

        public abstract ContainerStartContext getContainerStartContext();

        public abstract String getContentCategory();

        public abstract boolean getHasLocalContent();

        public abstract boolean getIsRecommendation();

        public abstract long getLocalId();

        public abstract int getMixTypeOrdinal();

        public abstract String getName();

        public abstract long getRadioLocalId();

        public abstract String getRemoteSeedId();

        public abstract String getSearchEntryContext();

        public Intent buildIntent(Context context) {
            Intent intent = new Intent(context, CreateMixActivity.class);
            intent.putExtra("seedRemoteId", getRemoteSeedId());
            intent.putExtra("seedLocalId", getLocalId());
            intent.putExtra("mixType", getMixTypeOrdinal());
            intent.putExtra("name", getName());
            intent.putExtra("artLocation", getArtLocation());
            intent.putExtra("contentCategory", getContentCategory());
            intent.putExtra("isRecommendation", getIsRecommendation());
            intent.putExtra("radioLocalId", getRadioLocalId());
            intent.putExtra("searchEntryContext", getSearchEntryContext());
            intent.putExtra("hasLocal", getHasLocalContent());
            if (getContainerStartContext() != null) {
                IntentUtils.setParcelable(intent, "stationStartContext", getContainerStartContext());
            }
            return intent;
        }

        public static Builder builder() {
            return new AutoValue_CreateMixActivity_IntentBuilder.Builder();
        }
    }
}
