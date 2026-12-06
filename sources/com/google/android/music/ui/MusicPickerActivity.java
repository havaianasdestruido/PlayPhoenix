package com.google.android.music.ui;

import android.content.AsyncQueryHandler;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.cursoradapter.widget.SimpleCursorAdapter;
import com.google.android.music.R;
import com.google.android.music.lifecycle.LifecycleLoggedListActivity;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.StringUtils;
import java.io.IOException;
import java.text.Collator;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes2.dex */
public class MusicPickerActivity extends LifecycleLoggedListActivity implements MediaPlayer.OnCompletionListener, View.OnClickListener {
    static final String[] CURSOR_COLS = {"_id", "title", "title_key", "_data", "album", "artist", "artist_id", "duration", "track"};
    static StringBuilder sFormatBuilder = new StringBuilder();
    static Formatter sFormatter = new Formatter(sFormatBuilder, Locale.getDefault());
    static final Object[] sTimeArgs = new Object[5];
    TrackListAdapter mAdapter;
    Uri mBaseUri;
    View mCancelButton;
    Cursor mCursor;
    View mListContainer;
    boolean mListHasFocus;
    boolean mListShown;
    MediaPlayer mMediaPlayer;
    View mOkayButton;
    View mProgressContainer;
    QueryHandler mQueryHandler;
    Uri mSelectedUri;
    String mSortOrder;
    Parcelable mListState = null;
    int mSortMode = -1;
    long mSelectedId = -1;
    long mPlayingId = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class TrackListAdapter extends SimpleCursorAdapter {
        private int mAlbumIdx;
        private int mArtistIdx;
        private final StringBuilder mBuilder;
        private int mDurationIdx;
        private int mIdIdx;
        final ListView mListView;
        private boolean mLoading;
        private int mTitleIdx;
        private final String mUnknownAlbum;
        private final String mUnknownArtist;

        /* loaded from: classes2.dex */
        class ViewHolder {
            CharArrayBuffer buffer1;
            char[] buffer2;
            TextView duration;
            TextView line1;
            TextView line2;
            ImageView play_indicator;
            RadioButton radio;

            ViewHolder(final TrackListAdapter this$1) {
            }
        }

        TrackListAdapter(Context context, ListView listView, int layout, String[] from, int[] to) {
            super(context, layout, null, from, to);
            this.mBuilder = new StringBuilder();
            this.mLoading = true;
            this.mListView = listView;
            this.mUnknownArtist = context.getString(R.string.unknown_artist_name);
            this.mUnknownAlbum = context.getString(R.string.unknown_album_name);
        }

        public void setLoading(boolean loading) {
            this.mLoading = loading;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean isEmpty() {
            if (this.mLoading) {
                return false;
            }
            return super.isEmpty();
        }

        @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
        public View newView(Context context, Cursor cursor, ViewGroup parent) {
            View newView = super.newView(context, cursor, parent);
            ViewHolder viewHolder = new ViewHolder(this);
            viewHolder.line1 = (TextView) newView.findViewById(R.id.line1);
            viewHolder.line2 = (TextView) newView.findViewById(R.id.line2);
            viewHolder.duration = (TextView) newView.findViewById(R.id.duration);
            viewHolder.radio = (RadioButton) newView.findViewById(R.id.radio);
            viewHolder.play_indicator = (ImageView) newView.findViewById(R.id.play_indicator);
            viewHolder.buffer1 = new CharArrayBuffer(100);
            viewHolder.buffer2 = new char[200];
            newView.setTag(viewHolder);
            return newView;
        }

        @Override // androidx.cursoradapter.widget.SimpleCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
        public void bindView(View view, Context context, Cursor cursor) {
            ViewHolder viewHolder = (ViewHolder) view.getTag();
            cursor.copyStringToBuffer(this.mTitleIdx, viewHolder.buffer1);
            viewHolder.line1.setText(viewHolder.buffer1.data, 0, viewHolder.buffer1.sizeCopied);
            int i = cursor.getInt(this.mDurationIdx);
            if (i == 0) {
                viewHolder.duration.setText("");
            } else {
                long j = i;
                viewHolder.duration.setText(StringUtils.makeTimeString(context, j));
                viewHolder.duration.setContentDescription(AccessibilityUtils.makeAccessibilityTimeString(context, j));
            }
            StringBuilder sb = this.mBuilder;
            sb.delete(0, sb.length());
            String string = cursor.getString(this.mAlbumIdx);
            if (string == null || string.equals("<unknown>")) {
                sb.append(this.mUnknownAlbum);
            } else {
                sb.append(string);
            }
            sb.append('\n');
            String string2 = cursor.getString(this.mArtistIdx);
            if (string2 == null || string2.equals("<unknown>")) {
                sb.append(this.mUnknownArtist);
            } else {
                sb.append(string2);
            }
            int length = sb.length();
            if (viewHolder.buffer2.length < length) {
                viewHolder.buffer2 = new char[length];
            }
            sb.getChars(0, length, viewHolder.buffer2, 0);
            viewHolder.line2.setText(viewHolder.buffer2, 0, length);
            long j2 = cursor.getLong(this.mIdIdx);
            viewHolder.radio.setChecked(j2 == MusicPickerActivity.this.mSelectedId);
            ImageView imageView = viewHolder.play_indicator;
            if (j2 == MusicPickerActivity.this.mPlayingId) {
                imageView.setImageResource(R.drawable.indicator_ic_mp_playing_list);
                imageView.setVisibility(0);
                return;
            }
            imageView.setVisibility(8);
        }

        @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
        public void changeCursor(Cursor cursor) {
            super.changeCursor(cursor);
            MusicPickerActivity.this.mCursor = cursor;
            if (cursor != null) {
                this.mIdIdx = cursor.getColumnIndex("_id");
                this.mTitleIdx = cursor.getColumnIndex("title");
                this.mArtistIdx = cursor.getColumnIndex("artist");
                this.mAlbumIdx = cursor.getColumnIndex("album");
                this.mDurationIdx = cursor.getColumnIndex("duration");
            }
            MusicPickerActivity.this.makeListShown();
        }

        @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
        public Cursor runQueryOnBackgroundThread(CharSequence constraint) {
            return MusicPickerActivity.this.doQuery(true, constraint.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class QueryHandler extends AsyncQueryHandler {
        public QueryHandler(Context context) {
            super(context.getContentResolver());
        }

        @Override // android.content.AsyncQueryHandler
        protected void onQueryComplete(int token, Object cookie, Cursor cursor) {
            if (!MusicPickerActivity.this.isFinishing()) {
                MusicPickerActivity.this.mAdapter.setLoading(false);
                MusicPickerActivity.this.mAdapter.changeCursor(cursor);
                MusicPickerActivity.this.setProgressBarIndeterminateVisibility(false);
                if (MusicPickerActivity.this.mListState != null) {
                    MusicPickerActivity.this.getListView().onRestoreInstanceState(MusicPickerActivity.this.mListState);
                    if (MusicPickerActivity.this.mListHasFocus) {
                        MusicPickerActivity.this.getListView().requestFocus();
                    }
                    MusicPickerActivity.this.mListHasFocus = false;
                    MusicPickerActivity.this.mListState = null;
                    return;
                }
                return;
            }
            cursor.close();
        }
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedListActivity, android.app.Activity
    public void onCreate(Bundle icicle) {
        int i;
        super.onCreate(icicle);
        requestWindowFeature(5);
        if (icicle == null) {
            this.mSelectedUri = (Uri) getIntent().getParcelableExtra("android.intent.extra.ringtone.EXISTING_URI");
            i = 1;
        } else {
            this.mSelectedUri = (Uri) icicle.getParcelable("android.intent.extra.ringtone.EXISTING_URI");
            this.mListState = icicle.getParcelable("liststate");
            this.mListHasFocus = icicle.getBoolean("focused");
            i = icicle.getInt("sortMode", 1);
        }
        if ("android.intent.action.GET_CONTENT".equals(getIntent().getAction())) {
            this.mBaseUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        } else {
            Uri data = getIntent().getData();
            this.mBaseUri = data;
            if (data == null) {
                Log.w("MusicPickerActivity", "No data URI given to PICK action");
                finish();
                return;
            }
        }
        setContentView(R.layout.music_picker);
        this.mSortOrder = "title_key";
        ListView listView = getListView();
        listView.setItemsCanFocus(false);
        TrackListAdapter trackListAdapter = new TrackListAdapter(this, listView, R.layout.music_picker_item, new String[0], new int[0]);
        this.mAdapter = trackListAdapter;
        setListAdapter(trackListAdapter);
        listView.setTextFilterEnabled(true);
        listView.setSaveEnabled(false);
        this.mQueryHandler = new QueryHandler(this);
        this.mProgressContainer = findViewById(R.id.progressContainer);
        this.mListContainer = findViewById(R.id.listContainer);
        View findViewById = findViewById(R.id.okayButton);
        this.mOkayButton = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = findViewById(R.id.cancelButton);
        this.mCancelButton = findViewById2;
        findViewById2.setOnClickListener(this);
        Uri uri = this.mSelectedUri;
        if (uri != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            String encodedPath = this.mSelectedUri.getEncodedPath();
            int lastIndexOf = encodedPath.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                encodedPath = encodedPath.substring(0, lastIndexOf);
            }
            buildUpon.encodedPath(encodedPath);
            if (buildUpon.build().equals(this.mBaseUri)) {
                this.mSelectedId = ContentUris.parseId(this.mSelectedUri);
            }
        }
        setSortMode(i);
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedListActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        doQuery(false, null);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (setSortMode(item.getItemId())) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.add(0, 1, 0, R.string.sort_by_track);
        menu.add(0, 2, 0, R.string.sort_by_album);
        menu.add(0, 3, 0, R.string.sort_by_artist);
        return true;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle icicle) {
        super.onSaveInstanceState(icicle);
        icicle.putParcelable("liststate", getListView().onSaveInstanceState());
        icicle.putBoolean("focused", getListView().hasFocus());
        icicle.putInt("sortMode", this.mSortMode);
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedListActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        stopMediaPlayer();
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedListActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.mAdapter.setLoading(true);
        this.mAdapter.changeCursor(null);
    }

    boolean setSortMode(int sortMode) {
        if (sortMode != this.mSortMode) {
            if (sortMode == 1) {
                this.mSortMode = sortMode;
                this.mSortOrder = "title_key";
                doQuery(false, null);
                return true;
            } else if (sortMode == 2) {
                this.mSortMode = sortMode;
                this.mSortOrder = "album_key ASC, track ASC, title_key ASC";
                doQuery(false, null);
                return true;
            } else if (sortMode == 3) {
                this.mSortMode = sortMode;
                this.mSortOrder = "artist_key ASC, album_key ASC, track ASC, title_key ASC";
                doQuery(false, null);
                return true;
            }
        }
        return false;
    }

    void makeListShown() {
        if (!this.mListShown) {
            this.mListShown = true;
            this.mProgressContainer.startAnimation(AnimationUtils.loadAnimation(this, 17432577));
            this.mProgressContainer.setVisibility(8);
            this.mListContainer.startAnimation(AnimationUtils.loadAnimation(this, 17432576));
            this.mListContainer.setVisibility(0);
        }
    }

    Cursor doQuery(boolean sync, String filterstring) {
        String[] strArr;
        this.mQueryHandler.cancelOperation(42);
        StringBuilder sb = new StringBuilder();
        sb.append("title != ''");
        if (filterstring == null) {
            strArr = null;
        } else {
            String[] split = filterstring.split(" ");
            String[] strArr2 = new String[split.length];
            Collator.getInstance().setStrength(0);
            for (int i = 0; i < split.length; i++) {
                String replace = MediaStore.Audio.keyFor(split[i]).replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
                StringBuilder sb2 = new StringBuilder(String.valueOf(replace).length() + 2);
                sb2.append('%');
                sb2.append(replace);
                sb2.append('%');
                strArr2[i] = sb2.toString();
            }
            for (int i2 = 0; i2 < split.length; i2++) {
                sb.append(" AND ");
                sb.append("artist_key||");
                sb.append("album_key||");
                sb.append("title_key LIKE ? ESCAPE '\\'");
            }
            strArr = strArr2;
        }
        if (sync) {
            try {
                return MusicUtils.query(this, this.mBaseUri, CURSOR_COLS, sb.toString(), strArr, this.mSortOrder, false, false);
            } catch (UnsupportedOperationException e) {
            }
        } else {
            this.mAdapter.setLoading(true);
            setProgressBarIndeterminateVisibility(true);
            this.mQueryHandler.startQuery(42, null, this.mBaseUri, CURSOR_COLS, sb.toString(), strArr, this.mSortOrder);
        }
        return null;
    }

    @Override // android.app.ListActivity
    protected void onListItemClick(ListView l, View v, int position, long id) {
        this.mCursor.moveToPosition(position);
        setSelected(this.mCursor);
    }

    void setSelected(Cursor c) {
        MediaPlayer mediaPlayer;
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Cursor cursor = this.mCursor;
        long j = cursor.getLong(cursor.getColumnIndex("_id"));
        this.mSelectedUri = ContentUris.withAppendedId(uri, j);
        this.mSelectedId = j;
        if (j != this.mPlayingId || (mediaPlayer = this.mMediaPlayer) == null) {
            stopMediaPlayer();
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            this.mMediaPlayer = mediaPlayer2;
            try {
                mediaPlayer2.setDataSource(this, this.mSelectedUri);
                this.mMediaPlayer.setOnCompletionListener(this);
                this.mMediaPlayer.setAudioStreamType(3);
                this.mMediaPlayer.prepare();
                this.mMediaPlayer.start();
                this.mPlayingId = j;
                getListView().invalidateViews();
            } catch (IOException e) {
                Log.w("MusicPickerActivity", "Unable to play track", e);
            }
        } else if (mediaPlayer != null) {
            stopMediaPlayer();
            getListView().invalidateViews();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        if (this.mMediaPlayer == mp) {
            mp.stop();
            mp.release();
            this.mMediaPlayer = null;
            this.mPlayingId = -1L;
            getListView().invalidateViews();
        }
    }

    void stopMediaPlayer() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mPlayingId = -1L;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.okayButton) {
            if (this.mSelectedId >= 0) {
                setResult(-1, new Intent().setData(this.mSelectedUri));
                finish();
            }
        } else if (id == R.id.cancelButton) {
            finish();
        }
    }
}
