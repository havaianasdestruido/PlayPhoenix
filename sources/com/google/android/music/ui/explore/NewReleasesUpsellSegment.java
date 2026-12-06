package com.google.android.music.ui.explore;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import com.google.android.music.R;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.TypefaceUtil;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class NewReleasesUpsellSegment extends SegmentedRecyclerAdapter.BaseAdapterSegment {
    private final Activity mParentActivity;
    private final int mSegmentId;

    public NewReleasesUpsellSegment(Activity parentActivity, int segmentId) {
        super(parentActivity);
        this.mParentActivity = parentActivity;
        this.mSegmentId = segmentId;
        sendChangeNotifications(1);
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getItemViewType(int position) {
        return 2007;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void bind(RecyclerView.ViewHolder holder, int position) {
        Preconditions.checkArgument(holder instanceof ViewHolder);
        ViewHolder viewHolder = (ViewHolder) holder;
        TypefaceUtil.setMediumOrBold(viewHolder.mUpsellButton);
        viewHolder.mUpsellButton.setText(ConfigUtils.getUpsellNewReleasesMessage(this.mParentActivity));
        viewHolder.mUpsellView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.explore.NewReleasesUpsellSegment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TutorialUtils.launchUpsell(NewReleasesUpsellSegment.this.mParentActivity, SignupNavigationContext.UPSELL_NEW_RELEASES, false);
            }
        });
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentId() {
        return this.mSegmentId;
    }

    /* loaded from: classes2.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final Button mUpsellButton;
        private final View mUpsellView;

        public ViewHolder(View inflate) {
            super(inflate);
            this.mUpsellView = inflate;
            this.mUpsellButton = (Button) inflate.findViewById(R.id.upsell_button);
        }
    }

    /* loaded from: classes2.dex */
    public static class NewReleasesUpsellItemDecoration extends RecyclerView.ItemDecoration {
        private final int mLeftRightPadding;

        public NewReleasesUpsellItemDecoration(Resources res) {
            this.mLeftRightPadding = res.getDimensionPixelSize(R.dimen.content_padding_lr);
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            super.getItemOffsets(outRect, view, parent, state);
            if (parent.getChildViewHolder(view).getItemViewType() == 2007) {
                outRect.left = -this.mLeftRightPadding;
                outRect.right = -this.mLeftRightPadding;
            }
        }
    }
}
