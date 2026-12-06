package com.google.android.music.ui.common;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.support.v7.widget.RecyclerView;
import com.google.android.music.R;
import com.google.android.music.ui.Cluster;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class ClusterAdapter extends MediaListRecyclerAdapter {
    protected final Activity mActivity;
    private int mAdapterViewType;
    private Cluster mCluster;
    private PlayCardClusterMetadata mClusterMetadata;

    protected abstract Cluster createCluster(Cursor cursor);

    public ClusterAdapter(MediaListRecyclerFragment fragment) {
        super(fragment.getActivity());
        setContextMenuDelegate(new DocumentMenuHandler.DocumentContextMenuDelegate(fragment));
        this.mActivity = fragment.getActivity();
    }

    private void setCluster(Cluster cluster) {
        this.mCluster = cluster;
        if (cluster == null) {
            setSegmentParameters(0, 0);
            return;
        }
        PlayCardClusterMetadata.CardMetadata cardType = cluster.getCardType();
        int nbColumns = cluster.getNbColumns();
        int size = cluster.getVisibleContent().size();
        setSegmentParameters(0, size);
        this.mClusterMetadata = new PlayCardClusterMetadata(nbColumns * cardType.getHSpan(), (((size + nbColumns) - 1) / nbColumns) * cardType.getVSpan());
        setClusterInformation(cluster.getTitle(), null, cluster.getFullContent().size() > cluster.getVisibleContent().size() ? getMoreString(getContext()) : null, cluster.getMoreOnClickListener());
        this.mAdapterViewType = ViewTypes.typeFromCardMetadata(cluster.getCardType());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cluster cluster = this.mCluster;
        if (cluster == null) {
            return 0;
        }
        int size = cluster.getVisibleContent().size();
        return (!isShowingClusterHeader() || size <= 0) ? size : size + 1;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
    public void swapCursor(Cursor newCursor) {
        Cluster cluster;
        if (newCursor == null) {
            cluster = null;
        } else {
            cluster = createCluster(newCursor);
        }
        setCluster(cluster);
        super.swapCursor(newCursor);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
    protected int getAdapterViewType() {
        return this.mAdapterViewType;
    }

    private String getMoreString(Context context) {
        int size = this.mCluster.getFullContent().size() - this.mCluster.getVisibleContent().size();
        if (size > 0) {
            return context.getResources().getString(R.string.cluster_more, Integer.valueOf(size));
        }
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter, com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void bind(RecyclerView.ViewHolder holder, int position) {
        super.bind(holder, position);
        Preconditions.checkNotNull(this.mCluster);
        if (ViewTypes.isPlayCardViewType(holder.getItemViewType())) {
            PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) holder;
            if (this.mCluster.getItemOnClickListener() != null) {
                playCardViewHolder.itemView.setOnClickListener(this.mCluster.getItemOnClickListener());
            } else {
                playCardViewHolder.setEnableInternalClickHandling(true);
            }
        }
    }
}
