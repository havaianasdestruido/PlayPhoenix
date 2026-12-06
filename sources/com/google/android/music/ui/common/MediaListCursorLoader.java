package com.google.android.music.ui.common;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.support.v4.content.CursorLoader;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class MediaListCursorLoader extends CursorLoader {
    private final MediaList mMediaList;

    public MediaListCursorLoader(Context context, MediaList mediaList, String[] projection) {
        super(context);
        this.mMediaList = mediaList;
        setProjection(projection);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v4.content.CursorLoader, android.support.v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        setUri(getUri(getContext(), this.mMediaList));
        return super.loadInBackground();
    }

    private static Uri getUri(Context context, MediaList list) {
        Uri fullContentUri = list.getFullContentUri(context);
        if (fullContentUri == null) {
            throw new IllegalStateException("MediaList must be content uri based");
        }
        if (list instanceof CaqPlayQueueSongList) {
            Uri.Builder buildUpon = fullContentUri.buildUpon();
            buildUpon.appendQueryParameter("isInCloudQueueMode", String.valueOf(MusicUtils.isInCloudQueueModeUiProcess(context)));
            return buildUpon.build();
        }
        return fullContentUri;
    }
}
