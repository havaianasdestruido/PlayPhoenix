package com.google.android.music.utils;

import android.content.UriMatcher;
import android.net.Uri;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UriActionMatcher<I, O> {
    private final List<Action<I, O>> mActions = new ArrayList();
    private final UriMatcher mUriMatcher = new UriMatcher(-1);

    /* loaded from: classes2.dex */
    public interface Action<I, O> {
        O run(Uri uri, I input);
    }

    public void addAction(String authority, String path, Action<I, O> action) {
        this.mUriMatcher.addURI(authority, path, this.mActions.size());
        this.mActions.add(action);
    }

    public Optional<Action<I, O>> match(Uri uri) {
        int match = this.mUriMatcher.match(uri);
        if (match != -1) {
            return Optional.of(this.mActions.get(match));
        }
        return Optional.absent();
    }

    public Optional<O> matchAndRun(Uri uri, I input) {
        Optional<Action<I, O>> match = match(uri);
        if (match.isPresent()) {
            return Optional.fromNullable(match.get().run(uri, input));
        }
        return Optional.absent();
    }
}
