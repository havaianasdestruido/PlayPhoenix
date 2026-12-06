package com.google.android.music.ui.common.viewholders;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class StartSoundSearchViewHolder extends RecyclerView.ViewHolder {
    public final View rootView;
    public final TextView soundSearchButton;

    public StartSoundSearchViewHolder(View itemView) {
        super(itemView);
        this.rootView = itemView;
        this.soundSearchButton = (TextView) itemView.findViewById(R.id.start_sound_search);
    }
}
