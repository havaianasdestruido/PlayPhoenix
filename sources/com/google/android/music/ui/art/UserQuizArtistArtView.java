package com.google.android.music.ui.art;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.cloudclient.QuizArtistJson;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class UserQuizArtistArtView extends UserQuizArtView<QuizArtistJson> {
    private static int[] sArtistOverlayColors;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private static final ArtType ART_TYPE = ArtType.USER_QUIZ_ARTIST;
    private static final Object sInitLock = new Object();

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

    public UserQuizArtistArtView(Context context) {
        super(context);
        init();
    }

    public UserQuizArtistArtView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init();
    }

    public UserQuizArtistArtView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        if (!isInEditMode() && sArtistOverlayColors == null) {
            synchronized (sInitLock) {
                if (sArtistOverlayColors == null) {
                    sArtistOverlayColors = getContext().getResources().getIntArray(R.array.nus_artist_colors);
                }
            }
        }
        setAspectRatio(0.5f);
    }

    public void bind(QuizArtistJson artistJson) {
        if (LOGV) {
            String valueOf = String.valueOf(artistJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("bind(QuizArtistJson) artistJson=");
            sb.append(valueOf);
            Log.v("UserQuizArtView", sb.toString());
        }
        String str = artistJson.mArtistId;
        setContentDescription(artistJson.mName);
        setOverlayColor(getArtistOverlayColor(str));
        Document document = new Document();
        document.setType(Document.Type.ARTIST);
        document.setArtistMetajamId(str);
        document.setArtUrl(artistJson.mArtistArtUrl);
        bind(document, ART_TYPE);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView
    protected void drawColorOverlay(Canvas canvas, int overlayColor) {
        canvas.drawColor(overlayColor);
    }

    @Override // com.google.android.music.ui.art.UserQuizArtView
    protected int getCheckmarkAssetId() {
        return 301;
    }

    private static int getArtistOverlayColor(String metajamId) {
        Preconditions.checkNotNull(sArtistOverlayColors);
        long generateId = Store.generateId(metajamId);
        int[] iArr = sArtistOverlayColors;
        return iArr[(int) (generateId % iArr.length)];
    }
}
