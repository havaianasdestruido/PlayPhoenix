package com.google.android.music.ui.common;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;

/* loaded from: classes2.dex */
public abstract class MediaListCardAdapter extends MediaListCursorAdapter implements View.OnClickListener {
    MusicEventLogger mLogger;
    MusicPreferences mPrefs;

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaListCardAdapter(MusicFragment musicFragment, int layout) {
        super(musicFragment, layout);
        injectDependencies();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaListCardAdapter(MusicFragment musicFragment, int layout, Cursor cursor) {
        super(musicFragment, layout, cursor);
        injectDependencies();
    }

    protected void injectDependencies() {
        if (this.mLogger == null) {
            this.mLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mPrefs == null) {
            this.mPrefs = Factory.getMusicPreferences(getContext());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter, androidx.cursoradapter.widget.SimpleCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        super.bindView(view, context, cursor);
        if (view instanceof PlayCardView) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getTag() instanceof Document) {
            new DocumentClickHandler(getContext(), (Document) v.getTag(), null, this.mLogger, this.mPrefs, PlaybackClient.getInstance(getContext())).onClick(v);
        }
    }
}
