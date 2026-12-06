package com.google.android.music.deeplink;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes.dex */
public class RadioPlaylistUrlAction extends UrlPlayAction {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DEEPLINK);

    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/r/playlist/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public UrlPlayAction.Result run(final Uri uri, final UrlPlayAction.Input input) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 10);
            sb.append("run uri = ");
            sb.append(valueOf);
            Log.d("RadioPlaylistUrlAction", sb.toString());
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            if (LOGV) {
                String valueOf2 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 42);
                sb2.append("Uri = ");
                sb2.append(valueOf2);
                sb2.append(" does not have playlist 'shareToken'");
                Log.w("RadioPlaylistUrlAction", sb2.toString());
            }
            return null;
        }
        return UrlPlayAction.Result.newBuilder().setMixDescriptor(MixDescriptor.forRemoteSeed(lastPathSegment, MixDescriptor.Type.PLAYLIST_SEED, null, null, false, null)).setSongList(null).setPlayWhenReady(input.getPlayWhenReady()).build();
    }
}
