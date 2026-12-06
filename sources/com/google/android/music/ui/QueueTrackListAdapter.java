package com.google.android.music.ui;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.PlayableObjectListAdapter;

/* loaded from: classes2.dex */
public class QueueTrackListAdapter extends TrackListAdapter {
    private static float mFadeAmount;
    private boolean mEnabled;

    public QueueTrackListAdapter(MusicFragment musicFragment, MediaList medialist, NetworkPolicyMonitor networkPolicyMonitor) {
        super(musicFragment, R.layout.queue_track_list_item, medialist, networkPolicyMonitor);
        mFadeAmount = getContext().getResources().getInteger(R.integer.unavailable_card_opacity) / 100.0f;
        this.mEnabled = true;
    }

    public void setEnabled(boolean enabled) {
        if (enabled == this.mEnabled) {
            return;
        }
        this.mEnabled = enabled;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.PlayableObjectListAdapter
    public void updateViews(final PlayableObjectListAdapter.ViewHolder vh, final Cursor cursor) {
        updateViews(cursor.getPosition() == PlaybackClient.getInstance(this.mContext).getPlaybackState().queuePosition, vh, cursor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.PlayableObjectListAdapter
    public boolean isUnownedContentFadeable(Document doc) {
        return false;
    }

    @Override // com.google.android.music.ui.PlayableObjectListAdapter, androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        if (convertView != null) {
            PlayableObjectListAdapter.ViewHolder viewHolder = (PlayableObjectListAdapter.ViewHolder) convertView.getTag();
            if (!this.mEnabled) {
                viewHolder.fadeView(mFadeAmount);
            }
        }
        return view;
    }
}
