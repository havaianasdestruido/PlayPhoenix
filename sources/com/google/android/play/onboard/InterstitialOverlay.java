package com.google.android.play.onboard;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.play.onboard.OnboardUtils;
import com.google.android.play.widget.PulsatingDotDrawable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

/* loaded from: classes2.dex */
public class InterstitialOverlay extends FrameLayout {
    private int[] mColors;
    private List<PulsatingDotDrawable> mDots;
    private final Random mRandom;
    private static final int LAYOUT = R.layout.play_onboard_interstitial_overlay;
    public static final int[] DEFAULT_ACCENT_COLORS_RES_IDS = {R.color.play_onboard_accent_color_a, R.color.play_onboard_accent_color_b, R.color.play_onboard_accent_color_c, R.color.play_onboard_accent_color_d};

    public InterstitialOverlay(Context context) {
        this(context, null);
    }

    public InterstitialOverlay(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public InterstitialOverlay(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mRandom = new Random();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        initializeDotsIfNeeded();
        startAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        stopAnimation();
        super.onDetachedFromWindow();
    }

    private void initializeDotsIfNeeded() {
        if (this.mDots != null) {
            return;
        }
        final String string = getResources().getString(R.string.play_onboard_interstitial_grid_cell);
        Collection<View> allDescendants = OnboardUtils.getAllDescendants(this, new OnboardUtils.Predicate<View>(this) { // from class: com.google.android.play.onboard.InterstitialOverlay.1
            @Override // com.google.android.play.onboard.OnboardUtils.Predicate
            public boolean apply(View view) {
                return string.equals(view.getTag());
            }
        });
        int[] iArr = this.mColors;
        if (iArr == null || iArr.length == 0) {
            setColorResIds(getContext(), DEFAULT_ACCENT_COLORS_RES_IDS);
        }
        ArrayList arrayList = new ArrayList(allDescendants.size());
        for (View view : allDescendants) {
            arrayList.add(initializeDot(view));
        }
        this.mDots = arrayList;
    }

    private PulsatingDotDrawable initializeDot(View cellView) {
        PulsatingDotDrawable pulsatingDotDrawable = new PulsatingDotDrawable(getRandomColor(), 800L, this.mRandom.nextInt(800), 0.1f, 1.0f);
        if (Build.VERSION.SDK_INT < 16) {
            cellView.setBackgroundDrawable(pulsatingDotDrawable);
        } else {
            cellView.setBackground(pulsatingDotDrawable);
        }
        return pulsatingDotDrawable;
    }

    private int getRandomColor() {
        int[] iArr = this.mColors;
        return iArr[this.mRandom.nextInt(iArr.length)];
    }

    public void startAnimation() {
        for (PulsatingDotDrawable pulsatingDotDrawable : this.mDots) {
            pulsatingDotDrawable.start();
        }
    }

    public void stopAnimation() {
        for (PulsatingDotDrawable pulsatingDotDrawable : this.mDots) {
            pulsatingDotDrawable.stop();
        }
    }

    public void setCaption(CharSequence text) {
        ((TextView) findViewById(R.id.caption)).setText(text);
    }

    public void setCaption(int stringResId) {
        ((TextView) findViewById(R.id.caption)).setText(stringResId);
    }

    protected void setColors(int[] colors) {
        this.mColors = colors;
    }

    protected void setColorResIds(Context context, int[] colorResIds) {
        int[] iArr = new int[colorResIds.length];
        Resources resources = context.getResources();
        for (int i = 0; i < colorResIds.length; i++) {
            iArr[i] = resources.getColor(colorResIds[i]);
        }
        setColors(iArr);
    }
}
