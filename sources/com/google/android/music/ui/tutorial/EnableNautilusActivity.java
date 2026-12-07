package com.google.android.music.ui.tutorial;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.sync.SyncManager;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.io.IOException;

/* loaded from: classes2.dex */
public class EnableNautilusActivity extends TutorialActivity {
    private String mOfferId;
    private boolean mSuccess;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.enable_nautilus);
        if (getIntent() != null) {
            this.mOfferId = getIntent().getStringExtra("offerId");
            enableNautilus();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(this.mSuccess ? -1 : 0);
        super.finish();
    }

    @Override // com.google.android.music.ui.tutorial.TutorialActivity
    public void showLoading() {
    }

    public static Intent buildStartIntent(Context cxt, Account account, String offerId) {
        Intent intent = new Intent(cxt, EnableNautilusActivity.class);
        IntentUtils.setParcelable(intent, PublicContentProviderConstants.Account.PATH, account);
        intent.putExtra("offerId", offerId);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableNautilus() {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.tutorial.EnableNautilusActivity.1
            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                try {
                    Factory.getMusicCloud(EnableNautilusActivity.this).enableNautilus(EnableNautilusActivity.this.mOfferId);
                    EnableNautilusActivity.this.mSuccess = true;
                } catch (IOException e) {
                    Log.w("MusicEnableNautilus", e.getMessage(), e);
                } catch (InterruptedException e2) {
                    Log.w("MusicEnableNautilus", e2.getMessage(), e2);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!EnableNautilusActivity.this.isFinishing() && !EnableNautilusActivity.this.isActivityDestroyed()) {
                    if (!EnableNautilusActivity.this.mSuccess) {
                        EnableNautilusActivity.this.buildRetryDialog();
                        return;
                    }
                    TutorialUtils.setStateForEnabledSubscription(EnableNautilusActivity.this);
                    SyncManager.requestSyncUserInitiatedWithReadStrategy(EnableNautilusActivity.this.getPrefs(), "frsf");
                    EnableNautilusActivity.this.mTracker.logSignupStep(PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.DeviceSignupPageViewInfo.DeviceSignupStep.FOPLESS_OFFER_ACTIVATED, TutorialUtils.getSignupNavigationContextFromIntent(EnableNautilusActivity.this.getIntent()).getSignupFlowEntryPoint());
                    EnableNautilusActivity.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildRetryDialog() {
        new AlertDialog.Builder(this).setMessage(R.string.enable_nautilus_fail).setPositiveButton(R.string.enable_nautilus_fail_retry, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.EnableNautilusActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                EnableNautilusActivity.this.enableNautilus();
            }
        }).setNegativeButton(R.string.enable_nautilus_fail_cancel, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.EnableNautilusActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                EnableNautilusActivity.this.finish();
            }
        }).show();
    }
}
