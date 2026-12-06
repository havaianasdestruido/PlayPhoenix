package com.google.android.music.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class SoundSearchCardActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        if (getContent() == null) {
            replaceContent(new SoundSearchCardFragment(), false);
        }
        setTitle(getString(R.string.soundsearch_list));
    }

    public static void showSoundSearchTutorialCard(Context context) {
        context.startActivity(new Intent(context, SoundSearchCardActivity.class));
    }
}
