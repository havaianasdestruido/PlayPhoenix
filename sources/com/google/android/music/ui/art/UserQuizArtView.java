package com.google.android.music.ui.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.Checkable;
import com.google.android.music.art.StaticArt;
import com.google.android.music.utils.DebugUtils;
import repackaged.com.google.api.client.json.GenericJson;

/* loaded from: classes2.dex */
abstract class UserQuizArtView<T extends GenericJson> extends SimpleArtView implements Checkable {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private boolean mChecked;
    private final Rect mCheckmarkDestRect;
    private int mOverlayColor;

    protected abstract void drawColorOverlay(Canvas canvas, int overlayColor);

    protected abstract int getCheckmarkAssetId();

    public UserQuizArtView(Context context) {
        super(context);
        this.mCheckmarkDestRect = new Rect();
        init();
    }

    public UserQuizArtView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mCheckmarkDestRect = new Rect();
        init();
    }

    public UserQuizArtView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mCheckmarkDestRect = new Rect();
        init();
    }

    private void init() {
        StaticArt.getArt(getContext(), getCheckmarkAssetId());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setOverlayColor(int color) {
        this.mOverlayColor = Color.argb(230, Color.red(color), Color.green(color), Color.blue(color));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        if (this.mChecked == checked) {
            return;
        }
        this.mChecked = checked;
        invalidate();
        sendAccessibilityEvent(2048);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.mChecked);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mChecked) {
            drawColorOverlay(canvas, this.mOverlayColor);
            Bitmap art = StaticArt.getArt(getContext(), getCheckmarkAssetId());
            if (art != null) {
                int height = canvas.getHeight() - art.getHeight();
                int width = (canvas.getWidth() - art.getWidth()) / 2;
                this.mCheckmarkDestRect.left = width;
                int i = height / 2;
                this.mCheckmarkDestRect.top = i;
                this.mCheckmarkDestRect.right = canvas.getWidth() - width;
                this.mCheckmarkDestRect.bottom = canvas.getHeight() - i;
                canvas.drawBitmap(art, (Rect) null, this.mCheckmarkDestRect, (Paint) null);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
        event.setClassName(CheckBox.class.getName());
        event.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(CheckBox.class.getName());
        info.setCheckable(true);
        info.setChecked(isChecked());
    }
}
