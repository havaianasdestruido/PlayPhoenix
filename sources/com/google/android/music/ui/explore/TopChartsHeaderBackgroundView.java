package com.google.android.music.ui.explore;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class TopChartsHeaderBackgroundView extends FrameLayout {
    private SimpleArtView mTopChartsHeaderArt;

    public TopChartsHeaderBackgroundView(Context context) {
        super(context);
    }

    public TopChartsHeaderBackgroundView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TopChartsHeaderBackgroundView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public TopChartsHeaderBackgroundView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        SimpleArtView simpleArtView = (SimpleArtView) findViewById(R.id.top_charts_header_art);
        this.mTopChartsHeaderArt = simpleArtView;
        Preconditions.checkNotNull(simpleArtView);
        this.mTopChartsHeaderArt.setAspectRatio(0.6666667f);
        clearArt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setHeaderArt(final String url) {
        Document document = new Document();
        document.setType(Document.Type.GENRE);
        document.setArtUrl(url);
        this.mTopChartsHeaderArt.bind(document, ArtType.CONTAINER_HEADER);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearArt() {
        this.mTopChartsHeaderArt.reset();
        this.mTopChartsHeaderArt.setImageDrawable(new ColorDrawable(getResources().getColor(R.color.art_loading_color)));
    }
}
