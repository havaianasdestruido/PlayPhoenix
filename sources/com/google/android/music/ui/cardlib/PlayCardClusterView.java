package com.google.android.music.ui.cardlib;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardHeap;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayCardClusterView extends ViewGroup {
    private PlayCardClusterViewContent mContent;
    private PlayCardClusterViewHeader mHeader;
    private final int mHeaderContentOverlap;

    public PlayCardClusterView(Context context) {
        this(context, null);
    }

    public PlayCardClusterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHeaderContentOverlap = context.getResources().getDimensionPixelSize(R.dimen.music_play_cluster_header_content_overlap);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mContent = (PlayCardClusterViewContent) findViewById(R.id.cluster_content);
        this.mHeader = (PlayCardClusterViewHeader) findViewById(R.id.cluster_header);
    }

    public void setMetadata(PlayCardClusterMetadata metadata, List<Document> clusterDocs, PlayCardView.ContextMenuDelegate cardsContextMenuDelegate) {
        this.mContent.setMetadata(metadata, clusterDocs, cardsContextMenuDelegate, null);
    }

    public void setMetadata(PlayCardClusterMetadata metadata, List<Document> clusterDocs, PlayCardView.ContextMenuDelegate cardsContextMenuDelegate, View.OnClickListener clickListener) {
        this.mContent.setMetadata(metadata, clusterDocs, cardsContextMenuDelegate, clickListener);
    }

    public PlayCardClusterMetadata getMetadata() {
        return this.mContent.getMetadata();
    }

    public boolean hasCards() {
        int childCount = this.mContent.getChildCount();
        return childCount > 0 && this.mContent.getMetadata().getTileCount() == childCount;
    }

    public void inflateContent(PlayCardHeap cardHeap) {
        this.mContent.inflateContent(cardHeap);
    }

    public void createContent() {
        this.mContent.createContent();
    }

    public void hideHeader() {
        this.mHeader.setVisibility(8);
    }

    public void showHeader(String titleMain, String titleSecondary, String more) {
        this.mHeader.setContent(titleMain, titleSecondary, more);
        this.mHeader.setVisibility(0);
    }

    public void setMoreClickHandler(View.OnClickListener listener) {
        this.mHeader.setMoreButtonClickHandler(listener);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        this.mContent.measure(widthMeasureSpec, heightMeasureSpec);
        int measuredHeight = this.mContent.getMeasuredHeight() + getPaddingTop() + getPaddingBottom();
        if (this.mHeader.getVisibility() != 8) {
            this.mHeader.measure(widthMeasureSpec, 0);
            measuredHeight += this.mHeader.getMeasuredHeight() - this.mHeaderContentOverlap;
        }
        setMeasuredDimension(size, measuredHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int width = getWidth();
        int paddingTop = getPaddingTop();
        if (this.mHeader.getVisibility() != 8) {
            int measuredHeight = this.mHeader.getMeasuredHeight();
            this.mHeader.layout(0, paddingTop, width, paddingTop + measuredHeight);
            paddingTop += measuredHeight - this.mHeaderContentOverlap;
        }
        this.mContent.layout(0, paddingTop, width, getHeight() - getPaddingBottom());
    }
}
