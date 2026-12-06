package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.ui.art.SimpleArtView;

/* loaded from: classes2.dex */
public class AdaptiveHomeModuleBackground extends FrameLayout {
    private View mBottomGradient;
    private SimpleArtView mContainerImage;

    public AdaptiveHomeModuleBackground(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mContainerImage = (SimpleArtView) findViewById(R.id.bg_image);
        this.mBottomGradient = findViewById(R.id.bottom_gradient);
    }

    public void bindHeaderView(InnerjamPage innerjamPage) {
        int backgroundColor = innerjamPage.getBackgroundColor();
        if (backgroundColor != Integer.MAX_VALUE) {
            this.mBottomGradient.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{backgroundColor, getResources().getColor(R.color.transparent)}));
        }
        String backgroundArtUrl = innerjamPage.getBackgroundArtUrl();
        if (TextUtils.isEmpty(backgroundArtUrl)) {
            this.mContainerImage.setVisibility(8);
            this.mContainerImage.reset();
            return;
        }
        Document document = new Document();
        document.setArtUrl(backgroundArtUrl);
        document.setType(Document.Type.HERO_VIEW);
        this.mContainerImage.bind(document, ArtType.CONTAINER_HEADER);
        this.mContainerImage.setVisibility(0);
    }
}
