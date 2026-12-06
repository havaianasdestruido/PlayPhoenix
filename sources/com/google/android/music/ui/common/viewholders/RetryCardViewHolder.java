package com.google.android.music.ui.common.viewholders;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class RetryCardViewHolder extends RecyclerView.ViewHolder {
    public final Button retryButton;

    public RetryCardViewHolder(View itemView) {
        super(itemView);
        this.retryButton = (Button) itemView.findViewById(R.id.retry);
    }

    public void setOnClickListener(View.OnClickListener listener) {
        this.itemView.setOnClickListener(listener);
        this.retryButton.setOnClickListener(listener);
    }
}
