package com.google.android.music.ui;

import android.os.Bundle;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;
import com.google.android.music.ui.dialogs.CreatePlaylistShortcutDialogFragment;

/* loaded from: classes2.dex */
public class CreatePlaylistShortcutActivity extends LifecycleLoggedFragmentActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        new CreatePlaylistShortcutDialogFragment().show(getSupportFragmentManager(), "playlist_shortcut_dialog");
    }
}
