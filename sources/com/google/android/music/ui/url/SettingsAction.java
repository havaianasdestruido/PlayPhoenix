package com.google.android.music.ui.url;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.music.ui.settings.MusicSettingsActivity;

/* loaded from: classes2.dex */
public class SettingsAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/settings";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        Activity activity = input.getActivity();
        activity.startActivity(new Intent(activity, MusicSettingsActivity.class));
        return MusicUrlActionResult.newAllowActivityToFinish();
    }
}
