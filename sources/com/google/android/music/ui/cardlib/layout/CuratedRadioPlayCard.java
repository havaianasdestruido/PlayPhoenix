package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.play.utils.PlayTouchDelegate;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class CuratedRadioPlayCard extends PlayCardView {
    protected SimpleArtView mImageView;

    public CuratedRadioPlayCard(Context context) {
        super(context);
    }

    public CuratedRadioPlayCard(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Preconditions.checkNotNull(this.mDescription, "mDescription must be in curated radio card");
        SimpleArtView simpleArtView = (SimpleArtView) findViewById(R.id.li_radio_image);
        this.mImageView = simpleArtView;
        simpleArtView.setAspectRatio(0.5f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int i = paddingBottom + paddingTop;
        int i2 = (size - paddingLeft) - paddingRight;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mImageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mDescription.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mOverflow.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mKeepOn.getLayoutParams();
        this.mImageView.measure(View.MeasureSpec.makeMeasureSpec((i2 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824), 0);
        int measuredHeight = i + this.mImageView.getMeasuredHeight();
        this.mTitle.measure(View.MeasureSpec.makeMeasureSpec((i2 - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin, 1073741824), 0);
        int measuredHeight2 = this.mTitle.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
        this.mOverflow.measure(0, 0);
        int max = measuredHeight + Math.max(measuredHeight2, this.mOverflow.getMeasuredHeight() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin);
        int i3 = this.mPlayButton.getLayoutParams().width;
        this.mPlayButton.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        this.mDescription.measure(View.MeasureSpec.makeMeasureSpec((i2 - marginLayoutParams3.leftMargin) - marginLayoutParams3.rightMargin, 1073741824), 0);
        int measuredHeight3 = this.mDescription.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
        this.mKeepOn.measure(0, 0);
        setMeasuredDimension(size, max + Math.max(measuredHeight3, this.mKeepOn.getMeasuredHeight() + marginLayoutParams5.topMargin + marginLayoutParams5.bottomMargin));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView, com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int i;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width = getWidth();
        int height = getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mImageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mDescription.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mOverflow.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mKeepOn.getLayoutParams();
        int measuredHeight = this.mImageView.getMeasuredHeight();
        int measuredWidth = this.mImageView.getMeasuredWidth();
        int i2 = marginLayoutParams.leftMargin + paddingLeft;
        int i3 = marginLayoutParams.topMargin + paddingTop;
        this.mImageView.layout(i2, i3, measuredWidth + i2, i3 + measuredHeight);
        int measuredWidth2 = this.mTitle.getMeasuredWidth();
        int measuredHeight2 = this.mTitle.getMeasuredHeight();
        int i4 = paddingTop + measuredHeight;
        int i5 = marginLayoutParams2.topMargin + i4;
        if (isLayoutRtl()) {
            int i6 = (width - paddingRight) - marginLayoutParams2.rightMargin;
            this.mTitle.layout(i6 - measuredWidth2, i5, i6, i5 + measuredHeight2);
        } else {
            int i7 = marginLayoutParams2.leftMargin + paddingLeft;
            this.mTitle.layout(i7, i5, measuredWidth2 + i7, i5 + measuredHeight2);
        }
        if (this.mOverflow.getVisibility() != 8) {
            int i8 = marginLayoutParams4.topMargin + i4;
            if (isLayoutRtl()) {
                i = marginLayoutParams4.leftMargin + paddingLeft + this.mOverflow.getMeasuredWidth();
            } else {
                i = (width - paddingRight) - marginLayoutParams4.rightMargin;
            }
            this.mOverflow.layout(i - this.mOverflow.getMeasuredWidth(), i8, i, this.mOverflow.getMeasuredHeight() + i8);
            this.mOverflow.getHitRect(this.mOverflowArea);
            this.mOverflowArea.top -= this.mOverflowTouchExtend;
            this.mOverflowArea.bottom += this.mOverflowTouchExtend;
            this.mOverflowArea.left -= this.mOverflowTouchExtend;
            this.mOverflowArea.right += this.mOverflowTouchExtend;
            if (this.mOverflowArea.top != this.mOldOverflowArea.top || this.mOverflowArea.bottom != this.mOldOverflowArea.bottom || this.mOverflowArea.left != this.mOldOverflowArea.left || this.mOverflowArea.right != this.mOldOverflowArea.right) {
                setTouchDelegate(new PlayTouchDelegate(this.mOverflowArea, this.mOverflow));
                this.mOldOverflowArea.set(this.mOverflowArea);
            }
        }
        if (this.mPlayButton.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mPlayButton.getLayoutParams();
            int measuredHeight3 = (i4 - this.mPlayButton.getMeasuredHeight()) - marginLayoutParams6.bottomMargin;
            int measuredWidth3 = isLayoutRtl() ? marginLayoutParams6.leftMargin + paddingLeft : ((width - this.mPlayButton.getMeasuredWidth()) - paddingRight) - marginLayoutParams6.rightMargin;
            this.mPlayButton.layout(measuredWidth3, measuredHeight3, this.mPlayButton.getMeasuredWidth() + measuredWidth3, this.mPlayButton.getMeasuredHeight() + measuredHeight3);
        }
        int measuredWidth4 = this.mDescription.getMeasuredWidth();
        int measuredHeight4 = this.mDescription.getMeasuredHeight();
        int i9 = marginLayoutParams3.leftMargin + paddingLeft;
        int i10 = i5 + measuredHeight2 + marginLayoutParams2.bottomMargin + marginLayoutParams3.topMargin;
        this.mDescription.layout(i9, i10, measuredWidth4 + i9, measuredHeight4 + i10);
        int measuredWidth5 = this.mKeepOn.getMeasuredWidth();
        int i11 = (height - paddingBottom) - marginLayoutParams5.bottomMargin;
        int measuredHeight5 = i11 - this.mKeepOn.getMeasuredHeight();
        if (isLayoutRtl()) {
            int i12 = paddingLeft + marginLayoutParams5.leftMargin;
            this.mKeepOn.layout(i12, measuredHeight5, measuredWidth5 + i12, i11);
            return;
        }
        int i13 = (width - paddingRight) - marginLayoutParams5.rightMargin;
        this.mKeepOn.layout(i13 - measuredWidth5, measuredHeight5, i13, i11);
    }

    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView
    public void bind(Document doc, PlayCardView.ContextMenuDelegate contextMenuDelegate, Document topLevelSituationDoc) {
        super.bind(doc, contextMenuDelegate, topLevelSituationDoc);
        this.mImageView.bind(doc, ArtType.PLAY_CARD);
    }
}
