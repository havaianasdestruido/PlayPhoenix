package com.google.android.music.deeplink;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.UriActionMatcher;
import com.google.common.base.Optional;
import java.util.List;

/* loaded from: classes.dex */
public class MusicUrlHandler<Input, Output> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DEEPLINK);
    private UriActionMatcher.Action<Input, Output> mGenericAction;
    private final MediaStoreUriInterceptor mInterceptor = new MediaStoreUriInterceptor("music.google.com");
    private final UriActionMatcher<Input, Output> mUriActionMatcher = new UriActionMatcher<>();

    public MusicUrlHandler(final List<? extends UrlAction<Input, Output>> actions) {
        for (UrlAction<Input, Output> urlAction : actions) {
            this.mUriActionMatcher.addAction("music.google.com", urlAction.getPath(), urlAction);
            this.mUriActionMatcher.addAction("play.google.com", urlAction.getPath(), urlAction);
        }
    }

    public void setGenericAction(UriActionMatcher.Action<Input, Output> action) {
        this.mGenericAction = action;
    }

    public Optional<Output> handleUri(Uri uri, final Input input) {
        UriActionMatcher.Action<Input, Output> action;
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 11);
            sb.append("handleUri: ");
            sb.append(valueOf);
            Log.d("MusicUrlHandler", sb.toString());
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            uri = uri.buildUpon().authority("play.google.com").build();
        }
        Optional<Output> matchAndRun = this.mUriActionMatcher.matchAndRun(this.mInterceptor.interceptAndConvert(uri), input);
        if (!matchAndRun.isPresent() && (action = this.mGenericAction) != null) {
            matchAndRun = Optional.fromNullable(action.run(uri, input));
        }
        if (!matchAndRun.isPresent() && LOGV) {
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 29);
            sb2.append("No Action was found for uri: ");
            sb2.append(valueOf2);
            Log.e("MusicUrlHandler", sb2.toString());
        }
        return matchAndRun;
    }
}
