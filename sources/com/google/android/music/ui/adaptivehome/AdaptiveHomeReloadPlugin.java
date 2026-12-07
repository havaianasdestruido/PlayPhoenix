package com.google.android.music.ui.adaptivehome;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.View;
import com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.async.ContextAwareRunnable;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class AdaptiveHomeReloadPlugin {
    static final long LAST_INTERACTION_EXPIRATION_MILLIS = TimeUnit.MINUTES.toMillis(15);
    private final Activity mActivity;
    private final AdaptiveHomeContentProviderRepository mAdaptiveHomeContentProviderRepository;
    private AdaptiveHomeReloadButton mAdaptiveHomeReloadButton;
    private final ClientContextV1Proto.ClientType mClientType;
    private final Clock mClock;
    private final ExecutorService mExecutorService;
    private boolean mFreshDataWasRequested;
    private long mLastContentInteractionTime = -1;
    private ReloadListener mReloadListener;
    private boolean mWasStopped;

    /* loaded from: classes2.dex */
    public interface ReloadListener {
        void onReloadRequested(boolean allowStaleData, boolean userRequested);
    }

    public AdaptiveHomeReloadPlugin(Clock clock, Activity activity, ExecutorService executorService, ClientContextV1Proto.ClientType clientType, AdaptiveHomeContentProviderRepository adaptiveHomeContentProviderRepository) {
        this.mClock = clock;
        this.mActivity = activity;
        this.mExecutorService = executorService;
        this.mClientType = clientType;
        this.mAdaptiveHomeContentProviderRepository = adaptiveHomeContentProviderRepository;
    }

    public void setReloadButton(AdaptiveHomeReloadButton adaptiveHomeReloadButton) {
        Preconditions.checkState(this.mAdaptiveHomeReloadButton == null, "AdaptiveHomReload button has already been set.");
        this.mAdaptiveHomeReloadButton = adaptiveHomeReloadButton;
        adaptiveHomeReloadButton.setShowLatestClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.adaptivehome.AdaptiveHomeReloadPlugin.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AdaptiveHomeReloadPlugin.this.requestReload(false, true);
                AdaptiveHomeReloadPlugin.this.mAdaptiveHomeReloadButton.setState(3);
            }
        });
        this.mAdaptiveHomeReloadButton.setRetryClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.adaptivehome.AdaptiveHomeReloadPlugin.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AdaptiveHomeReloadPlugin.this.reloadContent(PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType.USER_REFRESH);
            }
        });
    }

    public void setReloadListener(ReloadListener reloadListener) {
        this.mReloadListener = reloadListener;
    }

    public void onUserHasInteractedWithContent() {
        this.mLastContentInteractionTime = this.mClock.nowAsDate().getTime();
    }

    public void onStaleContentLoaded() {
        if (this.mFreshDataWasRequested) {
            return;
        }
        this.mFreshDataWasRequested = true;
        reloadContent(PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType.PAGE_VIEW);
    }

    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            this.mLastContentInteractionTime = bundle.getLong("com.google.android.music.ui.adaptivehome.AdaptiveHomeReloadPlugin.LAST_CONTENT_INTERACTION_TIME", -1L);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putLong("com.google.android.music.ui.adaptivehome.AdaptiveHomeReloadPlugin.LAST_CONTENT_INTERACTION_TIME", this.mLastContentInteractionTime);
    }

    public void onStop(Fragment fragment) {
        this.mWasStopped = true;
    }

    public void onStart(Fragment fragment) {
        if (this.mWasStopped) {
            this.mWasStopped = false;
            this.mFreshDataWasRequested = false;
            requestReload(true, false);
        }
    }

    public void setIsVisible(boolean visible) {
        this.mAdaptiveHomeReloadButton.setVisibility(visible ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadContent(final PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType) {
        AdaptiveHomeReloadButton adaptiveHomeReloadButton = this.mAdaptiveHomeReloadButton;
        if (adaptiveHomeReloadButton == null) {
            Log.wtf("AdaptiveHomeReloader", "Cannot update stable content: plugin was not bound to a reload button.");
            return;
        }
        adaptiveHomeReloadButton.setState(0);
        this.mExecutorService.submit(new ContextAwareRunnable<Boolean>(this.mActivity) { // from class: com.google.android.music.ui.adaptivehome.AdaptiveHomeReloadPlugin.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public Boolean runInBackground(Context context) {
                return Boolean.valueOf(AdaptiveHomeReloadPlugin.this.mAdaptiveHomeContentProviderRepository.reloadAdaptiveHome(AdaptiveHomeReloadPlugin.this.mClientType, triggerType));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public void runInForeground(Context context, Boolean updateWasSuccessful) {
                if (AdaptiveHomeReloadPlugin.this.mWasStopped) {
                    return;
                }
                if (updateWasSuccessful.booleanValue()) {
                    if (AdaptiveHomeReloadPlugin.this.userHasInteractedWithContent()) {
                        AdaptiveHomeReloadPlugin.this.mAdaptiveHomeReloadButton.setState(1);
                        return;
                    } else {
                        AdaptiveHomeReloadPlugin.this.requestReload(false, false);
                        return;
                    }
                }
                AdaptiveHomeReloadPlugin.this.mAdaptiveHomeReloadButton.setState(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean userHasInteractedWithContent() {
        return this.mLastContentInteractionTime != -1 && this.mClock.nowAsDate().getTime() - this.mLastContentInteractionTime < LAST_INTERACTION_EXPIRATION_MILLIS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestReload(boolean allowStaleData, boolean userRequested) {
        this.mAdaptiveHomeReloadButton.setState(3);
        ReloadListener reloadListener = this.mReloadListener;
        if (reloadListener != null) {
            reloadListener.onReloadRequested(allowStaleData, userRequested);
        }
    }
}
