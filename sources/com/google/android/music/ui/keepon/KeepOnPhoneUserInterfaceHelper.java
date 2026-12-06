package com.google.android.music.ui.keepon;

import android.app.Dialog;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.KeepOnDialogBuilder;
import com.google.android.music.keepon.models.KeepOnToggleResult;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.dialogs.WoodstockUpsellDialogFragment;
import com.google.android.music.ui.settings.SDCardDialogActivity;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class KeepOnPhoneUserInterfaceHelper {
    private final KeepOnManager mKeepOnManager;
    private final MusicPreferences mMusicPreferences;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ToggleCallbackWrapper implements KeepOnManager.ToggleCallback {
        private Context mContext;
        private KeepOnManager.ToggleCallback mOriginalCallback;

        private ToggleCallbackWrapper(Context context, KeepOnManager.ToggleCallback originalCallback) {
            this.mContext = context;
            this.mOriginalCallback = originalCallback;
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onSuccess(KeepOnToggleResult.Success successDetails) {
            if (MusicUtils.isContextValid(this.mContext)) {
                KeepOnPhoneUserInterfaceHelper.this.handleSuccess(this.mContext, successDetails);
                this.mOriginalCallback.onSuccess(successDetails);
            }
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onError(KeepOnToggleResult.Error errorDetails) {
            if (MusicUtils.isContextValid(this.mContext)) {
                KeepOnPhoneUserInterfaceHelper.this.handleError(this.mContext, errorDetails);
                this.mOriginalCallback.onError(errorDetails);
            }
        }
    }

    public KeepOnPhoneUserInterfaceHelper(KeepOnManager keepOnManager, MusicPreferences musicPreferences, NetworkPolicyMonitor networkPolicyMonitor) {
        this.mKeepOnManager = keepOnManager;
        this.mMusicPreferences = musicPreferences;
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
    }

    public void toggleForSongList(final Context context, final SongList songList, final boolean userInitiated, final KeepOnManager.ToggleCallback callback) {
        final ToggleCallbackWrapper toggleCallbackWrapper = new ToggleCallbackWrapper(context, callback);
        final KeepOnToggleResult.Error error = KeepOnToggleResult.newError(0).error();
        this.mKeepOnManager.queryItemStateForSongList(songList, new KeepOnManager.QueryItemStateCallback() { // from class: com.google.android.music.ui.keepon.KeepOnPhoneUserInterfaceHelper.1
            @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
            public void onSuccess(final SongList songList2, final KeepOnManager.ItemState itemState) {
                if (MusicUtils.isContextValid(context)) {
                    KeepOnPhoneUserInterfaceHelper.this.toggleForSongListWithItemState(context, songList2, itemState, userInitiated, toggleCallbackWrapper);
                } else {
                    toggleCallbackWrapper.onError(error);
                }
            }

            @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
            public void onError(Throwable throwable) {
                toggleCallbackWrapper.onError(error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleForSongListWithItemState(final Context context, final SongList songList, final KeepOnManager.ItemState itemState, final boolean userInitiated, final KeepOnManager.ToggleCallback callback) {
        if (!itemState.getIsPinned() && !this.mNetworkPolicyMonitor.isDownloadingAvailable()) {
            KeepOnDialogBuilder.buildWillDownloadLaterDialog(context).show();
        }
        if (itemState.getIsPinned() && this.mMusicPreferences.shouldShowUnpinDialog()) {
            showUnPinConfirmationDialog(context, songList, itemState, userInitiated, callback);
        } else if (itemState.getIsPinned()) {
            this.mKeepOnManager.unpinSongList(songList, userInitiated, callback);
        } else {
            this.mKeepOnManager.pinSongList(songList, userInitiated, callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccess(Context context, KeepOnToggleResult.Success successDetails) {
        if (successDetails.informationalMessage() != null) {
            Toast.makeText(context, successDetails.informationalMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(Context context, KeepOnToggleResult.Error errorDetails) {
        int errorCode = errorDetails.errorCode();
        if (errorCode == 2) {
            maybeShowWoodstockUpsell(context);
        } else if (errorCode == 3) {
            showSelectedStorageVolumeUnavailableError(context);
        } else if (errorCode == 4) {
            showSongListPreflightTaskFailedError(context, errorDetails.errorMessage());
        } else {
            showFallbackError(context);
        }
    }

    private void showFallbackError(Context context) {
    }

    private void maybeShowWoodstockUpsell(Context context) {
        if (!this.mMusicPreferences.isWoodstockUserAndEligibleForSubscription()) {
            showFallbackError(context);
        } else if (!(context instanceof FragmentActivity)) {
            Log.e("KeepOnPhoneUI", "Should have shown upsell but could not. The passed in context was not an instance of FragmentActivity");
            showFallbackError(context);
        } else {
            WoodstockUpsellDialogFragment.newInstance(ConfigUtils.getUpsellDownloadMessage(context), ConfigUtils.getUpsellDownloadCta(context), R.string.upsell_no_thanks, SignupNavigationContext.UPSELL_DOWNLOAD).show(((FragmentActivity) context).getSupportFragmentManager(), WoodstockUpsellDialogFragment.TAG);
        }
    }

    private void showSelectedStorageVolumeUnavailableError(Context context) {
        SDCardDialogActivity.showPinFailureDialog(context);
    }

    private void showSongListPreflightTaskFailedError(Context context, String userMessage) {
        if (!TextUtils.isEmpty(userMessage)) {
            Toast.makeText(context, userMessage, 0).show();
        } else {
            showFallbackError(context);
        }
    }

    private void showUnPinConfirmationDialog(Context context, final SongList songList, KeepOnManager.ItemState itemState, final boolean userInitiated, final KeepOnManager.ToggleCallback callback) {
        Dialog buildUnpinConfirmationDialog;
        KeepOnDialogBuilder.UnpinDialogListener unpinDialogListener = new KeepOnDialogBuilder.UnpinDialogListener() { // from class: com.google.android.music.ui.keepon.KeepOnPhoneUserInterfaceHelper.2
            @Override // com.google.android.music.keepon.KeepOnDialogBuilder.UnpinDialogListener
            public void onConfirmClick() {
                KeepOnPhoneUserInterfaceHelper.this.mKeepOnManager.unpinSongList(songList, userInitiated, callback);
            }
        };
        if (itemState.getIsAutoPinned() && (songList instanceof SinglePodcastEpisodeList)) {
            buildUnpinConfirmationDialog = KeepOnDialogBuilder.buildUnpinConfirmationDialogForAutoPinnedPodcastEpisode(context, (SinglePodcastEpisodeList) songList, unpinDialogListener);
        } else {
            buildUnpinConfirmationDialog = KeepOnDialogBuilder.buildUnpinConfirmationDialog(context, unpinDialogListener);
        }
        buildUnpinConfirmationDialog.show();
    }
}
