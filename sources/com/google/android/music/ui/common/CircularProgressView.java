package com.google.android.music.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.google.android.music.R;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class CircularProgressView extends View {
    private static final int POSITION_SNAP_MAX_MILLIS = (int) TimeUnit.SECONDS.toMillis(120);
    private Paint mArcPaint;
    private RectF mArcRect;
    private Paint mBackgroundPaint;
    private RectF mBackgroundRect;
    private int mCircleSize;
    private float mDrawPercent;

    public CircularProgressView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mArcRect = new RectF();
        this.mBackgroundRect = new RectF();
        this.mArcPaint = new Paint();
        this.mBackgroundPaint = new Paint();
        this.mDrawPercent = 0.0f;
        this.mCircleSize = -1;
        Resources resources = getContext().getResources();
        this.mArcPaint.setColor(resources.getColor(R.color.download_arc_color));
        this.mArcPaint.setAntiAlias(true);
        this.mBackgroundPaint.setColor(resources.getColor(R.color.progress_background_circle_color));
        this.mBackgroundPaint.setAntiAlias(true);
        this.mCircleSize = (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics());
    }

    public CircularProgressView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setPositionAndDuration(long positionMillis, long durationMillis) {
        if (positionMillis > durationMillis) {
            positionMillis = durationMillis;
        }
        if (positionMillis < 0) {
            positionMillis = 0;
        }
        double d = durationMillis;
        Double.isNaN(d);
        long min = Math.min((int) (d * 0.033333333d), POSITION_SNAP_MAX_MILLIS);
        if (positionMillis < min) {
            this.mDrawPercent = 0.0f;
        } else if (positionMillis > durationMillis - min) {
            this.mDrawPercent = 1.0f;
        } else {
            this.mDrawPercent = ((((float) positionMillis) / ((float) durationMillis)) * 0.9f) + 0.05f;
        }
        setAccessibleText(this.mDrawPercent);
        invalidate();
    }

    private void setAccessibleText(float percentPlayed) {
        int round = Math.round(percentPlayed * 100.0f);
        if (round == 0) {
            setContentDescription(getContext().getString(R.string.accessibility_episode_progress_description_zero));
        } else if (round == 100) {
            setContentDescription(getContext().getString(R.string.accessibility_episode_progress_description_100));
        } else {
            setContentDescription(getContext().getString(R.string.accessibility_episode_progress_description_n, Integer.valueOf(round)));
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f = this.mDrawPercent;
        canvas.drawArc(this.mBackgroundRect, 0.0f, 360.0f, true, this.mBackgroundPaint);
        canvas.drawArc(this.mArcRect, (f * 360.0f) + 270.0f, (1.0f - f) * 360.0f, true, this.mArcPaint);
    }

    @Override // android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i = this.mCircleSize;
        float f = paddingLeft + 1;
        float f2 = paddingTop + 1;
        this.mArcRect.set(f, f2, (i - 2) + f, (i - 2) + f2);
        this.mBackgroundRect.set(paddingLeft, paddingTop, i, i);
        setMeasuredDimension((paddingLeft * 2) + i, i + (paddingTop * 2));
    }
}
