package com.google.android.music.ui.tutorial;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.navigation.AppNavigation;

/* loaded from: classes2.dex */
public class TutorialFinishActivity extends TutorialActivity {
    private boolean mAutoPlay;
    private boolean mIsRadioDestination;
    private String mMetajamIdDestination;
    private String mPlaylistShareTokenDestination;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void finishTutorialTemporary(Activity activity) {
        finishTutorial(activity, false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void finishTutorialPermanently(Activity activity, boolean forceNaulilus, boolean launchQuiz) {
        finishTutorial(activity, true, forceNaulilus, launchQuiz);
    }

    private static void finishTutorial(Activity activity, boolean turnOffTutorial, boolean forceNatilus, boolean launchQuiz) {
        Intent intent = new Intent(activity, TutorialFinishActivity.class);
        intent.addFlags(TutorialUtils.getIntentActivityFlags());
        intent.putExtras(activity.getIntent());
        intent.putExtra("turnOffTutorial", turnOffTutorial);
        intent.putExtra("forceNautilus", forceNatilus);
        intent.putExtra("launchQuiz", launchQuiz);
        intent.putExtra("metajamIdDestination", activity.getIntent().getStringExtra("metajamIdDestination"));
        intent.putExtra("playlistShareTokenDestination", activity.getIntent().getStringExtra("playlistShareTokenDestination"));
        intent.putExtra("isRadioDestination", activity.getIntent().getBooleanExtra("isRadioDestination", false));
        intent.putExtra("autoPlay", activity.getIntent().getBooleanExtra("autoPlay", false));
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean booleanExtra = getIntent().getBooleanExtra("turnOffTutorial", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("forceNautilus", false);
        boolean booleanExtra3 = getIntent().getBooleanExtra("launchQuiz", false);
        this.mMetajamIdDestination = getIntent().getStringExtra("metajamIdDestination");
        this.mPlaylistShareTokenDestination = getIntent().getStringExtra("playlistShareTokenDestination");
        this.mIsRadioDestination = getIntent().getBooleanExtra("isRadioDestination", false);
        this.mAutoPlay = getIntent().getBooleanExtra("autoPlay", false);
        MusicPreferences prefs = getPrefs();
        if (prefs != null) {
            if (booleanExtra) {
                prefs.setTutorialViewed(true);
            }
            if (booleanExtra2) {
                TutorialUtils.setStateForEnabledSubscription(this);
            }
            if (booleanExtra3) {
                launchQuiz();
            } else {
                launchHome();
            }
        }
    }

    @Override // com.google.android.music.ui.tutorial.TutorialActivity
    public void showLoading() {
    }

    private void launchHome() {
        if (!TextUtils.isEmpty(this.mMetajamIdDestination) || !TextUtils.isEmpty(this.mPlaylistShareTokenDestination)) {
            AppNavigation.goListenNow(this, this.mMetajamIdDestination, this.mPlaylistShareTokenDestination, this.mIsRadioDestination, this.mAutoPlay);
        } else {
            AppNavigation.goListenNow(this);
        }
        finish();
    }

    private void launchQuiz() {
        if (!TextUtils.isEmpty(this.mMetajamIdDestination) || !TextUtils.isEmpty(this.mPlaylistShareTokenDestination)) {
            AppNavigation.startQuiz(this, this.mMetajamIdDestination, this.mPlaylistShareTokenDestination, this.mIsRadioDestination, this.mAutoPlay);
        } else {
            AppNavigation.startQuiz(this);
        }
        finish();
    }
}
