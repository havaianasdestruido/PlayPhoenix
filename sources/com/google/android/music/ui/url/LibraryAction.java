package com.google.android.music.ui.url;

import android.net.Uri;
import com.google.android.music.ui.navigation.AppNavigation;

/* loaded from: classes2.dex */
public class LibraryAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/library";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        input.getActivity().startActivity(AppNavigation.getShowLibraryScreenIntent(input.getActivity()));
        return MusicUrlActionResult.newAllowActivityToFinish();
    }
}
