package com.google.android.music.ui.cardlib;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardHeap;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayCardClusterViewContent extends ViewGroup implements View.OnClickListener {
    private PlayCardView.ContextMenuDelegate mCardsContextMenuDelegate;
    private View.OnClickListener mClickListenerOverride;
    private List<Document> mDocs;
    MusicEventLogger mLogger;
    private PlayCardClusterMetadata mMetadata;
    MusicPreferences mPrefs;

    public PlayCardClusterViewContent(Context context) {
        this(context, null);
    }

    public PlayCardClusterViewContent(Context context, AttributeSet attrs) {
        super(context, attrs);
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

    public void setMetadata(PlayCardClusterMetadata metadata, List<Document> clusterDocs, PlayCardView.ContextMenuDelegate cardsContextMenuDelegate, View.OnClickListener clickListener) {
        this.mMetadata = metadata;
        this.mDocs = clusterDocs;
        this.mCardsContextMenuDelegate = cardsContextMenuDelegate;
        this.mClickListenerOverride = clickListener;
    }

    public PlayCardClusterMetadata getMetadata() {
        return this.mMetadata;
    }

    public void inflateContent(PlayCardHeap cardHeap) {
        if (getChildCount() > 0) {
            removeAllViews();
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        for (int i = 0; i < this.mMetadata.getTileCount(); i++) {
            PlayCardClusterMetadata.ClusterTileMetadata tileMetadata = this.mMetadata.getTileMetadata(i);
            PlayCardView card = cardHeap.getCard(tileMetadata.getCardMetadata(), from);
            card.setThumbnailAspectRatio(tileMetadata.getCardMetadata().getThumbnailAspectRatio());
            addView(card);
        }
    }

    public void createContent() {
        int tileCount = this.mMetadata.getTileCount();
        int i = 0;
        while (i < tileCount) {
            PlayCardView playCardView = (PlayCardView) getChildAt(i);
            List<Document> list = this.mDocs;
            if (list != null) {
                Document document = (list == null || i >= list.size()) ? null : this.mDocs.get(i);
                playCardView.setTag(document);
                if (document == null) {
                    playCardView.bindNoDocument();
                } else {
                    playCardView.bind(document, this.mCardsContextMenuDelegate);
                    View.OnClickListener onClickListener = this.mClickListenerOverride;
                    if (onClickListener == null) {
                        onClickListener = this;
                    }
                    playCardView.setOnClickListener(onClickListener);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int width = this.mMetadata.getWidth();
        int height = this.mMetadata.getHeight();
        int paddingLeft = ((size - getPaddingLeft()) - getPaddingRight()) / width;
        int tileCount = this.mMetadata.getTileCount();
        int i = 0;
        if (getChildCount() > 0) {
            int i2 = 0;
            for (int i3 = 0; i3 < tileCount; i3++) {
                PlayCardClusterMetadata.ClusterTileMetadata tileMetadata = this.mMetadata.getTileMetadata(i3);
                int hSpan = tileMetadata.getCardMetadata().getHSpan();
                int vSpan = tileMetadata.getCardMetadata().getVSpan();
                View childAt = getChildAt(i3);
                childAt.measure(View.MeasureSpec.makeMeasureSpec(hSpan * paddingLeft, 1073741824), 0);
                i2 = Math.max(childAt.getMeasuredHeight() / vSpan, i2);
            }
            i = i2;
        }
        setMeasuredDimension(size, i * height);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int width = getWidth();
        int paddingLeft = ((width - getPaddingLeft()) - getPaddingRight()) / this.mMetadata.getWidth();
        int paddingTop = getPaddingTop();
        int paddingLeft2 = getPaddingLeft();
        if (getChildCount() > 0) {
            int tileCount = this.mMetadata.getTileCount();
            for (int i = 0; i < tileCount; i++) {
                PlayCardClusterMetadata.ClusterTileMetadata tileMetadata = this.mMetadata.getTileMetadata(i);
                int xStart = tileMetadata.getXStart();
                int yStart = tileMetadata.getYStart();
                View childAt = getChildAt(i);
                int i2 = (xStart * paddingLeft) + paddingLeft2;
                int measuredHeight = (childAt.getMeasuredHeight() * yStart) + paddingTop;
                childAt.layout(i2, measuredHeight, childAt.getMeasuredWidth() + i2, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getTag() instanceof Document) {
            new DocumentClickHandler(getContext(), (Document) v.getTag(), null, this.mLogger, this.mPrefs, PlaybackClient.getInstance(getContext())).onClick(v);
        }
    }
}
