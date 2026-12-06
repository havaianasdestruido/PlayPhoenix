package com.google.android.music.ui.search;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.music.ui.BaseActivity;

/* loaded from: classes2.dex */
public class SoundSearchActivity extends BaseActivity {
    private SoundSearchFragment mSearchFragment;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        SoundSearchFragment soundSearchFragment = (SoundSearchFragment) getSupportFragmentManager().findFragmentByTag("soundSearchFragment");
        if (soundSearchFragment != null) {
            this.mSearchFragment = soundSearchFragment;
            return;
        }
        SoundSearchFragment soundSearchFragment2 = new SoundSearchFragment();
        this.mSearchFragment = soundSearchFragment2;
        replaceContent(soundSearchFragment2, false, "soundSearchFragment");
    }

    @Override // com.google.android.music.ui.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mSearchFragment.forceShowSoundSearch();
    }
}
