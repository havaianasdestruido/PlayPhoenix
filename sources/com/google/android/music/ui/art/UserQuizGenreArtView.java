package com.google.android.music.ui.art;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.music.art.ArtType;
import com.google.android.music.cloudclient.QuizGenreJson;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class UserQuizGenreArtView extends UserQuizArtView<QuizGenreJson> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private final Paint mOverlayPaint;

    @Override // com.google.android.music.ui.art.UserQuizArtView, android.widget.Checkable
    public /* bridge */ /* synthetic */ boolean isChecked() {
        return super.isChecked();
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView, android.view.View
    public /* bridge */ /* synthetic */ void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView, android.view.View
    public /* bridge */ /* synthetic */ void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView, android.widget.Checkable
    public /* bridge */ /* synthetic */ void setChecked(boolean checked) {
        super.setChecked(checked);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView, android.widget.Checkable
    public /* bridge */ /* synthetic */ void toggle() {
        super.toggle();
    }

    public UserQuizGenreArtView(Context context) {
        super(context);
        this.mOverlayPaint = new Paint(1);
    }

    public UserQuizGenreArtView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mOverlayPaint = new Paint(1);
    }

    public UserQuizGenreArtView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mOverlayPaint = new Paint(1);
    }

    public void bind(QuizGenreJson genreJson) {
        if (LOGV) {
            String valueOf = String.valueOf(genreJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("bind(QuizGenreJson) genreJson=");
            sb.append(valueOf);
            Log.v("UserQuizArtView", sb.toString());
        }
        setContentDescription(genreJson.mName);
        setOverlayColor(getGenreOverlayColor(genreJson.mColor));
        Document document = new Document();
        document.setType(Document.Type.GENRE);
        document.setTitle(genreJson.mName);
        String str = genreJson.mName;
        String str2 = genreJson.mImageUrl;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append("|");
        sb2.append(str2);
        document.setGenreId(sb2.toString());
        document.setArtUrl(genreJson.mImageUrl);
        bind(document, ArtType.USER_QUIZ_GENRE);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView
    protected void drawColorOverlay(Canvas canvas, int overlayColor) {
        this.mOverlayPaint.setColor(overlayColor);
        float min = Math.min(canvas.getWidth(), canvas.getHeight()) / 2;
        canvas.drawCircle(min, min, min, this.mOverlayPaint);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView
    protected int getCheckmarkAssetId() {
        return 302;
    }

    private static int getGenreOverlayColor(String color) {
        if (color == null) {
            return -16777216;
        }
        try {
            return Color.parseColor(color);
        } catch (IllegalArgumentException e) {
            String valueOf = String.valueOf(color);
            Log.e("UserQuizArtView", valueOf.length() != 0 ? "Illegal color: ".concat(valueOf) : new String("Illegal color: "), e);
            return -16777216;
        }
    }
}
