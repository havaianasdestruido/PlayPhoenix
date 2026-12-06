package com.google.android.music.ui.common;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.google.android.music.document.Document;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class MediaListRecyclerAdapterWithFakeCard extends MediaListRecyclerAdapter {
    public MediaListRecyclerAdapterWithFakeCard(Context context, String title, String subtitle, PlayCardView.ContextMenuDelegate menuDelegate) {
        super(context, title, subtitle, menuDelegate);
    }

    protected boolean showFakeCard() {
        return false;
    }

    protected Document getFakeDocument() {
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int itemCount = super.getItemCount();
        if (itemCount > 0 && showFakeCard()) {
            return itemCount + 1;
        }
        return itemCount;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter, com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentLength() {
        int segmentLength = super.getSegmentLength();
        if (showFakeCard()) {
            segmentLength++;
        }
        return Math.min(getItemCount(), segmentLength);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter, com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void bind(RecyclerView.ViewHolder holder, int position) {
        int i;
        Preconditions.checkArgument(position >= 0);
        Preconditions.checkNotNull(getCursor());
        if (isShowingClusterHeader()) {
            if (position == 0) {
                bindClusterHeader(holder);
                return;
            }
            position--;
        }
        if (!showFakeCard()) {
            i = position;
        } else if (position == 0) {
            ((PlayCardViewHolder) holder).bind(getFakeDocument(), null);
            return;
        } else {
            i = position - 1;
        }
        if (!getCursor().moveToPosition(i)) {
            String valueOf = String.valueOf(getCursor());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 63);
            sb.append("Unable to move cursor to position: cursor=");
            sb.append(valueOf);
            sb.append(" position=");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        } else if (hasRowData(getCursor())) {
            bindToMediaListItem(holder, i, getCursor(), getCursor().getLong(getRequiredIdColumnIndex()));
        } else {
            bindToLoadingItem(holder, i);
        }
    }
}
