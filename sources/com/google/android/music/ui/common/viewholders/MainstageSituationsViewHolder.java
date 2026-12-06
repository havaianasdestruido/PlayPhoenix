package com.google.android.music.ui.common.viewholders;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.ui.listennow.CuratedStationLayoutManager;

/* loaded from: classes2.dex */
public class MainstageSituationsViewHolder extends RecyclerView.ViewHolder {
    public final TextView failureView;
    public final TextView headerView;
    public final ProgressBar spinner;
    public final TextView subtitleView;
    public final RecyclerView topSituations;

    public MainstageSituationsViewHolder(View itemView) {
        super(itemView);
        this.headerView = (TextView) itemView.findViewById(R.id.situation_header);
        this.subtitleView = (TextView) itemView.findViewById(R.id.situation_sub_title);
        this.spinner = (ProgressBar) itemView.findViewById(R.id.loading_progress);
        this.failureView = (TextView) itemView.findViewById(R.id.situation_failure);
        this.topSituations = (RecyclerView) itemView.findViewById(R.id.top_situations);
        this.topSituations.setLayoutManager(new CuratedStationLayoutManager(itemView.getContext(), 0, false));
        this.subtitleView.setVisibility(4);
        this.headerView.setVisibility(4);
        this.failureView.setVisibility(4);
        this.spinner.setVisibility(0);
    }
}
