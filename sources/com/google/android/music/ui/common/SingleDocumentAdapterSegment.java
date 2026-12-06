package com.google.android.music.ui.common;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;

/* loaded from: classes2.dex */
public class SingleDocumentAdapterSegment implements SegmentedRecyclerAdapter.AdapterSegment {
    private final Context mContext;
    private final PlayCardView.ContextMenuDelegate mContextMenuDelegate;
    private final Document mDocument;
    private final MusicEventLogger mLogger;
    private final MusicPreferences mPrefs;
    private final int mSegmentId;

    public SingleDocumentAdapterSegment(Context context, Document document, PlayCardView.ContextMenuDelegate contextMenuDelegate, MusicEventLogger logger, MusicPreferences prefs, int segmentId) {
        this.mContext = context;
        this.mDocument = document;
        this.mContextMenuDelegate = contextMenuDelegate;
        this.mLogger = logger;
        this.mPrefs = prefs;
        this.mSegmentId = segmentId;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentStartIndex() {
        return 0;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentLength() {
        return 1;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getItemViewType(int position) {
        return 104;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void bind(RecyclerView.ViewHolder holder, int position) {
        PlayCardView playCardView = ((PlayCardViewHolder) holder).playCardView;
        playCardView.bind(this.mDocument, this.mContextMenuDelegate);
        playCardView.setTag(this.mDocument);
        Context context = this.mContext;
        playCardView.setOnClickListener(new DocumentClickHandler(context, this.mDocument, null, this.mLogger, this.mPrefs, PlaybackClient.getInstance(context)));
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void registerAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void unregisterAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentId() {
        return this.mSegmentId;
    }
}
