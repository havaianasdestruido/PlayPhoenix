package com.google.android.play.cardview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class CardViewGroupDelegates {
    public static final CardViewGroupDelegate IMPL;
    public static final CardViewGroupDelegate NO_CARD_BG_IMPL;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            IMPL = new CardViewGroupL();
        } else {
            IMPL = new CardViewGroupEclairMr1();
        }
        NO_CARD_BG_IMPL = new CardViewGroupDelegate() { // from class: com.google.android.play.cardview.CardViewGroupDelegates.1
            @Override // com.google.android.play.cardview.CardViewGroupDelegate
            public void initialize(View cardView, Context context, AttributeSet attrs, int defStyle) {
            }

            @Override // com.google.android.play.cardview.CardViewGroupDelegate
            public void setBackgroundColor(View cardView, int color) {
            }

            @Override // com.google.android.play.cardview.CardViewGroupDelegate
            public void setBackgroundResource(View cardView, int resId) {
            }
        };
    }

    /* loaded from: classes2.dex */
    private static class CardViewGroupL extends CardViewGroupEclairMr1 {
        private CardViewGroupL() {
            super();
        }

        @Override // com.google.android.play.cardview.CardViewGroupDelegates.CardViewGroupEclairMr1, com.google.android.play.cardview.CardViewGroupDelegate
        public void initialize(View cardView, Context context, AttributeSet attrs, int defStyle) {
            TypedArray styledAttrs = getStyledAttrs(context, attrs, defStyle);
            RoundRectDrawable roundRectDrawable = new RoundRectDrawable(getBackgroundColor(styledAttrs), getRadius(context, styledAttrs), getInset(styledAttrs));
            roundRectDrawable.setInsetOverrides(getInsetOverrides(cardView, styledAttrs));
            cardView.setClipToOutline(true);
            cardView.setElevation(getElevation(context, styledAttrs));
            cardView.setBackground(roundRectDrawable);
            cardView.setClipToOutline(getClipToOutline(styledAttrs));
            styledAttrs.recycle();
        }

        protected boolean getClipToOutline(TypedArray array) {
            return array.getBoolean(R.styleable.PlayCardViewGroup_playCardClipToOutline, true);
        }
    }

    /* loaded from: classes2.dex */
    private static class CardViewGroupEclairMr1 implements CardViewGroupDelegate {
        private CardViewGroupEclairMr1() {
        }

        @Override // com.google.android.play.cardview.CardViewGroupDelegate
        public void initialize(View cardView, Context context, AttributeSet attrs, int defStyle) {
            TypedArray styledAttrs = getStyledAttrs(context, attrs, defStyle);
            RoundRectDrawableWithShadow roundRectDrawableWithShadow = new RoundRectDrawableWithShadow(context.getResources(), getBackgroundColor(styledAttrs), getRadius(context, styledAttrs), getElevation(context, styledAttrs), getInset(styledAttrs));
            roundRectDrawableWithShadow.setInsetOverrides(getInsetOverrides(cardView, styledAttrs));
            cardView.setBackgroundDrawable(roundRectDrawableWithShadow);
            styledAttrs.recycle();
        }

        protected TypedArray getStyledAttrs(Context context, AttributeSet attrs, int defStyle) {
            return context.obtainStyledAttributes(attrs, R.styleable.PlayCardViewGroup, defStyle, 0);
        }

        protected ColorStateList getBackgroundColor(TypedArray array) {
            return array.getColorStateList(R.styleable.PlayCardViewGroup_playCardBackgroundColor);
        }

        protected float getRadius(Context context, TypedArray array) {
            int dimensionPixelSize = context.getTheme().obtainStyledAttributes(new int[]{R.attr.playCardCornerRadius}).getDimensionPixelSize(0, -1);
            if (dimensionPixelSize < 0) {
                return array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardCornerRadius, 0);
            }
            return dimensionPixelSize;
        }

        protected float getElevation(Context context, TypedArray array) {
            int dimensionPixelSize = context.getTheme().obtainStyledAttributes(new int[]{R.attr.playCardElevation}).getDimensionPixelSize(0, -1);
            if (dimensionPixelSize < 0) {
                return array.getDimensionPixelOffset(R.styleable.PlayCardViewGroup_playCardElevation, 0);
            }
            return dimensionPixelSize;
        }

        protected int getInset(TypedArray array) {
            return array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardInset, 0);
        }

        protected Rect getInsetOverrides(View view, TypedArray array) {
            boolean isLayoutRtl = isLayoutRtl(view);
            int dimensionPixelSize = array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardInsetStart, -1);
            int dimensionPixelSize2 = array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardInsetTop, -1);
            int dimensionPixelSize3 = array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardInsetEnd, -1);
            int dimensionPixelSize4 = array.getDimensionPixelSize(R.styleable.PlayCardViewGroup_playCardInsetBottom, -1);
            int i = isLayoutRtl ? dimensionPixelSize3 : dimensionPixelSize;
            if (!isLayoutRtl) {
                dimensionPixelSize = dimensionPixelSize3;
            }
            return new Rect(i, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
        }

        @Override // com.google.android.play.cardview.CardViewGroupDelegate
        public void setBackgroundColor(View cardView, int color) {
            Drawable background = cardView.getBackground();
            if (background instanceof CardViewBackgroundDrawable) {
                ((CardViewBackgroundDrawable) background).setBackgroundColor(color);
            } else {
                Log.w("CardViewGroupDelegates", "Unable to set background color. CardView is not using a CardViewBackgroundDrawable");
            }
        }

        @Override // com.google.android.play.cardview.CardViewGroupDelegate
        public void setBackgroundResource(View cardView, int resId) {
            if (resId == 0) {
                return;
            }
            Resources resources = cardView.getResources();
            Drawable background = cardView.getBackground();
            if (background instanceof CardViewBackgroundDrawable) {
                try {
                    ((CardViewBackgroundDrawable) background).setBackgroundColorStateList(resources.getColorStateList(resId));
                    return;
                } catch (Resources.NotFoundException e) {
                    Log.w("CardViewGroupDelegates", "Unable to set background - ColorStateList not found.", e);
                    return;
                }
            }
            Log.w("CardViewGroupDelegates", "Unable to set background. CardView is not using a CardViewBackgroundDrawable.");
        }

        private static boolean isLayoutRtl(View view) {
            return ViewCompat.getLayoutDirection(view) == 1;
        }
    }
}
