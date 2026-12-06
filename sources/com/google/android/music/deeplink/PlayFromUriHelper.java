package com.google.android.music.deeplink;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;

/* loaded from: classes.dex */
public class PlayFromUriHelper {

    /* loaded from: classes.dex */
    public interface Callback {
        void onUriProcessed(UrlPlayAction.Result result);

        void onUriProcessedWithError(Uri uri);
    }

    public void processUri(final Context context, final Uri uri, final MusicPreferences musicPreferences, final OpenMetajamItemCallback openMetajamItemCallback, final Callback callback, final boolean playWhenReady) {
        MusicUtils.runAsync(new Runnable(this) { // from class: com.google.android.music.deeplink.PlayFromUriHelper.1
            @Override // java.lang.Runnable
            public void run() {
                Optional<UrlPlayAction.Result> handleUri = new PlayableMusicUrlHandler(context).handleUri(uri, UrlPlayAction.Input.newBuilder().setOpenMetajamItemCallback(openMetajamItemCallback).setContext(context).setMusicPreferences(musicPreferences).setPlayWhenReady(playWhenReady).build());
                if (handleUri.isPresent()) {
                    callback.onUriProcessed(handleUri.get());
                } else {
                    callback.onUriProcessedWithError(uri);
                }
            }
        });
    }
}
