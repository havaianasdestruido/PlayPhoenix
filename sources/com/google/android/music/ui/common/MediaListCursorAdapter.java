package com.google.android.music.ui.common;

import android.content.Context;
import android.database.Cursor;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import androidx.cursoradapter.widget.SimpleCursorAdapter;
import com.google.android.music.Factory;
import com.google.android.music.eventlog.QueuedImpressionLoggingHelper;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.MusicFragment;

/* loaded from: classes2.dex */
public abstract class MediaListCursorAdapter extends SimpleCursorAdapter {
    private final QueuedImpressionLoggingHelper mImpressionLoggingHelper;
    private final MusicFragment mMusicFragment;
    private int mRequiredIdColumnIndex;

    protected abstract void bindViewToLoadingItem(View view, Context context);

    protected abstract void bindViewToMediaListItem(View view, Context context, Cursor cursor, long itemId);

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaListCursorAdapter(MusicFragment musicFragment, int layout) {
        super(musicFragment.getFragment().getActivity(), layout, null, new String[0], new int[0], 0);
        this.mRequiredIdColumnIndex = -1;
        this.mMusicFragment = musicFragment;
        this.mImpressionLoggingHelper = new QueuedImpressionLoggingHelper(musicFragment.getFragment(), Factory.getMusicEventLogger(musicFragment.getFragment().getContext()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaListCursorAdapter(MusicFragment musicFragment, int layout, Cursor cursor) {
        super(musicFragment.getFragment().getActivity(), layout, cursor, new String[0], new int[0]);
        this.mRequiredIdColumnIndex = -1;
        setRequiredIdColumnIndex(cursor);
        this.mMusicFragment = musicFragment;
        this.mImpressionLoggingHelper = new QueuedImpressionLoggingHelper(musicFragment.getFragment(), Factory.getMusicEventLogger(musicFragment.getFragment().getContext()));
    }

    public QueuedImpressionLoggingHelper getImpressionLoggingHelper() {
        return this.mImpressionLoggingHelper;
    }

    @Override // androidx.cursoradapter.widget.SimpleCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        if (hasRowData(cursor)) {
            bindViewToMediaListItem(view, context, cursor, cursor.getLong(this.mRequiredIdColumnIndex));
        } else {
            bindViewToLoadingItem(view, context);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public int getCount() {
        if (hasValidCursor()) {
            return super.getCount();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean hasValidCursor() {
        Cursor cursor = getCursor();
        return (cursor == null || cursor.isClosed()) ? false : true;
    }

    protected boolean hasRowData(Cursor c) {
        if (c == null) {
            return false;
        }
        return !c.isNull(this.mRequiredIdColumnIndex);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mMusicFragment.getFragment().getActivity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicFragment getFragment() {
        return this.mMusicFragment;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public void changeCursor(Cursor cursor) {
        FragmentActivity activity = this.mMusicFragment.getFragment().getActivity();
        if (cursor != null && activity != null && activity.isFinishing()) {
            cursor.close();
            cursor = null;
        }
        super.changeCursor(cursor);
    }

    @Override // androidx.cursoradapter.widget.SimpleCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor newCursor) {
        setRequiredIdColumnIndex(newCursor);
        return super.swapCursor(newCursor);
    }

    private void setRequiredIdColumnIndex(Cursor cursor) {
        if (cursor != null) {
            this.mRequiredIdColumnIndex = cursor.getColumnIndexOrThrow("_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isActivityValid() {
        FragmentActivity activity = this.mMusicFragment.getFragment().getActivity();
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        if ((activity instanceof BaseActivity) && ((BaseActivity) activity).isActivityDestroyed()) {
            return false;
        }
        return true;
    }
}
