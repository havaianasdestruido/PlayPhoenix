package com.google.android.music.utils;

import android.content.UriMatcher;
import android.net.Uri;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UriObjectMatcher<O> {
    private final List<O> mObjects = new ArrayList();
    private final UriMatcher mUriMatcher = new UriMatcher(-1);

    public void addObject(String authority, String path, O object) {
        this.mUriMatcher.addURI(authority, path, this.mObjects.size());
        this.mObjects.add(object);
    }

    public Optional<O> match(Uri uri) {
        int match = this.mUriMatcher.match(uri);
        if (match != -1) {
            return Optional.of(this.mObjects.get(match));
        }
        return Optional.absent();
    }
}
