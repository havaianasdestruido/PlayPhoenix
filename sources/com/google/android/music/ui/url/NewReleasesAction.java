package com.google.android.music.ui.url;

import android.net.Uri;
import android.widget.Toast;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.ui.navigation.AppNavigation;

/* loaded from: classes2.dex */
public class NewReleasesAction implements MusicUrlAction {
    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/newreleases";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        if (Feature.get().isNewReleasesEnabled(input.getActivity())) {
            input.getActivity().startActivity(AppNavigation.getShowNewReleasesScreenIntent(input.getActivity()));
        } else {
            Toast.makeText(input.getActivity(), R.string.music_url_new_releases_unavailable, 0).show();
            AppNavigation.goHome(input.getActivity());
        }
        return MusicUrlActionResult.newAllowActivityToFinish();
    }
}
