package com.google.android.music.ui;

import android.content.Context;
import android.database.Cursor;
import android.support.v4.content.CursorLoader;
import com.google.android.music.medialist.MediaList;

/* loaded from: classes2.dex */
public class NonUriMediaListCursorLoader extends CursorLoader {
    private final Context mContext;
    private final MediaList mMediaList;

    public NonUriMediaListCursorLoader(Context context, MediaList mediaList, String[] projection) {
        super(context);
        this.mMediaList = mediaList;
        this.mContext = context;
        setProjection(projection);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v4.content.CursorLoader, android.support.v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        return getCursor(getContext(), this.mMediaList, getProjection());
    }

    public static Cursor getCursor(Context context, MediaList list, String[] projection) {
        if (list.getFullContentUri(context) != null) {
            throw new IllegalStateException("MediaList not be content uri based");
        }
        return list.getSyncMediaCursor(context, projection);
    }
}
