package com.google.android.music.store;

import android.content.Context;
import android.database.CrossProcessCursor;
import android.database.MatrixCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.RequeriableCursorWrapper;

/* loaded from: classes2.dex */
public class AutoPlaylistCursor extends RequeriableCursorWrapper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private final long[] mAutoPlaylistIds;
    private final Context mContext;

    public AutoPlaylistCursor(Context context, String[] columnNames, long[] autoPlaylistIds) {
        super(buildCursor(context, columnNames, autoPlaylistIds));
        this.mContext = context;
        this.mAutoPlaylistIds = autoPlaylistIds;
    }

    @Override // com.google.android.music.utils.RequeriableCursorWrapper
    protected CrossProcessCursor getUpdatedCursor() {
        return buildCursor(this.mContext, getColumnNames(), this.mAutoPlaylistIds);
    }

    private static MatrixCursor buildCursor(Context context, String[] columnNames, long[] ids) {
        return new AutoPlaylistCursorFactory(context, ids).buildCursor(columnNames);
    }
}
