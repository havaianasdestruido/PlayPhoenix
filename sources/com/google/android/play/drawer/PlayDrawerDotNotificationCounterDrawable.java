package com.google.android.play.drawer;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class PlayDrawerDotNotificationCounterDrawable extends Drawable {
    private final Drawable mDotNotificationCounter;
    private final String mMoreThanNine;
    private int mNotificationCount;
    private final TextPaint mNotificationCountTextPaint;

    public PlayDrawerDotNotificationCounterDrawable(Resources resources, int notificationCount) {
        this.mDotNotificationCounter = resources.getDrawable(R.drawable.play_dot_notification_counter);
        this.mMoreThanNine = resources.getString(R.string.play_dot_notification_counter_more_than_nine);
        this.mNotificationCountTextPaint = createNotificationCountTextPaint(resources);
        this.mNotificationCount = notificationCount;
    }

    private static TextPaint createNotificationCountTextPaint(Resources resources) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(resources.getColor(R.color.play_white));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(resources.getDimensionPixelSize(R.dimen.play_dot_notification_counter_text_size));
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        return textPaint;
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect bounds) {
        super.setBounds(bounds);
        this.mDotNotificationCounter.setBounds(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
        super.setBounds(left, top, right, bottom);
        this.mDotNotificationCounter.setBounds(left, top, right, bottom);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.mDotNotificationCounter.draw(canvas);
        drawNotificationCountText(canvas);
    }

    private void drawNotificationCountText(Canvas canvas) {
        Rect rect = new Rect();
        String notificationCountText = getNotificationCountText(this.mNotificationCount);
        this.mNotificationCountTextPaint.getTextBounds(notificationCountText, 0, notificationCountText.length(), rect);
        canvas.drawText(notificationCountText, this.mDotNotificationCounter.getBounds().exactCenterX(), this.mDotNotificationCounter.getBounds().exactCenterY() + (rect.height() / 2.0f), this.mNotificationCountTextPaint);
    }

    private String getNotificationCountText(int notificationCount) {
        return notificationCount > 9 ? this.mMoreThanNine : String.valueOf(notificationCount);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.mDotNotificationCounter.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mDotNotificationCounter.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mDotNotificationCounter.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mDotNotificationCounter.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mDotNotificationCounter.getIntrinsicWidth();
    }

    public void setNotificationCount(int notificationCount) {
        this.mNotificationCount = notificationCount;
    }
}
