package com.google.android.music.ui;

import android.content.Context;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.google.android.music.ui.common.LinkableViewPager;

/* loaded from: classes2.dex */
public class NowPlayingArtViewPager extends LinkableViewPager {
    private static float MIN_SCALE = 0.75f;

    public NowPlayingArtViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        setPageTransformer(true, new NowPlayingArtTransformer());
    }

    /* loaded from: classes2.dex */
    private class NowPlayingArtTransformer implements ViewPager.PageTransformer {
        private NowPlayingArtTransformer() {
        }

        @Override // androidx.viewpager.widget.ViewPager.PageTransformer
        public void transformPage(View view, final float position) {
            if (!ViewCompat.isLaidOut(view)) {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.music.ui.NowPlayingArtViewPager.NowPlayingArtTransformer.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        v.removeOnLayoutChangeListener(this);
                        NowPlayingArtViewPager.this.scrollBy(0, 0);
                    }
                });
                return;
            }
            int width = view.getWidth();
            if (position < -1.0f) {
                view.setAlpha(0.0f);
            } else if (position <= 0.0f) {
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            } else if (position <= 1.0f) {
                view.setAlpha(1.0f - position);
                view.setTranslationX(width * (-position));
                float abs = NowPlayingArtViewPager.MIN_SCALE + ((1.0f - NowPlayingArtViewPager.MIN_SCALE) * (1.0f - Math.abs(position)));
                view.setScaleX(abs);
                view.setScaleY(abs);
            } else {
                view.setAlpha(0.0f);
            }
        }
    }
}
